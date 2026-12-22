package kr.co.nurilife.ccs.ct.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtScriptAprvVO;
import kr.co.nurilife.ccs.ct.service.CtScriptCrctVO;
import kr.co.nurilife.ccs.ct.service.CtScriptFlow;
import kr.co.nurilife.ccs.ct.service.CtScriptHistVO;
import kr.co.nurilife.ccs.ct.service.CtScriptProcService;
import kr.co.nurilife.ccs.ct.service.CtScriptVO;
import kr.co.nurilife.ccs.ct.service.CtScriptValidator;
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
 * @Class Name : CtScriptProcServiceImpl.java
 * @Description : 상담스크립트 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     강민호         최초생성
 * @ 2021.04.05     신미경         CSR-2021-0169 권한 체크 추가
 * @ 2022.02.27     오지은         CSR-2022-0277 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctScriptProcService")
public class CtScriptProcServiceImpl extends EgovAbstractServiceImpl implements CtScriptProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** CtScriptProcMapper */
	@Resource(name = "ctScriptProcMapper")
	private CtScriptProcMapper ctScriptProcMapper;

	/** CtScriptHistDAO */
	@Resource(name = "ctScriptHistDAO")
	private CtScriptHistDAO ctScriptHistDAO;

	/** CtScriptAprvDAO */
	@Resource(name = "ctScriptAprvDAO")
	private CtScriptAprvDAO ctScriptAprvDAO;

	/** CtScriptCrctDAO */
	@Resource(name = "ctScriptCrctDAO")
	private CtScriptCrctDAO ctScriptCrctDAO;

	@Override
	public void allocate(String scriptNo, LoginVO user, String reasonCn) throws Exception {
		CtScriptVO vo = lock(scriptNo);
		String aftStatCd = CtScriptFlow.RULE.next("allocate", vo.getStatCd());
		CtScriptValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String scriptNo, LoginVO user, String reasonCn) throws Exception {
		CtScriptVO vo = lock(scriptNo);
		String aftStatCd = CtScriptFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String scriptNo, LoginVO user, String reasonCn) throws Exception {
		CtScriptVO vo = lock(scriptNo);
		String aftStatCd = CtScriptFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String scriptNo, LoginVO user, String reasonCn) throws Exception {
		CtScriptVO vo = lock(scriptNo);
		String aftStatCd = CtScriptFlow.RULE.next("finish", vo.getStatCd());
		if (ctScriptProcMapper.selectPendingAprvCnt(scriptNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String scriptNo, LoginVO user, String reasonCn) throws Exception {
		CtScriptVO vo = lock(scriptNo);
		String aftStatCd = CtScriptFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CtScriptVO lock(String scriptNo) throws Exception {
		CtScriptVO vo = ctScriptProcMapper.selectForUpdate(scriptNo);
		if (vo == null) {
			throw new BizRuleException("상담스크립트 정보가 없습니다. 번호: " + scriptNo);
		}
		return vo;
	}

	private void changeStatus(CtScriptVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("scriptNo", vo.getScriptNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ctScriptProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "상담스크립트", vo.getScriptNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CtScriptVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CtScriptHistVO row = new CtScriptHistVO();
		row.setScriptNo(vo.getScriptNo());
		row.setHistSeq(String.valueOf(ctScriptProcMapper.selectNextHistSeq(vo.getScriptNo())));
		row.setScriptNm(vo.getScriptNm());
		row.setApplyStartDt(vo.getApplyStartDt());
		row.setChgTypeCd(CtScriptFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CtScriptFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CtScriptFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ctScriptHistDAO.insertCtScriptHist(row);
	}

	@Override
	public List<?> retrieveHistory(String scriptNo) throws Exception {
		return ctScriptProcMapper.selectHistory(scriptNo);
	}

	private void registApproval(CtScriptVO vo, LoginVO user, String opinionCn) throws Exception {
		CtScriptAprvVO row = new CtScriptAprvVO();
		row.setScriptNo(vo.getScriptNo());
		row.setAprvSeq(String.valueOf(ctScriptProcMapper.selectNextAprvSeq(vo.getScriptNo())));
		row.setScriptNm(vo.getScriptNm());
		row.setApplyStartDt(vo.getApplyStartDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ctScriptAprvDAO.insertCtScriptAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String scriptNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("scriptNo", scriptNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (ctScriptProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String scriptNo, LoginVO user, String opinionCn) throws Exception {
		CtScriptVO vo = lock(scriptNo);
		if (ctScriptProcMapper.selectPendingAprvCnt(scriptNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String scriptNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(scriptNo);
		if (user.getUserId().equals(ctScriptProcMapper.selectAprvRequester(scriptNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(scriptNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public void correct(String scriptNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		CtScriptVO vo = lock(scriptNo);
		CtScriptCrctVO row = new CtScriptCrctVO();
		row.setScriptNo(scriptNo);
		row.setCrctSeq(String.valueOf(ctScriptProcMapper.selectNextCrctSeq(scriptNo)));
		row.setScriptNm(vo.getScriptNm());
		row.setApplyStartDt(vo.getApplyStartDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("스크립트명");
		row.setBefCrctCn(vo.getScriptNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setScriptNm(aftValue);
		CtScriptValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("scriptNo", scriptNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		ctScriptProcMapper.updateCorrectValue(param);
		ctScriptCrctDAO.insertCtScriptCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ctScriptProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CtScriptVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CtScriptFlow.openStates());
		return ctScriptProcMapper.selectOverdue(param);
	}

	@Override
	public List<CtScriptVO> retrieveForExport(String stdDt) throws Exception {
		return ctScriptProcMapper.selectForExport(stdDt);
	}
}
