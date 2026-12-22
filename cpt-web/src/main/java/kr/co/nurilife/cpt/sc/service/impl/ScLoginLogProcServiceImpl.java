package kr.co.nurilife.cpt.sc.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScLoginLogErrVO;
import kr.co.nurilife.cpt.sc.service.ScLoginLogFlow;
import kr.co.nurilife.cpt.sc.service.ScLoginLogHistVO;
import kr.co.nurilife.cpt.sc.service.ScLoginLogProcService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogTrgtVO;
import kr.co.nurilife.cpt.sc.service.ScLoginLogVO;
import kr.co.nurilife.cpt.sc.service.ScLoginLogValidator;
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
 * @Class Name : ScLoginLogProcServiceImpl.java
 * @Description : 로그인기록 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     이정민         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scLoginLogProcService")
public class ScLoginLogProcServiceImpl extends EgovAbstractServiceImpl implements ScLoginLogProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** ScLoginLogProcMapper */
	@Resource(name = "scLoginLogProcMapper")
	private ScLoginLogProcMapper scLoginLogProcMapper;

	/** ScLoginLogHistMapper */
	@Resource(name = "scLoginLogHistMapper")
	private ScLoginLogHistMapper scLoginLogHistMapper;

	/** ScLoginLogErrMapper */
	@Resource(name = "scLoginLogErrMapper")
	private ScLoginLogErrMapper scLoginLogErrMapper;

	@Override
	public void verify(String loginLogNo, LoginVO user, String reasonCn) throws Exception {
		ScLoginLogVO vo = lock(loginLogNo);
		String aftStatCd = ScLoginLogFlow.RULE.next("verify", vo.getStatCd());
		ScLoginLogValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String loginLogNo, LoginVO user, String reasonCn) throws Exception {
		ScLoginLogVO vo = lock(loginLogNo);
		String aftStatCd = ScLoginLogFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String loginLogNo, LoginVO user, String reasonCn) throws Exception {
		ScLoginLogVO vo = lock(loginLogNo);
		String aftStatCd = ScLoginLogFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String loginLogNo, LoginVO user, String reasonCn) throws Exception {
		ScLoginLogVO vo = lock(loginLogNo);
		String aftStatCd = ScLoginLogFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String loginLogNo, LoginVO user, String reasonCn) throws Exception {
		ScLoginLogVO vo = lock(loginLogNo);
		String aftStatCd = ScLoginLogFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private ScLoginLogVO lock(String loginLogNo) throws Exception {
		ScLoginLogVO vo = scLoginLogProcMapper.selectForUpdate(loginLogNo);
		if (vo == null) {
			throw new BizRuleException("로그인기록 정보가 없습니다. 번호: " + loginLogNo);
		}
		return vo;
	}

	private void changeStatus(ScLoginLogVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("loginLogNo", vo.getLoginLogNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (scLoginLogProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "로그인기록", vo.getLoginLogNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(ScLoginLogVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		ScLoginLogHistVO row = new ScLoginLogHistVO();
		row.setLoginLogNo(vo.getLoginLogNo());
		row.setHistSeq(String.valueOf(scLoginLogProcMapper.selectNextHistSeq(vo.getLoginLogNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setLoginDt(vo.getLoginDt());
		row.setChgTypeCd(ScLoginLogFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(ScLoginLogFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(ScLoginLogFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		scLoginLogHistMapper.registScLoginLogHist(row);
	}

	@Override
	public List<?> retrieveHistory(String loginLogNo) throws Exception {
		return scLoginLogProcMapper.selectHistory(loginLogNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		scLoginLogProcMapper.deleteDaySum(stdDt);
		return scLoginLogProcMapper.insertDaySum(param);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		scLoginLogProcMapper.deleteOpenTrgt(extrDt);
		return scLoginLogProcMapper.insertTrgt(param);
	}

	@Override
	public List<ScLoginLogTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return scLoginLogProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(ScLoginLogTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		scLoginLogProcMapper.updateTrgtResult(param);
	}

	@Override
	public void recordError(String loginLogNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(loginLogNo), errCd, errCn, user);
	}

	private void registError(ScLoginLogVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		ScLoginLogErrVO row = new ScLoginLogErrVO();
		row.setLoginLogNo(vo.getLoginLogNo());
		row.setErrSeq(String.valueOf(scLoginLogProcMapper.selectNextErrSeq(vo.getLoginLogNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setLoginDt(vo.getLoginDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("로그인기록 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		scLoginLogErrMapper.registScLoginLogErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return scLoginLogProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<ScLoginLogVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", ScLoginLogFlow.openStates());
		return scLoginLogProcMapper.selectOverdue(param);
	}

	@Override
	public List<ScLoginLogVO> retrieveForExport(String stdDt) throws Exception {
		return scLoginLogProcMapper.selectForExport(stdDt);
	}
}
