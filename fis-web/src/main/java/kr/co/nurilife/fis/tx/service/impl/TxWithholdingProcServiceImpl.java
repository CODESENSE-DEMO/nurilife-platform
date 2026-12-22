package kr.co.nurilife.fis.tx.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxWithholdingCrctVO;
import kr.co.nurilife.fis.tx.service.TxWithholdingFlow;
import kr.co.nurilife.fis.tx.service.TxWithholdingHistVO;
import kr.co.nurilife.fis.tx.service.TxWithholdingProcService;
import kr.co.nurilife.fis.tx.service.TxWithholdingReconVO;
import kr.co.nurilife.fis.tx.service.TxWithholdingVO;
import kr.co.nurilife.fis.tx.service.TxWithholdingValidator;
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
 * @Class Name : TxWithholdingProcServiceImpl.java
 * @Description : 원천세 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     윤태식         최초생성
 * @ 2015.09.25     장혜린         CSR-2015-0119 불필요 로그 정리
 * @ 2023.07.20     오지은         CSR-2023-0519 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txWithholdingProcService")
public class TxWithholdingProcServiceImpl extends EgovAbstractServiceImpl implements TxWithholdingProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** TxWithholdingProcMapper */
	@Resource(name = "txWithholdingProcMapper")
	private TxWithholdingProcMapper txWithholdingProcMapper;

	/** TxWithholdingHistDAO */
	@Resource(name = "txWithholdingHistDAO")
	private TxWithholdingHistDAO txWithholdingHistDAO;

	/** TxWithholdingCrctDAO */
	@Resource(name = "txWithholdingCrctDAO")
	private TxWithholdingCrctDAO txWithholdingCrctDAO;

	/** TxWithholdingReconDAO */
	@Resource(name = "txWithholdingReconDAO")
	private TxWithholdingReconDAO txWithholdingReconDAO;

	@Override
	public void requestAprv(String withholdNo, LoginVO user, String reasonCn) throws Exception {
		TxWithholdingVO vo = lock(withholdNo);
		String aftStatCd = TxWithholdingFlow.RULE.next("requestAprv", vo.getStatCd());
		TxWithholdingValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
	}

	@Override
	public void approve(String withholdNo, LoginVO user, String reasonCn) throws Exception {
		TxWithholdingVO vo = lock(withholdNo);
		String aftStatCd = TxWithholdingFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
	}

	@Override
	public void reject(String withholdNo, LoginVO user, String reasonCn) throws Exception {
		TxWithholdingVO vo = lock(withholdNo);
		String aftStatCd = TxWithholdingFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
	}

	@Override
	public void post(String withholdNo, LoginVO user, String reasonCn) throws Exception {
		TxWithholdingVO vo = lock(withholdNo);
		String aftStatCd = TxWithholdingFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String withholdNo, LoginVO user, String reasonCn) throws Exception {
		TxWithholdingVO vo = lock(withholdNo);
		String aftStatCd = TxWithholdingFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private TxWithholdingVO lock(String withholdNo) throws Exception {
		TxWithholdingVO vo = txWithholdingProcMapper.selectForUpdate(withholdNo);
		if (vo == null) {
			throw new BizRuleException("원천세 정보가 없습니다. 번호: " + withholdNo);
		}
		return vo;
	}

	private void changeStatus(TxWithholdingVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("withholdNo", vo.getWithholdNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (txWithholdingProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "원천세", vo.getWithholdNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(TxWithholdingVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		TxWithholdingHistVO row = new TxWithholdingHistVO();
		row.setWithholdNo(vo.getWithholdNo());
		row.setHistSeq(String.valueOf(txWithholdingProcMapper.selectNextHistSeq(vo.getWithholdNo())));
		row.setEarnerNm(vo.getEarnerNm());
		row.setIncomeAmt(vo.getIncomeAmt());
		row.setChgTypeCd(TxWithholdingFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(TxWithholdingFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(TxWithholdingFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		txWithholdingHistDAO.insertTxWithholdingHist(row);
	}

	@Override
	public List<?> retrieveHistory(String withholdNo) throws Exception {
		return txWithholdingProcMapper.selectHistory(withholdNo);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(TxWithholdingVO vo) throws Exception {
		String ym = vo.getReportDt().substring(0, 6);
		if (txWithholdingProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (txWithholdingProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", txWithholdingProcMapper.selectReopenCnt(closeYm));
		txWithholdingProcMapper.deleteMonCls(closeYm);
		return txWithholdingProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (txWithholdingProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (txWithholdingProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = txWithholdingProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		TxWithholdingReconVO row = new TxWithholdingReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(txWithholdingProcMapper.selectNextReconSeq(stdDt)));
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
		txWithholdingReconDAO.insertTxWithholdingRecon(row);
		return matched;
	}

	@Override
	public void correct(String withholdNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		TxWithholdingVO vo = lock(withholdNo);
		TxWithholdingCrctVO row = new TxWithholdingCrctVO();
		row.setWithholdNo(withholdNo);
		row.setCrctSeq(String.valueOf(txWithholdingProcMapper.selectNextCrctSeq(withholdNo)));
		row.setEarnerNm(vo.getEarnerNm());
		row.setIncomeAmt(vo.getIncomeAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("지급소득금액");
		row.setBefCrctAmt(vo.getIncomeAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setIncomeAmt(aftValue);
		TxWithholdingValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("withholdNo", withholdNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		txWithholdingProcMapper.updateCorrectValue(param);
		txWithholdingCrctDAO.insertTxWithholdingCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return txWithholdingProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<TxWithholdingVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", TxWithholdingFlow.openStates());
		return txWithholdingProcMapper.selectOverdue(param);
	}

	@Override
	public List<TxWithholdingVO> retrieveForExport(String stdDt) throws Exception {
		return txWithholdingProcMapper.selectForExport(stdDt);
	}
}
