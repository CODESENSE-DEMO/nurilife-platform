package kr.co.nurilife.ccs.qa.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaRecordingErrVO;
import kr.co.nurilife.ccs.qa.service.QaRecordingFlow;
import kr.co.nurilife.ccs.qa.service.QaRecordingHistVO;
import kr.co.nurilife.ccs.qa.service.QaRecordingProcService;
import kr.co.nurilife.ccs.qa.service.QaRecordingTrgtVO;
import kr.co.nurilife.ccs.qa.service.QaRecordingVO;
import kr.co.nurilife.ccs.qa.service.QaRecordingValidator;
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
 * @Class Name : QaRecordingProcServiceImpl.java
 * @Description : 녹취 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     황보람         최초생성
 * @ 2024.08.24     김성훈         CSR-2024-0898 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaRecordingProcService")
public class QaRecordingProcServiceImpl extends EgovAbstractServiceImpl implements QaRecordingProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** QaRecordingProcMapper */
	@Resource(name = "qaRecordingProcMapper")
	private QaRecordingProcMapper qaRecordingProcMapper;

	/** QaRecordingHistDAO */
	@Resource(name = "qaRecordingHistDAO")
	private QaRecordingHistDAO qaRecordingHistDAO;

	/** QaRecordingErrDAO */
	@Resource(name = "qaRecordingErrDAO")
	private QaRecordingErrDAO qaRecordingErrDAO;

	@Override
	public void allocate(String recordNo, LoginVO user, String reasonCn) throws Exception {
		QaRecordingVO vo = lock(recordNo);
		String aftStatCd = QaRecordingFlow.RULE.next("allocate", vo.getStatCd());
		QaRecordingValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String recordNo, LoginVO user, String reasonCn) throws Exception {
		QaRecordingVO vo = lock(recordNo);
		String aftStatCd = QaRecordingFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String recordNo, LoginVO user, String reasonCn) throws Exception {
		QaRecordingVO vo = lock(recordNo);
		String aftStatCd = QaRecordingFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String recordNo, LoginVO user, String reasonCn) throws Exception {
		QaRecordingVO vo = lock(recordNo);
		String aftStatCd = QaRecordingFlow.RULE.next("finish", vo.getStatCd());
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String recordNo, LoginVO user, String reasonCn) throws Exception {
		QaRecordingVO vo = lock(recordNo);
		String aftStatCd = QaRecordingFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private QaRecordingVO lock(String recordNo) throws Exception {
		QaRecordingVO vo = qaRecordingProcMapper.selectForUpdate(recordNo);
		if (vo == null) {
			throw new BizRuleException("녹취 정보가 없습니다. 번호: " + recordNo);
		}
		return vo;
	}

	private void changeStatus(QaRecordingVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("recordNo", vo.getRecordNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (qaRecordingProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "녹취", vo.getRecordNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(QaRecordingVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		QaRecordingHistVO row = new QaRecordingHistVO();
		row.setRecordNo(vo.getRecordNo());
		row.setHistSeq(String.valueOf(qaRecordingProcMapper.selectNextHistSeq(vo.getRecordNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setRecordDt(vo.getRecordDt());
		row.setChgTypeCd(QaRecordingFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(QaRecordingFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(QaRecordingFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		qaRecordingHistDAO.insertQaRecordingHist(row);
	}

	@Override
	public List<?> retrieveHistory(String recordNo) throws Exception {
		return qaRecordingProcMapper.selectHistory(recordNo);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		qaRecordingProcMapper.deleteOpenTrgt(extrDt);
		return qaRecordingProcMapper.insertTrgt(param);
	}

	@Override
	public List<QaRecordingTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return qaRecordingProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(QaRecordingTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		qaRecordingProcMapper.updateTrgtResult(param);
	}

	@Override
	public void recordError(String recordNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(recordNo), errCd, errCn, user);
	}

	private void registError(QaRecordingVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		QaRecordingErrVO row = new QaRecordingErrVO();
		row.setRecordNo(vo.getRecordNo());
		row.setErrSeq(String.valueOf(qaRecordingProcMapper.selectNextErrSeq(vo.getRecordNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setRecordDt(vo.getRecordDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("녹취 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		qaRecordingErrDAO.insertQaRecordingErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return qaRecordingProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<QaRecordingVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", QaRecordingFlow.openStates());
		return qaRecordingProcMapper.selectOverdue(param);
	}

	@Override
	public List<QaRecordingVO> retrieveForExport(String stdDt) throws Exception {
		return qaRecordingProcMapper.selectForExport(stdDt);
	}
}
