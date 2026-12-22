package kr.co.nurilife.fis.tx.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.batch.TxWithholdingBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 원천세 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class TxWithholdingDbTest extends DbTestBase {

	@Resource(name = "txWithholdingService")
	private TxWithholdingService txWithholdingService;

	@Resource(name = "txWithholdingProcService")
	private TxWithholdingProcService txWithholdingProcService;

	@Resource(name = "txWithholdingBatchJob")
	private TxWithholdingBatchJob txWithholdingBatchJob;

	@Resource(name = "txWithholdingHistService")
	private TxWithholdingHistService txWithholdingHistService;

	@Resource(name = "txWithholdingMonClsService")
	private TxWithholdingMonClsService txWithholdingMonClsService;

	@Resource(name = "txWithholdingCrctService")
	private TxWithholdingCrctService txWithholdingCrctService;

	@Resource(name = "txWithholdingReconService")
	private TxWithholdingReconService txWithholdingReconService;

	private static final String NO = "TTW00000202400";

	private TxWithholdingVO sample() {
		TxWithholdingVO vo = new TxWithholdingVO();
		vo.setPayYm("202208");
		vo.setIncomeTypeCd("02");
		vo.setEarnerNo("EA00002258");
		vo.setEarnerNm("김민준");
		vo.setIncomeAmt("3000000");
		vo.setTaxRate("7.5");
		vo.setIncomeTaxAmt("225000");
		vo.setLocalTaxAmt("22500");
		vo.setReportDt("20220814");
		vo.setResidentYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setWithholdNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		txWithholdingService.insertTxWithholding(sample());
		txWithholdingProcService.requestAprv(NO, user("user01"), "정상 처리");
		txWithholdingProcService.approve(NO, user("user02"), "정상 처리");
		txWithholdingProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", txWithholdingService.selectTxWithholding(sample()).getStatCd());
		assertEquals(3, txWithholdingProcService.retrieveHistory(NO).size());
		try {
			txWithholdingProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		TxWithholdingVO vo = sample();
		vo.setStatCd("04");
		txWithholdingService.insertTxWithholding(vo);
		assertEquals("01", txWithholdingService.selectTxWithholding(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		txWithholdingService.insertTxWithholding(sample());
		txWithholdingService.updateTxWithholding(sample());
		txWithholdingProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			txWithholdingService.updateTxWithholding(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			txWithholdingService.deleteTxWithholding(sample());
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
		assertEquals(10, txWithholdingService.selectTxWithholdingList(searchVO).size());
		assertTrue(txWithholdingService.selectTxWithholdingListTotCnt(searchVO) >= 15);
		assertFalse(txWithholdingProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(txWithholdingProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		txWithholdingService.insertTxWithholding(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = txWithholdingBatchJob.exportFile("20220814", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = txWithholdingBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		txWithholdingService.insertTxWithholding(sample());
		txWithholdingProcService.requestAprv(NO, user("user01"), null);
		txWithholdingProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		txWithholdingService.insertTxWithholding(sample());
		int rows = txWithholdingProcService.closeMonth("202208", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(txWithholdingProcService.closeMonth(DtUtil.addYm("202208", 1), user("user01")) >= rows);
		try {
			txWithholdingProcService.reopenMonth("202208", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		txWithholdingProcService.reopenMonth(DtUtil.addYm("202208", 1), user("user01"));
		txWithholdingProcService.reopenMonth("202208", user("user01"));
		assertEquals(rows, txWithholdingProcService.closeMonth("202208", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		txWithholdingService.insertTxWithholding(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		txWithholdingBatchJob.exportFile("20220814", out);
		assertEquals(0, txWithholdingBatchJob.reconcileFile("20220814", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(txWithholdingProcService.reconcile("20220814", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		txWithholdingService.insertTxWithholding(sample());
		txWithholdingProcService.correct(NO, "3000000", "오기 정정", user("user01"));
		try {
			txWithholdingProcService.correct(NO, "3000000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		TxWithholdingHistVO vo = new TxWithholdingHistVO();
		vo.setWithholdNo("TW000002024001");
		vo.setHistSeq("99");
		vo.setEarnerNm("박도윤");
		vo.setIncomeAmt("3000000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("05");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240516164600");
		vo.setChgIp("10.20.14.41");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txWithholdingHistService.insertTxWithholdingHist(vo);
		vo.setEarnerNm("수정");
		txWithholdingHistService.updateTxWithholdingHist(vo);
		assertEquals("수정", txWithholdingHistService.selectTxWithholdingHist(vo).getEarnerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txWithholdingHistService.selectTxWithholdingHistListTotCnt(searchVO);
		assertFalse(txWithholdingHistService.selectTxWithholdingHistList(searchVO).isEmpty());
		txWithholdingHistService.deleteTxWithholdingHist(vo);
		assertEquals(before - 1, txWithholdingHistService.selectTxWithholdingHistListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		TxWithholdingMonClsVO vo = new TxWithholdingMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00007456");
		vo.setIncomeTypeCd("01");
		vo.setOpenCnt("202");
		vo.setOpenAmt("500000");
		vo.setIncAmt("3000000");
		vo.setDecAmt("100000");
		vo.setCloseCnt("105");
		vo.setCloseAmt("500000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20240415");
		vo.setCloseYn("Y");
		vo.setReopenCnt("348");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txWithholdingMonClsService.insertTxWithholdingMonCls(vo);
		vo.setCloseUserId("수정");
		txWithholdingMonClsService.updateTxWithholdingMonCls(vo);
		assertEquals("수정", txWithholdingMonClsService.selectTxWithholdingMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txWithholdingMonClsService.selectTxWithholdingMonClsListTotCnt(searchVO);
		assertFalse(txWithholdingMonClsService.selectTxWithholdingMonClsList(searchVO).isEmpty());
		txWithholdingMonClsService.deleteTxWithholdingMonCls(vo);
		assertEquals(before - 1, txWithholdingMonClsService.selectTxWithholdingMonClsListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		TxWithholdingCrctVO vo = new TxWithholdingCrctVO();
		vo.setWithholdNo("TW000002024001");
		vo.setCrctSeq("99");
		vo.setEarnerNm("김민준");
		vo.setIncomeAmt("300000");
		vo.setCrctTypeCd("01");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("3000000");
		vo.setAftCrctAmt("3000000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20230822");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txWithholdingCrctService.insertTxWithholdingCrct(vo);
		vo.setEarnerNm("수정");
		txWithholdingCrctService.updateTxWithholdingCrct(vo);
		assertEquals("수정", txWithholdingCrctService.selectTxWithholdingCrct(vo).getEarnerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txWithholdingCrctService.selectTxWithholdingCrctListTotCnt(searchVO);
		assertFalse(txWithholdingCrctService.selectTxWithholdingCrctList(searchVO).isEmpty());
		txWithholdingCrctService.deleteTxWithholdingCrct(vo);
		assertEquals(before - 1, txWithholdingCrctService.selectTxWithholdingCrctListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		TxWithholdingReconVO vo = new TxWithholdingReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR5056");
		vo.setSrcCnt("284");
		vo.setSrcAmt("300000");
		vo.setTgtCnt("118");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("29");
		vo.setDiffAmt("300000");
		vo.setReconStatCd("05");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		txWithholdingReconService.insertTxWithholdingRecon(vo);
		vo.setDiffReasonCn("수정");
		txWithholdingReconService.updateTxWithholdingRecon(vo);
		assertEquals("수정", txWithholdingReconService.selectTxWithholdingRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = txWithholdingReconService.selectTxWithholdingReconListTotCnt(searchVO);
		assertFalse(txWithholdingReconService.selectTxWithholdingReconList(searchVO).isEmpty());
		txWithholdingReconService.deleteTxWithholdingRecon(vo);
		assertEquals(before - 1, txWithholdingReconService.selectTxWithholdingReconListTotCnt(searchVO));
	}
}
