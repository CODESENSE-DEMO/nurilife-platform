package kr.co.nurilife.dws.dm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.batch.DmDimCustomerBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 고객차원 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class DmDimCustomerDbTest extends DbTestBase {

	@Resource(name = "dmDimCustomerService")
	private DmDimCustomerService dmDimCustomerService;

	@Resource(name = "dmDimCustomerProcService")
	private DmDimCustomerProcService dmDimCustomerProcService;

	@Resource(name = "dmDimCustomerBatchJob")
	private DmDimCustomerBatchJob dmDimCustomerBatchJob;

	@Resource(name = "dmDimCustomerHistService")
	private DmDimCustomerHistService dmDimCustomerHistService;

	@Resource(name = "dmDimCustomerCrctService")
	private DmDimCustomerCrctService dmDimCustomerCrctService;

	@Resource(name = "dmDimCustomerReconService")
	private DmDimCustomerReconService dmDimCustomerReconService;

	@Resource(name = "dmDimCustomerDaySumService")
	private DmDimCustomerDaySumService dmDimCustomerDaySumService;

	private static final String NO = "TDDC0000202400";

	private DmDimCustomerVO sample() {
		DmDimCustomerVO vo = new DmDimCustomerVO();
		vo.setCustNo("CU00000275");
		vo.setCustNm("최지우");
		vo.setAgeGrpCd("02");
		vo.setSexCd("1");
		vo.setRegionCd("05");
		vo.setCustGradeCd("05");
		vo.setIncomeAmt("500000");
		vo.setValidStartDt("20220708");
		vo.setValidEndDt("20220716");
		vo.setCurrentYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setCustKey(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		dmDimCustomerService.registDmDimCustomer(sample());
		dmDimCustomerProcService.extract(NO, user("user01"), "정상 처리");
		dmDimCustomerProcService.cleanse(NO, user("user01"), "정상 처리");
		dmDimCustomerProcService.load(NO, user("user01"), "정상 처리");
		dmDimCustomerProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", dmDimCustomerService.retrieveDmDimCustomer(sample()).getStatCd());
		assertEquals(4, dmDimCustomerProcService.retrieveHistory(NO).size());
		try {
			dmDimCustomerProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		DmDimCustomerVO vo = sample();
		vo.setStatCd("05");
		dmDimCustomerService.registDmDimCustomer(vo);
		assertEquals("01", dmDimCustomerService.retrieveDmDimCustomer(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		dmDimCustomerService.registDmDimCustomer(sample());
		dmDimCustomerService.modifyDmDimCustomer(sample());
		dmDimCustomerProcService.extract(NO, user("user01"), "정상 처리");
		try {
			dmDimCustomerService.modifyDmDimCustomer(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			dmDimCustomerService.removeDmDimCustomer(sample());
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
		assertEquals(10, dmDimCustomerService.retrieveDmDimCustomerList(searchVO).size());
		assertTrue(dmDimCustomerService.retrieveDmDimCustomerListCnt(searchVO) >= 15);
		assertFalse(dmDimCustomerProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(dmDimCustomerProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		dmDimCustomerService.registDmDimCustomer(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = dmDimCustomerBatchJob.exportFile("20220708", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = dmDimCustomerBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		dmDimCustomerService.registDmDimCustomer(sample());
		int first = dmDimCustomerProcService.summarizeDaily("20220708", "T1");
		assertTrue(first >= 1);
		assertEquals(first, dmDimCustomerProcService.summarizeDaily("20220708", "T2"));
		assertTrue(dmDimCustomerBatchJob.summarize("20220708").getSuccessCnt() >= first);
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		dmDimCustomerService.registDmDimCustomer(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		dmDimCustomerBatchJob.exportFile("20220708", out);
		assertEquals(0, dmDimCustomerBatchJob.reconcileFile("20220708", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(dmDimCustomerProcService.reconcile("20220708", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		dmDimCustomerService.registDmDimCustomer(sample());
		dmDimCustomerProcService.correct(NO, "500000", "오기 정정", user("user01"));
		try {
			dmDimCustomerProcService.correct(NO, "500000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		DmDimCustomerHistVO vo = new DmDimCustomerHistVO();
		vo.setCustKey("DDC00002024001");
		vo.setHistSeq("99");
		vo.setCustNm("박도윤");
		vo.setIncomeAmt("500000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("03");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230925182500");
		vo.setChgIp("10.20.10.30");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimCustomerHistService.registDmDimCustomerHist(vo);
		vo.setCustNm("수정");
		dmDimCustomerHistService.modifyDmDimCustomerHist(vo);
		assertEquals("수정", dmDimCustomerHistService.retrieveDmDimCustomerHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimCustomerHistService.retrieveDmDimCustomerHistListCnt(searchVO);
		assertFalse(dmDimCustomerHistService.retrieveDmDimCustomerHistList(searchVO).isEmpty());
		dmDimCustomerHistService.removeDmDimCustomerHist(vo);
		assertEquals(before - 1, dmDimCustomerHistService.retrieveDmDimCustomerHistListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		DmDimCustomerCrctVO vo = new DmDimCustomerCrctVO();
		vo.setCustKey("DDC00002024001");
		vo.setCrctSeq("99");
		vo.setCustNm("박도윤");
		vo.setIncomeAmt("3000000");
		vo.setCrctTypeCd("01");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("2500000");
		vo.setAftCrctAmt("500000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20240628");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimCustomerCrctService.registDmDimCustomerCrct(vo);
		vo.setCustNm("수정");
		dmDimCustomerCrctService.modifyDmDimCustomerCrct(vo);
		assertEquals("수정", dmDimCustomerCrctService.retrieveDmDimCustomerCrct(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimCustomerCrctService.retrieveDmDimCustomerCrctListCnt(searchVO);
		assertFalse(dmDimCustomerCrctService.retrieveDmDimCustomerCrctList(searchVO).isEmpty());
		dmDimCustomerCrctService.removeDmDimCustomerCrct(vo);
		assertEquals(before - 1, dmDimCustomerCrctService.retrieveDmDimCustomerCrctListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		DmDimCustomerReconVO vo = new DmDimCustomerReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR9119");
		vo.setSrcCnt("464");
		vo.setSrcAmt("2500000");
		vo.setTgtCnt("55");
		vo.setTgtAmt("1000000");
		vo.setDiffCnt("242");
		vo.setDiffAmt("500000");
		vo.setReconStatCd("02");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimCustomerReconService.registDmDimCustomerRecon(vo);
		vo.setDiffReasonCn("수정");
		dmDimCustomerReconService.modifyDmDimCustomerRecon(vo);
		assertEquals("수정", dmDimCustomerReconService.retrieveDmDimCustomerRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimCustomerReconService.retrieveDmDimCustomerReconListCnt(searchVO);
		assertFalse(dmDimCustomerReconService.retrieveDmDimCustomerReconList(searchVO).isEmpty());
		dmDimCustomerReconService.removeDmDimCustomerRecon(vo);
		assertEquals(before - 1, dmDimCustomerReconService.retrieveDmDimCustomerReconListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		DmDimCustomerDaySumVO vo = new DmDimCustomerDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00004010");
		vo.setAgeGrpCd("01");
		vo.setNewCnt("104");
		vo.setDoneCnt("389");
		vo.setCancelCnt("431");
		vo.setSumCnt("362");
		vo.setSumAmt("500000");
		vo.setBefDayCnt("345");
		vo.setBefDayAmt("2500000");
		vo.setMonAccumCnt("207");
		vo.setMonAccumAmt("1000000");
		vo.setJobRunNo("JO00008500");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimCustomerDaySumService.registDmDimCustomerDaySum(vo);
		vo.setJobRunNo("수정");
		dmDimCustomerDaySumService.modifyDmDimCustomerDaySum(vo);
		assertEquals("수정", dmDimCustomerDaySumService.retrieveDmDimCustomerDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimCustomerDaySumService.retrieveDmDimCustomerDaySumListCnt(searchVO);
		assertFalse(dmDimCustomerDaySumService.retrieveDmDimCustomerDaySumList(searchVO).isEmpty());
		dmDimCustomerDaySumService.removeDmDimCustomerDaySum(vo);
		assertEquals(before - 1, dmDimCustomerDaySumService.retrieveDmDimCustomerDaySumListCnt(searchVO));
	}
}
