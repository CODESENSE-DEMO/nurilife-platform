package kr.co.nurilife.fis.tx.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.batch.TxVatReportBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 부가세신고 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class TxVatReportDbTest extends DbTestBase {

	@Resource(name = "txVatReportService")
	private TxVatReportService txVatReportService;

	@Resource(name = "txVatReportProcService")
	private TxVatReportProcService txVatReportProcService;

	@Resource(name = "txVatReportBatchJob")
	private TxVatReportBatchJob txVatReportBatchJob;

	@Resource(name = "txVatReportHistService")
	private TxVatReportHistService txVatReportHistService;

	@Resource(name = "txVatReportAprvService")
	private TxVatReportAprvService txVatReportAprvService;

	@Resource(name = "txVatReportDtlService")
	private TxVatReportDtlService txVatReportDtlService;

	@Resource(name = "txVatReportAtchService")
	private TxVatReportAtchService txVatReportAtchService;

	private static final String NO = "TTVR0000202400";

	private TxVatReportVO sample() {
		TxVatReportVO vo = new TxVatReportVO();
		vo.setVatYy("2022");
		vo.setVatTermCd("1");
		vo.setReportDt("20220610");
		vo.setSalesAmt("300000");
		vo.setPurchaseAmt("1000000");
		vo.setSalesTaxAmt("2500000");
		vo.setPurchaseTaxAmt("1000000");
		vo.setPayTaxAmt("1500000");
		vo.setTaxOfficeNm("관할세무서명 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setVatReportNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		txVatReportService.insertTxVatReport(sample());
		txVatReportProcService.requestAprv(NO, user("user01"), "정상 처리");
		txVatReportProcService.approve(NO, user("user02"), "정상 처리");
		txVatReportProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", txVatReportService.selectTxVatReport(sample()).getStatCd());
		assertEquals(3, txVatReportProcService.retrieveHistory(NO).size());
		try {
			txVatReportProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		TxVatReportVO vo = sample();
		vo.setStatCd("04");
		txVatReportService.insertTxVatReport(vo);
		assertEquals("01", txVatReportService.selectTxVatReport(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		txVatReportService.insertTxVatReport(sample());
		txVatReportService.updateTxVatReport(sample());
		txVatReportProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			txVatReportService.updateTxVatReport(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			txVatReportService.deleteTxVatReport(sample());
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
		assertEquals(10, txVatReportService.selectTxVatReportList(searchVO).size());
		assertTrue(txVatReportService.selectTxVatReportListTotCnt(searchVO) >= 15);
		assertFalse(txVatReportProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(txVatReportProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		txVatReportService.insertTxVatReport(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = txVatReportBatchJob.exportFile("20220610", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = txVatReportBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		txVatReportService.insertTxVatReport(sample());
		txVatReportProcService.requestAprv(NO, user("user01"), null);
		txVatReportProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		TxVatReportHistVO vo = new TxVatReportHistVO();
		vo.setVatReportNo("TVR00002024001");
		vo.setHistSeq("99");
		vo.setTaxOfficeNm("관할세무서명 1");
		vo.setSalesAmt("2500000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("05");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220604182600");
		vo.setChgIp("10.20.1.5");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txVatReportHistService.insertTxVatReportHist(vo);
		vo.setTaxOfficeNm("수정");
		txVatReportHistService.updateTxVatReportHist(vo);
		assertEquals("수정", txVatReportHistService.selectTxVatReportHist(vo).getTaxOfficeNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txVatReportHistService.selectTxVatReportHistListTotCnt(searchVO);
		assertFalse(txVatReportHistService.selectTxVatReportHistList(searchVO).isEmpty());
		txVatReportHistService.deleteTxVatReportHist(vo);
		assertEquals(before - 1, txVatReportHistService.selectTxVatReportHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		TxVatReportAprvVO vo = new TxVatReportAprvVO();
		vo.setVatReportNo("TVR00002024001");
		vo.setAprvSeq("99");
		vo.setTaxOfficeNm("관할세무서명 1");
		vo.setSalesAmt("2500000");
		vo.setAprvStepCd("03");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20220810");
		vo.setAprvDt("20220815140700");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txVatReportAprvService.insertTxVatReportAprv(vo);
		vo.setTaxOfficeNm("수정");
		txVatReportAprvService.updateTxVatReportAprv(vo);
		assertEquals("수정", txVatReportAprvService.selectTxVatReportAprv(vo).getTaxOfficeNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txVatReportAprvService.selectTxVatReportAprvListTotCnt(searchVO);
		assertFalse(txVatReportAprvService.selectTxVatReportAprvList(searchVO).isEmpty());
		txVatReportAprvService.deleteTxVatReportAprv(vo);
		assertEquals(before - 1, txVatReportAprvService.selectTxVatReportAprvListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		TxVatReportDtlVO vo = new TxVatReportDtlVO();
		vo.setVatReportNo("TVR00002024001");
		vo.setDtlSeq("99");
		vo.setTaxOfficeNm("관할세무서명 1");
		vo.setSalesAmt("1000000");
		vo.setItemCd("IT00002195");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("01");
		vo.setItemQty("16");
		vo.setUnitAmt("1000000");
		vo.setDtlAmt("2500000");
		vo.setMgmtNo("MG00000036");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txVatReportDtlService.insertTxVatReportDtl(vo);
		vo.setTaxOfficeNm("수정");
		txVatReportDtlService.updateTxVatReportDtl(vo);
		assertEquals("수정", txVatReportDtlService.selectTxVatReportDtl(vo).getTaxOfficeNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txVatReportDtlService.selectTxVatReportDtlListTotCnt(searchVO);
		assertFalse(txVatReportDtlService.selectTxVatReportDtlList(searchVO).isEmpty());
		txVatReportDtlService.deleteTxVatReportDtl(vo);
		assertEquals(before - 1, txVatReportDtlService.selectTxVatReportDtlListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		TxVatReportAtchVO vo = new TxVatReportAtchVO();
		vo.setVatReportNo("TVR00002024001");
		vo.setAtchSeq("99");
		vo.setTaxOfficeNm("관할세무서명 1");
		vo.setSalesAmt("500000");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00004058");
		vo.setFileSize("11");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230306");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txVatReportAtchService.insertTxVatReportAtch(vo);
		vo.setTaxOfficeNm("수정");
		txVatReportAtchService.updateTxVatReportAtch(vo);
		assertEquals("수정", txVatReportAtchService.selectTxVatReportAtch(vo).getTaxOfficeNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txVatReportAtchService.selectTxVatReportAtchListTotCnt(searchVO);
		assertFalse(txVatReportAtchService.selectTxVatReportAtchList(searchVO).isEmpty());
		txVatReportAtchService.deleteTxVatReportAtch(vo);
		assertEquals(before - 1, txVatReportAtchService.selectTxVatReportAtchListTotCnt(searchVO));
	}
}
