package kr.co.nurilife.fis.ar.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArReceivableCrctVO;
import kr.co.nurilife.fis.ar.service.ArReceivableFlow;
import kr.co.nurilife.fis.ar.service.ArReceivableHistVO;
import kr.co.nurilife.fis.ar.service.ArReceivableProcService;
import kr.co.nurilife.fis.ar.service.ArReceivableReconVO;
import kr.co.nurilife.fis.ar.service.ArReceivableVO;
import kr.co.nurilife.fis.ar.service.ArReceivableValidator;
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
 * @Class Name : ArReceivableProcServiceImpl.java
 * @Description : 미수채권 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     정수진         최초생성
 * @ 2019.01.18     이정민         CSR-2019-0193 운영 오류 수정
 * @ 2020.12.08     서준호         CSR-2020-0533 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arReceivableProcService")
public class ArReceivableProcServiceImpl extends EgovAbstractServiceImpl implements ArReceivableProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** ArReceivableProcMapper */
	@Resource(name = "arReceivableProcMapper")
	private ArReceivableProcMapper arReceivableProcMapper;

	/** ArReceivableHistDAO */
	@Resource(name = "arReceivableHistDAO")
	private ArReceivableHistDAO arReceivableHistDAO;

	/** ArReceivableCrctDAO */
	@Resource(name = "arReceivableCrctDAO")
	private ArReceivableCrctDAO arReceivableCrctDAO;

	/** ArReceivableReconDAO */
	@Resource(name = "arReceivableReconDAO")
	private ArReceivableReconDAO arReceivableReconDAO;

	@Override
	public void requestAprv(String recvNo, LoginVO user, String reasonCn) throws Exception {
		ArReceivableVO vo = lock(recvNo);
		String aftStatCd = ArReceivableFlow.RULE.next("requestAprv", vo.getStatCd());
		ArReceivableValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
	}

	@Override
	public void approve(String recvNo, LoginVO user, String reasonCn) throws Exception {
		ArReceivableVO vo = lock(recvNo);
		String aftStatCd = ArReceivableFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
	}

	@Override
	public void reject(String recvNo, LoginVO user, String reasonCn) throws Exception {
		ArReceivableVO vo = lock(recvNo);
		String aftStatCd = ArReceivableFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
	}

	@Override
	public void post(String recvNo, LoginVO user, String reasonCn) throws Exception {
		ArReceivableVO vo = lock(recvNo);
		String aftStatCd = ArReceivableFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String recvNo, LoginVO user, String reasonCn) throws Exception {
		ArReceivableVO vo = lock(recvNo);
		String aftStatCd = ArReceivableFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private ArReceivableVO lock(String recvNo) throws Exception {
		ArReceivableVO vo = arReceivableProcMapper.selectForUpdate(recvNo);
		if (vo == null) {
			throw new BizRuleException("미수채권 정보가 없습니다. 번호: " + recvNo);
		}
		return vo;
	}

	private void changeStatus(ArReceivableVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("recvNo", vo.getRecvNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (arReceivableProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "미수채권", vo.getRecvNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(ArReceivableVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		ArReceivableHistVO row = new ArReceivableHistVO();
		row.setRecvNo(vo.getRecvNo());
		row.setHistSeq(String.valueOf(arReceivableProcMapper.selectNextHistSeq(vo.getRecvNo())));
		row.setDebtorNm(vo.getDebtorNm());
		row.setPrincipalAmt(vo.getPrincipalAmt());
		row.setChgTypeCd(ArReceivableFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(ArReceivableFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(ArReceivableFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		arReceivableHistDAO.insertArReceivableHist(row);
	}

	@Override
	public List<?> retrieveHistory(String recvNo) throws Exception {
		return arReceivableProcMapper.selectHistory(recvNo);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(ArReceivableVO vo) throws Exception {
		String ym = vo.getOccurDt().substring(0, 6);
		if (arReceivableProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (arReceivableProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", arReceivableProcMapper.selectReopenCnt(closeYm));
		arReceivableProcMapper.deleteMonCls(closeYm);
		return arReceivableProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (arReceivableProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (arReceivableProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = arReceivableProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		ArReceivableReconVO row = new ArReceivableReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(arReceivableProcMapper.selectNextReconSeq(stdDt)));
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
		arReceivableReconDAO.insertArReceivableRecon(row);
		return matched;
	}

	@Override
	public void correct(String recvNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		ArReceivableVO vo = lock(recvNo);
		ArReceivableCrctVO row = new ArReceivableCrctVO();
		row.setRecvNo(recvNo);
		row.setCrctSeq(String.valueOf(arReceivableProcMapper.selectNextCrctSeq(recvNo)));
		row.setDebtorNm(vo.getDebtorNm());
		row.setPrincipalAmt(vo.getPrincipalAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("원금금액");
		row.setBefCrctAmt(vo.getPrincipalAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setPrincipalAmt(aftValue);
		ArReceivableValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("recvNo", recvNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		arReceivableProcMapper.updateCorrectValue(param);
		arReceivableCrctDAO.insertArReceivableCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return arReceivableProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<ArReceivableVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", ArReceivableFlow.openStates());
		return arReceivableProcMapper.selectOverdue(param);
	}

	@Override
	public List<ArReceivableVO> retrieveForExport(String stdDt) throws Exception {
		return arReceivableProcMapper.selectForExport(stdDt);
	}
}
