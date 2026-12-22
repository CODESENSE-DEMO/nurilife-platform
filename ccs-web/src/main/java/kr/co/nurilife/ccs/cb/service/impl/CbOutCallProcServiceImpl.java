package kr.co.nurilife.ccs.cb.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbOutCallErrVO;
import kr.co.nurilife.ccs.cb.service.CbOutCallFlow;
import kr.co.nurilife.ccs.cb.service.CbOutCallHistVO;
import kr.co.nurilife.ccs.cb.service.CbOutCallProcService;
import kr.co.nurilife.ccs.cb.service.CbOutCallTrgtVO;
import kr.co.nurilife.ccs.cb.service.CbOutCallVO;
import kr.co.nurilife.ccs.cb.service.CbOutCallValidator;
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
 * @Class Name : CbOutCallProcServiceImpl.java
 * @Description : 아웃바운드콜 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     황보람         최초생성
 * @ 2014.10.23     박지영         CSR-2014-0599 상품 개정 반영
 * @ 2023.10.23     한승우         CSR-2023-0015 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbOutCallProcService")
public class CbOutCallProcServiceImpl extends EgovAbstractServiceImpl implements CbOutCallProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbOutCallProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** CbOutCallProcMapper */
	@Resource(name = "cbOutCallProcMapper")
	private CbOutCallProcMapper cbOutCallProcMapper;

	/** CbOutCallHistDAO */
	@Resource(name = "cbOutCallHistDAO")
	private CbOutCallHistDAO cbOutCallHistDAO;

	/** CbOutCallErrDAO */
	@Resource(name = "cbOutCallErrDAO")
	private CbOutCallErrDAO cbOutCallErrDAO;

	@Override
	public void allocate(String outCallNo, LoginVO user, String reasonCn) throws Exception {
		CbOutCallVO vo = lock(outCallNo);
		String aftStatCd = CbOutCallFlow.RULE.next("allocate", vo.getStatCd());
		CbOutCallValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String outCallNo, LoginVO user, String reasonCn) throws Exception {
		CbOutCallVO vo = lock(outCallNo);
		String aftStatCd = CbOutCallFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String outCallNo, LoginVO user, String reasonCn) throws Exception {
		CbOutCallVO vo = lock(outCallNo);
		String aftStatCd = CbOutCallFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String outCallNo, LoginVO user, String reasonCn) throws Exception {
		CbOutCallVO vo = lock(outCallNo);
		String aftStatCd = CbOutCallFlow.RULE.next("finish", vo.getStatCd());
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String outCallNo, LoginVO user, String reasonCn) throws Exception {
		CbOutCallVO vo = lock(outCallNo);
		String aftStatCd = CbOutCallFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CbOutCallVO lock(String outCallNo) throws Exception {
		CbOutCallVO vo = cbOutCallProcMapper.selectForUpdate(outCallNo);
		if (vo == null) {
			throw new BizRuleException("아웃바운드콜 정보가 없습니다. 번호: " + outCallNo);
		}
		return vo;
	}

	private void changeStatus(CbOutCallVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("outCallNo", vo.getOutCallNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (cbOutCallProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "아웃바운드콜", vo.getOutCallNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CbOutCallVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CbOutCallHistVO row = new CbOutCallHistVO();
		row.setOutCallNo(vo.getOutCallNo());
		row.setHistSeq(String.valueOf(cbOutCallProcMapper.selectNextHistSeq(vo.getOutCallNo())));
		row.setCustNm(vo.getCustNm());
		row.setCallDt(vo.getCallDt());
		row.setChgTypeCd(CbOutCallFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CbOutCallFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CbOutCallFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cbOutCallHistDAO.insertCbOutCallHist(row);
	}

	@Override
	public List<?> retrieveHistory(String outCallNo) throws Exception {
		return cbOutCallProcMapper.selectHistory(outCallNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		cbOutCallProcMapper.deleteDaySum(stdDt);
		return cbOutCallProcMapper.insertDaySum(param);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		cbOutCallProcMapper.deleteOpenTrgt(extrDt);
		return cbOutCallProcMapper.insertTrgt(param);
	}

	@Override
	public List<CbOutCallTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return cbOutCallProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(CbOutCallTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		cbOutCallProcMapper.updateTrgtResult(param);
	}

	@Override
	public void recordError(String outCallNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(outCallNo), errCd, errCn, user);
	}

	private void registError(CbOutCallVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		CbOutCallErrVO row = new CbOutCallErrVO();
		row.setOutCallNo(vo.getOutCallNo());
		row.setErrSeq(String.valueOf(cbOutCallProcMapper.selectNextErrSeq(vo.getOutCallNo())));
		row.setCustNm(vo.getCustNm());
		row.setCallDt(vo.getCallDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("아웃바운드콜 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cbOutCallErrDAO.insertCbOutCallErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return cbOutCallProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CbOutCallVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CbOutCallFlow.openStates());
		return cbOutCallProcMapper.selectOverdue(param);
	}

	@Override
	public List<CbOutCallVO> retrieveForExport(String stdDt) throws Exception {
		return cbOutCallProcMapper.selectForExport(stdDt);
	}
}
