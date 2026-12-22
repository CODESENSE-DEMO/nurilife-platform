package kr.co.nurilife.fis.tx.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.batch.TxTaxInvoiceBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 세금계산서 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class TxTaxInvoiceDbTest extends DbTestBase {

	@Resource(name = "txTaxInvoiceService")
	private TxTaxInvoiceService txTaxInvoiceService;

	@Resource(name = "txTaxInvoiceProcService")
	private TxTaxInvoiceProcService txTaxInvoiceProcService;

	@Resource(name = "txTaxInvoiceBatchJob")
	private TxTaxInvoiceBatchJob txTaxInvoiceBatchJob;

	@Resource(name = "txTaxInvoiceHistService")
	private TxTaxInvoiceHistService txTaxInvoiceHistService;

	@Resource(name = "txTaxInvoiceErrService")
	private TxTaxInvoiceErrService txTaxInvoiceErrService;

	@Resource(name = "txTaxInvoiceReconService")
	private TxTaxInvoiceReconService txTaxInvoiceReconService;

	@Resource(name = "txTaxInvoiceNotiService")
	private TxTaxInvoiceNotiService txTaxInvoiceNotiService;

	private static final String NO = "TTTI00002024001";

	private TxTaxInvoiceVO sample() {
		TxTaxInvoiceVO vo = new TxTaxInvoiceVO();
		vo.setWriteDt("20220708");
		vo.setSendDt("20220723");
		vo.setSupplierBizNo("579-93-15087");
		vo.setBuyerBizNo("184-08-57919");
		vo.setBuyerNm("매입자명 1");
		vo.setSupplyAmt("3000000");
		vo.setTaxAmt("300000");
		vo.setInvoiceTypeCd("03");
		vo.setNtsAprvNo("NT00003685");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setInvoiceNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		txTaxInvoiceService.insertTxTaxInvoice(sample());
		txTaxInvoiceProcService.requestAprv(NO, user("user01"), "정상 처리");
		txTaxInvoiceProcService.approve(NO, user("user02"), "정상 처리");
		txTaxInvoiceProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", txTaxInvoiceService.selectTxTaxInvoice(sample()).getStatCd());
		assertEquals(3, txTaxInvoiceProcService.retrieveHistory(NO).size());
		try {
			txTaxInvoiceProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		TxTaxInvoiceVO vo = sample();
		vo.setStatCd("04");
		txTaxInvoiceService.insertTxTaxInvoice(vo);
		assertEquals("01", txTaxInvoiceService.selectTxTaxInvoice(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		txTaxInvoiceService.insertTxTaxInvoice(sample());
		txTaxInvoiceService.updateTxTaxInvoice(sample());
		txTaxInvoiceProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			txTaxInvoiceService.updateTxTaxInvoice(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			txTaxInvoiceService.deleteTxTaxInvoice(sample());
			fail("삭제되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("삭제할 수 없습니다"));
		}
	}

	@Test
	public void 목록과_현황_조회() throws Exception {
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(10);
		assertEquals(10, txTaxInvoiceService.selectTxTaxInvoiceList(searchVO).size());
		assertTrue(txTaxInvoiceService.selectTxTaxInvoiceListTotCnt(searchVO) >= 15);
		assertFalse(txTaxInvoiceProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(txTaxInvoiceProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		txTaxInvoiceService.insertTxTaxInvoice(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = txTaxInvoiceBatchJob.exportFile("20220708", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = txTaxInvoiceBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		txTaxInvoiceService.insertTxTaxInvoice(sample());
		txTaxInvoiceProcService.requestAprv(NO, user("user01"), null);
		txTaxInvoiceProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		txTaxInvoiceService.insertTxTaxInvoice(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		txTaxInvoiceBatchJob.exportFile("20220708", out);
		assertEquals(0, txTaxInvoiceBatchJob.reconcileFile("20220708", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(txTaxInvoiceProcService.reconcile("20220708", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		TxTaxInvoiceHistVO vo = new TxTaxInvoiceHistVO();
		vo.setInvoiceNo("TTI00002024001");
		vo.setHistSeq("99");
		vo.setBuyerNm("매입자명 1");
		vo.setSupplyAmt("100000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("02");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240507102300");
		vo.setChgIp("10.20.3.140");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txTaxInvoiceHistService.insertTxTaxInvoiceHist(vo);
		vo.setBuyerNm("수정");
		txTaxInvoiceHistService.updateTxTaxInvoiceHist(vo);
		assertEquals("수정", txTaxInvoiceHistService.selectTxTaxInvoiceHist(vo).getBuyerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txTaxInvoiceHistService.selectTxTaxInvoiceHistListTotCnt(searchVO);
		assertFalse(txTaxInvoiceHistService.selectTxTaxInvoiceHistList(searchVO).isEmpty());
		txTaxInvoiceHistService.deleteTxTaxInvoiceHist(vo);
		assertEquals(before - 1, txTaxInvoiceHistService.selectTxTaxInvoiceHistListTotCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		TxTaxInvoiceErrVO vo = new TxTaxInvoiceErrVO();
		vo.setInvoiceNo("TTI00002024001");
		vo.setErrSeq("99");
		vo.setBuyerNm("매입자명 1");
		vo.setSupplyAmt("2500000");
		vo.setErrCd("ER00006620");
		vo.setErrStepCd("02");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230215131100");
		vo.setRetryCnt("128");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230202");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txTaxInvoiceErrService.insertTxTaxInvoiceErr(vo);
		vo.setBuyerNm("수정");
		txTaxInvoiceErrService.updateTxTaxInvoiceErr(vo);
		assertEquals("수정", txTaxInvoiceErrService.selectTxTaxInvoiceErr(vo).getBuyerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txTaxInvoiceErrService.selectTxTaxInvoiceErrListTotCnt(searchVO);
		assertFalse(txTaxInvoiceErrService.selectTxTaxInvoiceErrList(searchVO).isEmpty());
		txTaxInvoiceErrService.deleteTxTaxInvoiceErr(vo);
		assertEquals(before - 1, txTaxInvoiceErrService.selectTxTaxInvoiceErrListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		TxTaxInvoiceReconVO vo = new TxTaxInvoiceReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR6386");
		vo.setSrcCnt("242");
		vo.setSrcAmt("2500000");
		vo.setTgtCnt("80");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("291");
		vo.setDiffAmt("500000");
		vo.setReconStatCd("02");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txTaxInvoiceReconService.insertTxTaxInvoiceRecon(vo);
		vo.setDiffReasonCn("수정");
		txTaxInvoiceReconService.updateTxTaxInvoiceRecon(vo);
		assertEquals("수정", txTaxInvoiceReconService.selectTxTaxInvoiceRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txTaxInvoiceReconService.selectTxTaxInvoiceReconListTotCnt(searchVO);
		assertFalse(txTaxInvoiceReconService.selectTxTaxInvoiceReconList(searchVO).isEmpty());
		txTaxInvoiceReconService.deleteTxTaxInvoiceRecon(vo);
		assertEquals(before - 1, txTaxInvoiceReconService.selectTxTaxInvoiceReconListTotCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		TxTaxInvoiceNotiVO vo = new TxTaxInvoiceNotiVO();
		vo.setInvoiceNo("TTI00002024001");
		vo.setNotiSeq("99");
		vo.setBuyerNm("매입자명 1");
		vo.setSupplyAmt("1000000");
		vo.setNotiChannelCd("01");
		vo.setNotiTypeCd("01");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20231121173500");
		vo.setReadYn("Y");
		vo.setSendResultCd("05");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txTaxInvoiceNotiService.insertTxTaxInvoiceNoti(vo);
		vo.setBuyerNm("수정");
		txTaxInvoiceNotiService.updateTxTaxInvoiceNoti(vo);
		assertEquals("수정", txTaxInvoiceNotiService.selectTxTaxInvoiceNoti(vo).getBuyerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txTaxInvoiceNotiService.selectTxTaxInvoiceNotiListTotCnt(searchVO);
		assertFalse(txTaxInvoiceNotiService.selectTxTaxInvoiceNotiList(searchVO).isEmpty());
		txTaxInvoiceNotiService.deleteTxTaxInvoiceNoti(vo);
		assertEquals(before - 1, txTaxInvoiceNotiService.selectTxTaxInvoiceNotiListTotCnt(searchVO));
	}
}
