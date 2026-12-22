package kr.co.nurilife.sfa.ld.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseAprvVO;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseCrctVO;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseFlow;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseHistVO;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseProcService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseReconVO;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseVO;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseValidator;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdDbPurchaseProcServiceImpl.java
 * @Description : DB구매 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     권혁진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldDbPurchaseProcService")
public class LdDbPurchaseProcServiceImpl extends EgovAbstractServiceImpl implements LdDbPurchaseProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** LdDbPurchaseProcMapper */
	@Resource(name = "ldDbPurchaseProcMapper")
	private LdDbPurchaseProcMapper ldDbPurchaseProcMapper;

	/** LdDbPurchaseHistMapper */
	@Resource(name = "ldDbPurchaseHistMapper")
	private LdDbPurchaseHistMapper ldDbPurchaseHistMapper;

	/** LdDbPurchaseAprvMapper */
	@Resource(name = "ldDbPurchaseAprvMapper")
	private LdDbPurchaseAprvMapper ldDbPurchaseAprvMapper;

	/** LdDbPurchaseCrctMapper */
	@Resource(name = "ldDbPurchaseCrctMapper")
	private LdDbPurchaseCrctMapper ldDbPurchaseCrctMapper;

	/** LdDbPurchaseReconMapper */
	@Resource(name = "ldDbPurchaseReconMapper")
	private LdDbPurchaseReconMapper ldDbPurchaseReconMapper;

	@Override
	public void assign(String purchaseNo, LoginVO user, String reasonCn) throws Exception {
		LdDbPurchaseVO vo = lock(purchaseNo);
		String aftStatCd = LdDbPurchaseFlow.RULE.next("assign", vo.getStatCd());
		LdDbPurchaseValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String purchaseNo, LoginVO user, String reasonCn) throws Exception {
		LdDbPurchaseVO vo = lock(purchaseNo);
		String aftStatCd = LdDbPurchaseFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String purchaseNo, LoginVO user, String reasonCn) throws Exception {
		LdDbPurchaseVO vo = lock(purchaseNo);
		String aftStatCd = LdDbPurchaseFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String purchaseNo, LoginVO user, String reasonCn) throws Exception {
		LdDbPurchaseVO vo = lock(purchaseNo);
		String aftStatCd = LdDbPurchaseFlow.RULE.next("complete", vo.getStatCd());
		if (ldDbPurchaseProcMapper.selectPendingAprvCnt(purchaseNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String purchaseNo, LoginVO user, String reasonCn) throws Exception {
		LdDbPurchaseVO vo = lock(purchaseNo);
		String aftStatCd = LdDbPurchaseFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private LdDbPurchaseVO lock(String purchaseNo) throws Exception {
		LdDbPurchaseVO vo = ldDbPurchaseProcMapper.selectForUpdate(purchaseNo);
		if (vo == null) {
			throw new BizRuleException("DB구매 정보가 없습니다. 번호: " + purchaseNo);
		}
		return vo;
	}

	private void changeStatus(LdDbPurchaseVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("purchaseNo", vo.getPurchaseNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ldDbPurchaseProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "DB구매", vo.getPurchaseNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(LdDbPurchaseVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		LdDbPurchaseHistVO row = new LdDbPurchaseHistVO();
		row.setPurchaseNo(vo.getPurchaseNo());
		row.setHistSeq(String.valueOf(ldDbPurchaseProcMapper.selectNextHistSeq(vo.getPurchaseNo())));
		row.setSupplierNm(vo.getSupplierNm());
		row.setPurchaseAmt(vo.getPurchaseAmt());
		row.setChgTypeCd(LdDbPurchaseFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(LdDbPurchaseFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(LdDbPurchaseFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ldDbPurchaseHistMapper.registLdDbPurchaseHist(row);
	}

	@Override
	public List<?> retrieveHistory(String purchaseNo) throws Exception {
		return ldDbPurchaseProcMapper.selectHistory(purchaseNo);
	}

	private void registApproval(LdDbPurchaseVO vo, LoginVO user, String opinionCn) throws Exception {
		LdDbPurchaseAprvVO row = new LdDbPurchaseAprvVO();
		row.setPurchaseNo(vo.getPurchaseNo());
		row.setAprvSeq(String.valueOf(ldDbPurchaseProcMapper.selectNextAprvSeq(vo.getPurchaseNo())));
		row.setSupplierNm(vo.getSupplierNm());
		row.setPurchaseAmt(vo.getPurchaseAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ldDbPurchaseAprvMapper.registLdDbPurchaseAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String purchaseNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("purchaseNo", purchaseNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (ldDbPurchaseProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String purchaseNo, LoginVO user, String opinionCn) throws Exception {
		LdDbPurchaseVO vo = lock(purchaseNo);
		if (ldDbPurchaseProcMapper.selectPendingAprvCnt(purchaseNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String purchaseNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(purchaseNo);
		if (user.getUserId().equals(ldDbPurchaseProcMapper.selectAprvRequester(purchaseNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(purchaseNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = ldDbPurchaseProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		LdDbPurchaseReconVO row = new LdDbPurchaseReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(ldDbPurchaseProcMapper.selectNextReconSeq(stdDt)));
		row.setSrcSysCd(srcSysCd);
		row.setSrcCnt(String.valueOf(srcCnt));
		row.setSrcAmt(AmtUtil.toStr(srcAmt));
		row.setTgtCnt(AmtUtil.toStr(tgtCnt));
		row.setTgtAmt(AmtUtil.toStr(tgtAmt));
		row.setDiffCnt(AmtUtil.toStr(diffCnt));
		row.setDiffAmt(AmtUtil.toStr(diffAmt));
		row.setReconStatCd(matched ? "01" : "02");
		row.setReconUserId(user.getUserId());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ldDbPurchaseReconMapper.registLdDbPurchaseRecon(row);
		return matched;
	}

	@Override
	public void correct(String purchaseNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		LdDbPurchaseVO vo = lock(purchaseNo);
		LdDbPurchaseCrctVO row = new LdDbPurchaseCrctVO();
		row.setPurchaseNo(purchaseNo);
		row.setCrctSeq(String.valueOf(ldDbPurchaseProcMapper.selectNextCrctSeq(purchaseNo)));
		row.setSupplierNm(vo.getSupplierNm());
		row.setPurchaseAmt(vo.getPurchaseAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("구매금액");
		row.setBefCrctAmt(vo.getPurchaseAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setPurchaseAmt(aftValue);
		LdDbPurchaseValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("purchaseNo", purchaseNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		ldDbPurchaseProcMapper.updateCorrectValue(param);
		ldDbPurchaseCrctMapper.registLdDbPurchaseCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<LdDbPurchaseVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", LdDbPurchaseFlow.openStates());
		return ldDbPurchaseProcMapper.selectOverdue(param);
	}

	@Override
	public List<LdDbPurchaseVO> retrieveForExport(String stdDt) throws Exception {
		return ldDbPurchaseProcMapper.selectForExport(stdDt);
	}
}
