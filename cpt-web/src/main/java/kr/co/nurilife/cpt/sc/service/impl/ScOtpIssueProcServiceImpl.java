package kr.co.nurilife.cpt.sc.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueErrVO;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueFlow;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueHistVO;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueNotiVO;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueProcService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueVO;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueValidator;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScOtpIssueProcServiceImpl.java
 * @Description : 인증번호발급 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     신미경         최초생성
 * @ 2020.02.18     권혁진         CSR-2020-0215 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scOtpIssueProcService")
public class ScOtpIssueProcServiceImpl extends EgovAbstractServiceImpl implements ScOtpIssueProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** ScOtpIssueProcMapper */
	@Resource(name = "scOtpIssueProcMapper")
	private ScOtpIssueProcMapper scOtpIssueProcMapper;

	/** ScOtpIssueHistMapper */
	@Resource(name = "scOtpIssueHistMapper")
	private ScOtpIssueHistMapper scOtpIssueHistMapper;

	/** ScOtpIssueNotiMapper */
	@Resource(name = "scOtpIssueNotiMapper")
	private ScOtpIssueNotiMapper scOtpIssueNotiMapper;

	/** ScOtpIssueErrMapper */
	@Resource(name = "scOtpIssueErrMapper")
	private ScOtpIssueErrMapper scOtpIssueErrMapper;

	@Override
	public void verify(String otpNo, LoginVO user, String reasonCn) throws Exception {
		ScOtpIssueVO vo = lock(otpNo);
		String aftStatCd = ScOtpIssueFlow.RULE.next("verify", vo.getStatCd());
		ScOtpIssueValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String otpNo, LoginVO user, String reasonCn) throws Exception {
		ScOtpIssueVO vo = lock(otpNo);
		String aftStatCd = ScOtpIssueFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String otpNo, LoginVO user, String reasonCn) throws Exception {
		ScOtpIssueVO vo = lock(otpNo);
		String aftStatCd = ScOtpIssueFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String otpNo, LoginVO user, String reasonCn) throws Exception {
		ScOtpIssueVO vo = lock(otpNo);
		String aftStatCd = ScOtpIssueFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String otpNo, LoginVO user, String reasonCn) throws Exception {
		ScOtpIssueVO vo = lock(otpNo);
		String aftStatCd = ScOtpIssueFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private ScOtpIssueVO lock(String otpNo) throws Exception {
		ScOtpIssueVO vo = scOtpIssueProcMapper.selectForUpdate(otpNo);
		if (vo == null) {
			throw new BizRuleException("인증번호발급 정보가 없습니다. 번호: " + otpNo);
		}
		return vo;
	}

	private void changeStatus(ScOtpIssueVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("otpNo", vo.getOtpNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (scOtpIssueProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "인증번호발급", vo.getOtpNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(ScOtpIssueVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		ScOtpIssueHistVO row = new ScOtpIssueHistVO();
		row.setOtpNo(vo.getOtpNo());
		row.setHistSeq(String.valueOf(scOtpIssueProcMapper.selectNextHistSeq(vo.getOtpNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setIssueDt(vo.getIssueDt());
		row.setChgTypeCd(ScOtpIssueFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(ScOtpIssueFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(ScOtpIssueFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		scOtpIssueHistMapper.registScOtpIssueHist(row);
	}

	@Override
	public List<?> retrieveHistory(String otpNo) throws Exception {
		return scOtpIssueProcMapper.selectHistory(otpNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(ScOtpIssueVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		ScOtpIssueNotiVO row = new ScOtpIssueNotiVO();
		row.setOtpNo(vo.getOtpNo());
		row.setNotiSeq(String.valueOf(scOtpIssueProcMapper.selectNextNotiSeq(vo.getOtpNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setIssueDt(vo.getIssueDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(ScOtpIssueFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[인증번호발급] " + ScOtpIssueFlow.actionName(action));
		row.setNotiCn(vo.getOtpNo() + " 건이 " + ScOtpIssueFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		scOtpIssueNotiMapper.registScOtpIssueNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		scOtpIssueProcMapper.deleteDaySum(stdDt);
		return scOtpIssueProcMapper.insertDaySum(param);
	}

	@Override
	public void recordError(String otpNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(otpNo), errCd, errCn, user);
	}

	private void registError(ScOtpIssueVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		ScOtpIssueErrVO row = new ScOtpIssueErrVO();
		row.setOtpNo(vo.getOtpNo());
		row.setErrSeq(String.valueOf(scOtpIssueProcMapper.selectNextErrSeq(vo.getOtpNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setIssueDt(vo.getIssueDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("인증번호발급 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		scOtpIssueErrMapper.registScOtpIssueErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<ScOtpIssueVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", ScOtpIssueFlow.openStates());
		return scOtpIssueProcMapper.selectOverdue(param);
	}

	@Override
	public List<ScOtpIssueVO> retrieveForExport(String stdDt) throws Exception {
		return scOtpIssueProcMapper.selectForExport(stdDt);
	}
}
