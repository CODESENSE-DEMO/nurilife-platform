package kr.co.nurilife.cpt.sc.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertAprvVO;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertErrVO;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertFlow;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertHistVO;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertNotiVO;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertProcService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertVO;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertValidator;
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
 * @Class Name : ScFraudAlertProcServiceImpl.java
 * @Description : 이상거래탐지 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     박지영         최초생성
 * @ 2019.06.26     신미경         CSR-2019-0756 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scFraudAlertProcService")
public class ScFraudAlertProcServiceImpl extends EgovAbstractServiceImpl implements ScFraudAlertProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** ScFraudAlertProcMapper */
	@Resource(name = "scFraudAlertProcMapper")
	private ScFraudAlertProcMapper scFraudAlertProcMapper;

	/** ScFraudAlertHistMapper */
	@Resource(name = "scFraudAlertHistMapper")
	private ScFraudAlertHistMapper scFraudAlertHistMapper;

	/** ScFraudAlertNotiMapper */
	@Resource(name = "scFraudAlertNotiMapper")
	private ScFraudAlertNotiMapper scFraudAlertNotiMapper;

	/** ScFraudAlertAprvMapper */
	@Resource(name = "scFraudAlertAprvMapper")
	private ScFraudAlertAprvMapper scFraudAlertAprvMapper;

	/** ScFraudAlertErrMapper */
	@Resource(name = "scFraudAlertErrMapper")
	private ScFraudAlertErrMapper scFraudAlertErrMapper;

	@Override
	public void verify(String alertNo, LoginVO user, String reasonCn) throws Exception {
		ScFraudAlertVO vo = lock(alertNo);
		String aftStatCd = ScFraudAlertFlow.RULE.next("verify", vo.getStatCd());
		ScFraudAlertValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String alertNo, LoginVO user, String reasonCn) throws Exception {
		ScFraudAlertVO vo = lock(alertNo);
		String aftStatCd = ScFraudAlertFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String alertNo, LoginVO user, String reasonCn) throws Exception {
		ScFraudAlertVO vo = lock(alertNo);
		String aftStatCd = ScFraudAlertFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String alertNo, LoginVO user, String reasonCn) throws Exception {
		ScFraudAlertVO vo = lock(alertNo);
		String aftStatCd = ScFraudAlertFlow.RULE.next("complete", vo.getStatCd());
		if (scFraudAlertProcMapper.selectPendingAprvCnt(alertNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String alertNo, LoginVO user, String reasonCn) throws Exception {
		ScFraudAlertVO vo = lock(alertNo);
		String aftStatCd = ScFraudAlertFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private ScFraudAlertVO lock(String alertNo) throws Exception {
		ScFraudAlertVO vo = scFraudAlertProcMapper.selectForUpdate(alertNo);
		if (vo == null) {
			throw new BizRuleException("이상거래탐지 정보가 없습니다. 번호: " + alertNo);
		}
		return vo;
	}

	private void changeStatus(ScFraudAlertVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("alertNo", vo.getAlertNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (scFraudAlertProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "이상거래탐지", vo.getAlertNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(ScFraudAlertVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		ScFraudAlertHistVO row = new ScFraudAlertHistVO();
		row.setAlertNo(vo.getAlertNo());
		row.setHistSeq(String.valueOf(scFraudAlertProcMapper.selectNextHistSeq(vo.getAlertNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setTranAmt(vo.getTranAmt());
		row.setChgTypeCd(ScFraudAlertFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(ScFraudAlertFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(ScFraudAlertFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		scFraudAlertHistMapper.registScFraudAlertHist(row);
	}

	@Override
	public List<?> retrieveHistory(String alertNo) throws Exception {
		return scFraudAlertProcMapper.selectHistory(alertNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(ScFraudAlertVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		ScFraudAlertNotiVO row = new ScFraudAlertNotiVO();
		row.setAlertNo(vo.getAlertNo());
		row.setNotiSeq(String.valueOf(scFraudAlertProcMapper.selectNextNotiSeq(vo.getAlertNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setTranAmt(vo.getTranAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(ScFraudAlertFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[이상거래탐지] " + ScFraudAlertFlow.actionName(action));
		row.setNotiCn(vo.getAlertNo() + " 건이 " + ScFraudAlertFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		scFraudAlertNotiMapper.registScFraudAlertNoti(row);
	}

	private void registApproval(ScFraudAlertVO vo, LoginVO user, String opinionCn) throws Exception {
		ScFraudAlertAprvVO row = new ScFraudAlertAprvVO();
		row.setAlertNo(vo.getAlertNo());
		row.setAprvSeq(String.valueOf(scFraudAlertProcMapper.selectNextAprvSeq(vo.getAlertNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setTranAmt(vo.getTranAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		scFraudAlertAprvMapper.registScFraudAlertAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String alertNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("alertNo", alertNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (scFraudAlertProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String alertNo, LoginVO user, String opinionCn) throws Exception {
		ScFraudAlertVO vo = lock(alertNo);
		if (scFraudAlertProcMapper.selectPendingAprvCnt(alertNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String alertNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(alertNo);
		if (user.getUserId().equals(scFraudAlertProcMapper.selectAprvRequester(alertNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(alertNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public void recordError(String alertNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(alertNo), errCd, errCn, user);
	}

	private void registError(ScFraudAlertVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		ScFraudAlertErrVO row = new ScFraudAlertErrVO();
		row.setAlertNo(vo.getAlertNo());
		row.setErrSeq(String.valueOf(scFraudAlertProcMapper.selectNextErrSeq(vo.getAlertNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setTranAmt(vo.getTranAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("이상거래탐지 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		scFraudAlertErrMapper.registScFraudAlertErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<ScFraudAlertVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", ScFraudAlertFlow.openStates());
		return scFraudAlertProcMapper.selectOverdue(param);
	}

	@Override
	public List<ScFraudAlertVO> retrieveForExport(String stdDt) throws Exception {
		return scFraudAlertProcMapper.selectForExport(stdDt);
	}
}
