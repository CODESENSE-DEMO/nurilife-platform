package kr.co.nurilife.fis.tx.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceErrVO;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceFlow;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceHistVO;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceNotiVO;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceProcService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceReconVO;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceVO;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceValidator;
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
 * @Class Name : TxTaxInvoiceProcServiceImpl.java
 * @Description : 세금계산서 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     서준호         최초생성
 * @ 2023.05.08     권혁진         CSR-2023-0212 상품 개정 반영
 * @ 2024.08.15     조은비         CSR-2024-0132 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txTaxInvoiceProcService")
public class TxTaxInvoiceProcServiceImpl extends EgovAbstractServiceImpl implements TxTaxInvoiceProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** TxTaxInvoiceProcMapper */
	@Resource(name = "txTaxInvoiceProcMapper")
	private TxTaxInvoiceProcMapper txTaxInvoiceProcMapper;

	/** TxTaxInvoiceHistDAO */
	@Resource(name = "txTaxInvoiceHistDAO")
	private TxTaxInvoiceHistDAO txTaxInvoiceHistDAO;

	/** TxTaxInvoiceErrDAO */
	@Resource(name = "txTaxInvoiceErrDAO")
	private TxTaxInvoiceErrDAO txTaxInvoiceErrDAO;

	/** TxTaxInvoiceNotiDAO */
	@Resource(name = "txTaxInvoiceNotiDAO")
	private TxTaxInvoiceNotiDAO txTaxInvoiceNotiDAO;

	/** TxTaxInvoiceReconDAO */
	@Resource(name = "txTaxInvoiceReconDAO")
	private TxTaxInvoiceReconDAO txTaxInvoiceReconDAO;

	@Override
	public void requestAprv(String invoiceNo, LoginVO user, String reasonCn) throws Exception {
		TxTaxInvoiceVO vo = lock(invoiceNo);
		String aftStatCd = TxTaxInvoiceFlow.RULE.next("requestAprv", vo.getStatCd());
		TxTaxInvoiceValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
	}

	@Override
	public void approve(String invoiceNo, LoginVO user, String reasonCn) throws Exception {
		TxTaxInvoiceVO vo = lock(invoiceNo);
		String aftStatCd = TxTaxInvoiceFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
	}

	@Override
	public void reject(String invoiceNo, LoginVO user, String reasonCn) throws Exception {
		TxTaxInvoiceVO vo = lock(invoiceNo);
		String aftStatCd = TxTaxInvoiceFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
	}

	@Override
	public void post(String invoiceNo, LoginVO user, String reasonCn) throws Exception {
		TxTaxInvoiceVO vo = lock(invoiceNo);
		String aftStatCd = TxTaxInvoiceFlow.RULE.next("post", vo.getStatCd());
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String invoiceNo, LoginVO user, String reasonCn) throws Exception {
		TxTaxInvoiceVO vo = lock(invoiceNo);
		String aftStatCd = TxTaxInvoiceFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private TxTaxInvoiceVO lock(String invoiceNo) throws Exception {
		TxTaxInvoiceVO vo = txTaxInvoiceProcMapper.selectForUpdate(invoiceNo);
		if (vo == null) {
			throw new BizRuleException("세금계산서 정보가 없습니다. 번호: " + invoiceNo);
		}
		return vo;
	}

	private void changeStatus(TxTaxInvoiceVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("invoiceNo", vo.getInvoiceNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (txTaxInvoiceProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "세금계산서", vo.getInvoiceNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(TxTaxInvoiceVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		TxTaxInvoiceHistVO row = new TxTaxInvoiceHistVO();
		row.setInvoiceNo(vo.getInvoiceNo());
		row.setHistSeq(String.valueOf(txTaxInvoiceProcMapper.selectNextHistSeq(vo.getInvoiceNo())));
		row.setBuyerNm(vo.getBuyerNm());
		row.setSupplyAmt(vo.getSupplyAmt());
		row.setChgTypeCd(TxTaxInvoiceFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(TxTaxInvoiceFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(TxTaxInvoiceFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		txTaxInvoiceHistDAO.insertTxTaxInvoiceHist(row);
	}

	@Override
	public List<?> retrieveHistory(String invoiceNo) throws Exception {
		return txTaxInvoiceProcMapper.selectHistory(invoiceNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(TxTaxInvoiceVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		TxTaxInvoiceNotiVO row = new TxTaxInvoiceNotiVO();
		row.setInvoiceNo(vo.getInvoiceNo());
		row.setNotiSeq(String.valueOf(txTaxInvoiceProcMapper.selectNextNotiSeq(vo.getInvoiceNo())));
		row.setBuyerNm(vo.getBuyerNm());
		row.setSupplyAmt(vo.getSupplyAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(TxTaxInvoiceFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[세금계산서] " + TxTaxInvoiceFlow.actionName(action));
		row.setNotiCn(vo.getInvoiceNo() + " 건이 " + TxTaxInvoiceFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		txTaxInvoiceNotiDAO.insertTxTaxInvoiceNoti(row);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = txTaxInvoiceProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		TxTaxInvoiceReconVO row = new TxTaxInvoiceReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(txTaxInvoiceProcMapper.selectNextReconSeq(stdDt)));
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
		txTaxInvoiceReconDAO.insertTxTaxInvoiceRecon(row);
		return matched;
	}

	@Override
	public void recordError(String invoiceNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(invoiceNo), errCd, errCn, user);
	}

	private void registError(TxTaxInvoiceVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		TxTaxInvoiceErrVO row = new TxTaxInvoiceErrVO();
		row.setInvoiceNo(vo.getInvoiceNo());
		row.setErrSeq(String.valueOf(txTaxInvoiceProcMapper.selectNextErrSeq(vo.getInvoiceNo())));
		row.setBuyerNm(vo.getBuyerNm());
		row.setSupplyAmt(vo.getSupplyAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("세금계산서 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		txTaxInvoiceErrDAO.insertTxTaxInvoiceErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<TxTaxInvoiceVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", TxTaxInvoiceFlow.openStates());
		return txTaxInvoiceProcMapper.selectOverdue(param);
	}

	@Override
	public List<TxTaxInvoiceVO> retrieveForExport(String stdDt) throws Exception {
		return txTaxInvoiceProcMapper.selectForExport(stdDt);
	}
}
