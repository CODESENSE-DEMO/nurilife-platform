package kr.co.nurilife.fis.iv.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.batch.IvFundBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 수익증권 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class IvFundDbTest extends DbTestBase {

	@Resource(name = "ivFundService")
	private IvFundService ivFundService;

	@Resource(name = "ivFundProcService")
	private IvFundProcService ivFundProcService;

	@Resource(name = "ivFundBatchJob")
	private IvFundBatchJob ivFundBatchJob;

	@Resource(name = "ivFundHistService")
	private IvFundHistService ivFundHistService;

	@Resource(name = "ivFundReconService")
	private IvFundReconService ivFundReconService;

	@Resource(name = "ivFundMonClsService")
	private IvFundMonClsService ivFundMonClsService;

	@Resource(name = "ivFundDaySumService")
	private IvFundDaySumService ivFundDaySumService;

	private static final String NO = "TIF00000202400";

	private IvFundVO sample() {
		IvFundVO vo = new IvFundVO();
		vo.setFundNm("펀드명 1");
		vo.setMgmtCompNm("운용사명 1");
		vo.setBuyDt("20220108");
		vo.setBuyQty("46");
		vo.setBuyAmt("3000000");
		vo.setBasePrice("913");
		vo.setEvalAmt("41");
		vo.setFundTypeCd("03");
		vo.setHedgeYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setFundNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ivFundService.insertIvFund(sample());
		ivFundProcService.requestAprv(NO, user("user01"), "정상 처리");
		ivFundProcService.approve(NO, user("user02"), "정상 처리");
		ivFundProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", ivFundService.selectIvFund(sample()).getStatCd());
		assertEquals(3, ivFundProcService.retrieveHistory(NO).size());
		try {
			ivFundProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		IvFundVO vo = sample();
		vo.setStatCd("04");
		ivFundService.insertIvFund(vo);
		assertEquals("01", ivFundService.selectIvFund(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ivFundService.insertIvFund(sample());
		ivFundService.updateIvFund(sample());
		ivFundProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			ivFundService.updateIvFund(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ivFundService.deleteIvFund(sample());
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
		assertEquals(10, ivFundService.selectIvFundList(searchVO).size());
		assertTrue(ivFundService.selectIvFundListTotCnt(searchVO) >= 15);
		assertFalse(ivFundProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ivFundProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ivFundService.insertIvFund(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ivFundBatchJob.exportFile("20220108", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ivFundBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		ivFundService.insertIvFund(sample());
		ivFundProcService.requestAprv(NO, user("user01"), null);
		ivFundProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		ivFundService.insertIvFund(sample());
		int first = ivFundProcService.summarizeDaily("20220108", "T1");
		assertTrue(first >= 1);
		assertEquals(first, ivFundProcService.summarizeDaily("20220108", "T2"));
		assertTrue(ivFundBatchJob.summarize("20220108").getSuccessCnt() >= first);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		ivFundService.insertIvFund(sample());
		int rows = ivFundProcService.closeMonth("202201", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(ivFundProcService.closeMonth(DtUtil.addYm("202201", 1), user("user01")) >= rows);
		try {
			ivFundProcService.reopenMonth("202201", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		ivFundProcService.reopenMonth(DtUtil.addYm("202201", 1), user("user01"));
		ivFundProcService.reopenMonth("202201", user("user01"));
		assertEquals(rows, ivFundProcService.closeMonth("202201", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		ivFundService.insertIvFund(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		ivFundBatchJob.exportFile("20220108", out);
		assertEquals(0, ivFundBatchJob.reconcileFile("20220108", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(ivFundProcService.reconcile("20220108", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		IvFundHistVO vo = new IvFundHistVO();
		vo.setFundNo("IF000002024001");
		vo.setHistSeq("99");
		vo.setFundNm("펀드명 1");
		vo.setBuyAmt("300000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("04");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230203120400");
		vo.setChgIp("10.20.21.220");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivFundHistService.insertIvFundHist(vo);
		vo.setFundNm("수정");
		ivFundHistService.updateIvFundHist(vo);
		assertEquals("수정", ivFundHistService.selectIvFundHist(vo).getFundNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivFundHistService.selectIvFundHistListTotCnt(searchVO);
		assertFalse(ivFundHistService.selectIvFundHistList(searchVO).isEmpty());
		ivFundHistService.deleteIvFundHist(vo);
		assertEquals(before - 1, ivFundHistService.selectIvFundHistListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		IvFundReconVO vo = new IvFundReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR3269");
		vo.setSrcCnt("14");
		vo.setSrcAmt("300000");
		vo.setTgtCnt("438");
		vo.setTgtAmt("1000000");
		vo.setDiffCnt("13");
		vo.setDiffAmt("500000");
		vo.setReconStatCd("02");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivFundReconService.insertIvFundRecon(vo);
		vo.setDiffReasonCn("수정");
		ivFundReconService.updateIvFundRecon(vo);
		assertEquals("수정", ivFundReconService.selectIvFundRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivFundReconService.selectIvFundReconListTotCnt(searchVO);
		assertFalse(ivFundReconService.selectIvFundReconList(searchVO).isEmpty());
		ivFundReconService.deleteIvFundRecon(vo);
		assertEquals(before - 1, ivFundReconService.selectIvFundReconListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		IvFundMonClsVO vo = new IvFundMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00007377");
		vo.setFundTypeCd("05");
		vo.setOpenCnt("376");
		vo.setOpenAmt("100000");
		vo.setIncAmt("3000000");
		vo.setDecAmt("1000000");
		vo.setCloseCnt("238");
		vo.setCloseAmt("3000000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20230711");
		vo.setCloseYn("N");
		vo.setReopenCnt("169");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivFundMonClsService.insertIvFundMonCls(vo);
		vo.setCloseUserId("수정");
		ivFundMonClsService.updateIvFundMonCls(vo);
		assertEquals("수정", ivFundMonClsService.selectIvFundMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivFundMonClsService.selectIvFundMonClsListTotCnt(searchVO);
		assertFalse(ivFundMonClsService.selectIvFundMonClsList(searchVO).isEmpty());
		ivFundMonClsService.deleteIvFundMonCls(vo);
		assertEquals(before - 1, ivFundMonClsService.selectIvFundMonClsListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		IvFundDaySumVO vo = new IvFundDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00009389");
		vo.setFundTypeCd("01");
		vo.setNewCnt("68");
		vo.setDoneCnt("112");
		vo.setCancelCnt("53");
		vo.setSumCnt("415");
		vo.setSumAmt("500000");
		vo.setBefDayCnt("33");
		vo.setBefDayAmt("300000");
		vo.setMonAccumCnt("374");
		vo.setMonAccumAmt("1000000");
		vo.setJobRunNo("JO00003163");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivFundDaySumService.insertIvFundDaySum(vo);
		vo.setJobRunNo("수정");
		ivFundDaySumService.updateIvFundDaySum(vo);
		assertEquals("수정", ivFundDaySumService.selectIvFundDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivFundDaySumService.selectIvFundDaySumListTotCnt(searchVO);
		assertFalse(ivFundDaySumService.selectIvFundDaySumList(searchVO).isEmpty());
		ivFundDaySumService.deleteIvFundDaySum(vo);
		assertEquals(before - 1, ivFundDaySumService.selectIvFundDaySumListTotCnt(searchVO));
	}
}
