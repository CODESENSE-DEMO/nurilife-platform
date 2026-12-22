package kr.co.nurilife.ccs.cb.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbInCallErrVO;
import kr.co.nurilife.ccs.cb.service.CbInCallFlow;
import kr.co.nurilife.ccs.cb.service.CbInCallHistVO;
import kr.co.nurilife.ccs.cb.service.CbInCallProcService;
import kr.co.nurilife.ccs.cb.service.CbInCallVO;
import kr.co.nurilife.ccs.cb.service.CbInCallValidator;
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
 * @Class Name : CbInCallProcServiceImpl.java
 * @Description : 인바운드콜 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     최동욱         최초생성
 * @ 2016.01.06     강민호         CSR-2016-0796 성능 개선(인덱스 힌트 추가)
 * @ 2016.12.04     조은비         CSR-2016-0697 조회조건 추가
 * @ 2020.12.08     권혁진         CSR-2020-0201 차세대 전환 대응
 * @ 2022.10.06     이정민         CSR-2022-0050 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbInCallProcService")
public class CbInCallProcServiceImpl extends EgovAbstractServiceImpl implements CbInCallProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** CbInCallProcMapper */
	@Resource(name = "cbInCallProcMapper")
	private CbInCallProcMapper cbInCallProcMapper;

	/** CbInCallHistDAO */
	@Resource(name = "cbInCallHistDAO")
	private CbInCallHistDAO cbInCallHistDAO;

	/** CbInCallErrDAO */
	@Resource(name = "cbInCallErrDAO")
	private CbInCallErrDAO cbInCallErrDAO;

	@Override
	public void allocate(String callNo, LoginVO user, String reasonCn) throws Exception {
		CbInCallVO vo = lock(callNo);
		String aftStatCd = CbInCallFlow.RULE.next("allocate", vo.getStatCd());
		CbInCallValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String callNo, LoginVO user, String reasonCn) throws Exception {
		CbInCallVO vo = lock(callNo);
		String aftStatCd = CbInCallFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String callNo, LoginVO user, String reasonCn) throws Exception {
		CbInCallVO vo = lock(callNo);
		String aftStatCd = CbInCallFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String callNo, LoginVO user, String reasonCn) throws Exception {
		CbInCallVO vo = lock(callNo);
		String aftStatCd = CbInCallFlow.RULE.next("finish", vo.getStatCd());
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String callNo, LoginVO user, String reasonCn) throws Exception {
		CbInCallVO vo = lock(callNo);
		String aftStatCd = CbInCallFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CbInCallVO lock(String callNo) throws Exception {
		CbInCallVO vo = cbInCallProcMapper.selectForUpdate(callNo);
		if (vo == null) {
			throw new BizRuleException("인바운드콜 정보가 없습니다. 번호: " + callNo);
		}
		return vo;
	}

	private void changeStatus(CbInCallVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("callNo", vo.getCallNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (cbInCallProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "인바운드콜", vo.getCallNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CbInCallVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CbInCallHistVO row = new CbInCallHistVO();
		row.setCallNo(vo.getCallNo());
		row.setHistSeq(String.valueOf(cbInCallProcMapper.selectNextHistSeq(vo.getCallNo())));
		row.setCustNm(vo.getCustNm());
		row.setCallDt(vo.getCallDt());
		row.setChgTypeCd(CbInCallFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CbInCallFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CbInCallFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cbInCallHistDAO.insertCbInCallHist(row);
	}

	@Override
	public List<?> retrieveHistory(String callNo) throws Exception {
		return cbInCallProcMapper.selectHistory(callNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		cbInCallProcMapper.deleteDaySum(stdDt);
		return cbInCallProcMapper.insertDaySum(param);
	}

	@Override
	public void recordError(String callNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(callNo), errCd, errCn, user);
	}

	private void registError(CbInCallVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		CbInCallErrVO row = new CbInCallErrVO();
		row.setCallNo(vo.getCallNo());
		row.setErrSeq(String.valueOf(cbInCallProcMapper.selectNextErrSeq(vo.getCallNo())));
		row.setCustNm(vo.getCustNm());
		row.setCallDt(vo.getCallDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("인바운드콜 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cbInCallErrDAO.insertCbInCallErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return cbInCallProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CbInCallVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CbInCallFlow.openStates());
		return cbInCallProcMapper.selectOverdue(param);
	}

	@Override
	public List<CbInCallVO> retrieveForExport(String stdDt) throws Exception {
		return cbInCallProcMapper.selectForExport(stdDt);
	}
}
