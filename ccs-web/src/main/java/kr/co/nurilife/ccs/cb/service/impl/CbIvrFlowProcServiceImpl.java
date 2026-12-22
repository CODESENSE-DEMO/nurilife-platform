package kr.co.nurilife.ccs.cb.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowAprvVO;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowFlow;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowHistVO;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowProcService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowVO;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowValidator;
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
 * @Class Name : CbIvrFlowProcServiceImpl.java
 * @Description : ARS시나리오 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     한승우         최초생성
 * @ 2015.10.20     정수진         CSR-2015-0377 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbIvrFlowProcService")
public class CbIvrFlowProcServiceImpl extends EgovAbstractServiceImpl implements CbIvrFlowProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbIvrFlowProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** CbIvrFlowProcMapper */
	@Resource(name = "cbIvrFlowProcMapper")
	private CbIvrFlowProcMapper cbIvrFlowProcMapper;

	/** CbIvrFlowHistDAO */
	@Resource(name = "cbIvrFlowHistDAO")
	private CbIvrFlowHistDAO cbIvrFlowHistDAO;

	/** CbIvrFlowAprvDAO */
	@Resource(name = "cbIvrFlowAprvDAO")
	private CbIvrFlowAprvDAO cbIvrFlowAprvDAO;

	@Override
	public void allocate(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception {
		CbIvrFlowVO vo = lock(ivrFlowNo);
		String aftStatCd = CbIvrFlowFlow.RULE.next("allocate", vo.getStatCd());
		CbIvrFlowValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception {
		CbIvrFlowVO vo = lock(ivrFlowNo);
		String aftStatCd = CbIvrFlowFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception {
		CbIvrFlowVO vo = lock(ivrFlowNo);
		String aftStatCd = CbIvrFlowFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception {
		CbIvrFlowVO vo = lock(ivrFlowNo);
		String aftStatCd = CbIvrFlowFlow.RULE.next("finish", vo.getStatCd());
		if (cbIvrFlowProcMapper.selectPendingAprvCnt(ivrFlowNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception {
		CbIvrFlowVO vo = lock(ivrFlowNo);
		String aftStatCd = CbIvrFlowFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CbIvrFlowVO lock(String ivrFlowNo) throws Exception {
		CbIvrFlowVO vo = cbIvrFlowProcMapper.selectForUpdate(ivrFlowNo);
		if (vo == null) {
			throw new BizRuleException("ARS시나리오 정보가 없습니다. 번호: " + ivrFlowNo);
		}
		return vo;
	}

	private void changeStatus(CbIvrFlowVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("ivrFlowNo", vo.getIvrFlowNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (cbIvrFlowProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "ARS시나리오", vo.getIvrFlowNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CbIvrFlowVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CbIvrFlowHistVO row = new CbIvrFlowHistVO();
		row.setIvrFlowNo(vo.getIvrFlowNo());
		row.setHistSeq(String.valueOf(cbIvrFlowProcMapper.selectNextHistSeq(vo.getIvrFlowNo())));
		row.setIvrFlowNm(vo.getIvrFlowNm());
		row.setApplyStartDt(vo.getApplyStartDt());
		row.setChgTypeCd(CbIvrFlowFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CbIvrFlowFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CbIvrFlowFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cbIvrFlowHistDAO.insertCbIvrFlowHist(row);
	}

	@Override
	public List<?> retrieveHistory(String ivrFlowNo) throws Exception {
		return cbIvrFlowProcMapper.selectHistory(ivrFlowNo);
	}

	private void registApproval(CbIvrFlowVO vo, LoginVO user, String opinionCn) throws Exception {
		CbIvrFlowAprvVO row = new CbIvrFlowAprvVO();
		row.setIvrFlowNo(vo.getIvrFlowNo());
		row.setAprvSeq(String.valueOf(cbIvrFlowProcMapper.selectNextAprvSeq(vo.getIvrFlowNo())));
		row.setIvrFlowNm(vo.getIvrFlowNm());
		row.setApplyStartDt(vo.getApplyStartDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cbIvrFlowAprvDAO.insertCbIvrFlowAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String ivrFlowNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("ivrFlowNo", ivrFlowNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (cbIvrFlowProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String ivrFlowNo, LoginVO user, String opinionCn) throws Exception {
		CbIvrFlowVO vo = lock(ivrFlowNo);
		if (cbIvrFlowProcMapper.selectPendingAprvCnt(ivrFlowNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String ivrFlowNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(ivrFlowNo);
		if (user.getUserId().equals(cbIvrFlowProcMapper.selectAprvRequester(ivrFlowNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(ivrFlowNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return cbIvrFlowProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CbIvrFlowVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CbIvrFlowFlow.openStates());
		return cbIvrFlowProcMapper.selectOverdue(param);
	}

	@Override
	public List<CbIvrFlowVO> retrieveForExport(String stdDt) throws Exception {
		return cbIvrFlowProcMapper.selectForExport(stdDt);
	}
}
