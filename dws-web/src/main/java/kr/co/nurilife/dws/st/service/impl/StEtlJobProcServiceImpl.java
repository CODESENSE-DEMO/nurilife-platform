package kr.co.nurilife.dws.st.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StEtlJobErrVO;
import kr.co.nurilife.dws.st.service.StEtlJobFlow;
import kr.co.nurilife.dws.st.service.StEtlJobHistVO;
import kr.co.nurilife.dws.st.service.StEtlJobProcService;
import kr.co.nurilife.dws.st.service.StEtlJobTrgtVO;
import kr.co.nurilife.dws.st.service.StEtlJobVO;
import kr.co.nurilife.dws.st.service.StEtlJobValidator;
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
 * @Class Name : StEtlJobProcServiceImpl.java
 * @Description : 적재작업 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     권혁진         최초생성
 * @ 2019.03.19     강민호         CSR-2019-0361 금감원 지적사항 반영
 * @ 2024.04.15     이정민         CSR-2024-0093 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stEtlJobProcService")
public class StEtlJobProcServiceImpl extends EgovAbstractServiceImpl implements StEtlJobProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** StEtlJobProcMapper */
	@Resource(name = "stEtlJobProcMapper")
	private StEtlJobProcMapper stEtlJobProcMapper;

	/** StEtlJobHistMapper */
	@Resource(name = "stEtlJobHistMapper")
	private StEtlJobHistMapper stEtlJobHistMapper;

	/** StEtlJobErrMapper */
	@Resource(name = "stEtlJobErrMapper")
	private StEtlJobErrMapper stEtlJobErrMapper;

	@Override
	public void extract(String etlJobNo, LoginVO user, String reasonCn) throws Exception {
		StEtlJobVO vo = lock(etlJobNo);
		String aftStatCd = StEtlJobFlow.RULE.next("extract", vo.getStatCd());
		StEtlJobValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String etlJobNo, LoginVO user, String reasonCn) throws Exception {
		StEtlJobVO vo = lock(etlJobNo);
		String aftStatCd = StEtlJobFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String etlJobNo, LoginVO user, String reasonCn) throws Exception {
		StEtlJobVO vo = lock(etlJobNo);
		String aftStatCd = StEtlJobFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String etlJobNo, LoginVO user, String reasonCn) throws Exception {
		StEtlJobVO vo = lock(etlJobNo);
		String aftStatCd = StEtlJobFlow.RULE.next("verify", vo.getStatCd());
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String etlJobNo, LoginVO user, String reasonCn) throws Exception {
		StEtlJobVO vo = lock(etlJobNo);
		String aftStatCd = StEtlJobFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
		registError(vo, "FLOW", reasonCn, user);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private StEtlJobVO lock(String etlJobNo) throws Exception {
		StEtlJobVO vo = stEtlJobProcMapper.selectForUpdate(etlJobNo);
		if (vo == null) {
			throw new BizRuleException("적재작업 정보가 없습니다. 번호: " + etlJobNo);
		}
		return vo;
	}

	private void changeStatus(StEtlJobVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("etlJobNo", vo.getEtlJobNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (stEtlJobProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "적재작업", vo.getEtlJobNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(StEtlJobVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		StEtlJobHistVO row = new StEtlJobHistVO();
		row.setEtlJobNo(vo.getEtlJobNo());
		row.setHistSeq(String.valueOf(stEtlJobProcMapper.selectNextHistSeq(vo.getEtlJobNo())));
		row.setEtlJobNm(vo.getEtlJobNm());
		row.setBaseDt(vo.getBaseDt());
		row.setChgTypeCd(StEtlJobFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(StEtlJobFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(StEtlJobFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		stEtlJobHistMapper.registStEtlJobHist(row);
	}

	@Override
	public List<?> retrieveHistory(String etlJobNo) throws Exception {
		return stEtlJobProcMapper.selectHistory(etlJobNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		stEtlJobProcMapper.deleteDaySum(stdDt);
		return stEtlJobProcMapper.insertDaySum(param);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		stEtlJobProcMapper.deleteOpenTrgt(extrDt);
		return stEtlJobProcMapper.insertTrgt(param);
	}

	@Override
	public List<StEtlJobTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return stEtlJobProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(StEtlJobTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		stEtlJobProcMapper.updateTrgtResult(param);
	}

	@Override
	public void recordError(String etlJobNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(etlJobNo), errCd, errCn, user);
	}

	private void registError(StEtlJobVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		StEtlJobErrVO row = new StEtlJobErrVO();
		row.setEtlJobNo(vo.getEtlJobNo());
		row.setErrSeq(String.valueOf(stEtlJobProcMapper.selectNextErrSeq(vo.getEtlJobNo())));
		row.setEtlJobNm(vo.getEtlJobNm());
		row.setBaseDt(vo.getBaseDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("적재작업 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		stEtlJobErrMapper.registStEtlJobErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return stEtlJobProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<StEtlJobVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", StEtlJobFlow.openStates());
		return stEtlJobProcMapper.selectOverdue(param);
	}

	@Override
	public List<StEtlJobVO> retrieveForExport(String stdDt) throws Exception {
		return stEtlJobProcMapper.selectForExport(stdDt);
	}
}
