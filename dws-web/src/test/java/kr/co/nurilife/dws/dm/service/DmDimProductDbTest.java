package kr.co.nurilife.dws.dm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.batch.DmDimProductBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 상품차원 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class DmDimProductDbTest extends DbTestBase {

	@Resource(name = "dmDimProductService")
	private DmDimProductService dmDimProductService;

	@Resource(name = "dmDimProductProcService")
	private DmDimProductProcService dmDimProductProcService;

	@Resource(name = "dmDimProductBatchJob")
	private DmDimProductBatchJob dmDimProductBatchJob;

	@Resource(name = "dmDimProductHistService")
	private DmDimProductHistService dmDimProductHistService;

	@Resource(name = "dmDimProductCrctService")
	private DmDimProductCrctService dmDimProductCrctService;

	@Resource(name = "dmDimProductReconService")
	private DmDimProductReconService dmDimProductReconService;

	@Resource(name = "dmDimProductDaySumService")
	private DmDimProductDaySumService dmDimProductDaySumService;

	private static final String NO = "TDDP0000202400";

	private DmDimProductVO sample() {
		DmDimProductVO vo = new DmDimProductVO();
		vo.setProdCd("PR540");
		vo.setProdNm("상품명 1");
		vo.setProdCatCd("05");
		vo.setCoverTypeCd("03");
		vo.setSaleStartDt("20230301");
		vo.setSaleEndDt("20230316");
		vo.setBasePremAmt("2500000");
		vo.setVersionNo("15");
		vo.setSaleYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setProdKey(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		dmDimProductService.registDmDimProduct(sample());
		dmDimProductProcService.extract(NO, user("user01"), "정상 처리");
		dmDimProductProcService.cleanse(NO, user("user01"), "정상 처리");
		dmDimProductProcService.load(NO, user("user01"), "정상 처리");
		dmDimProductProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", dmDimProductService.retrieveDmDimProduct(sample()).getStatCd());
		assertEquals(4, dmDimProductProcService.retrieveHistory(NO).size());
		try {
			dmDimProductProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		DmDimProductVO vo = sample();
		vo.setStatCd("05");
		dmDimProductService.registDmDimProduct(vo);
		assertEquals("01", dmDimProductService.retrieveDmDimProduct(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		dmDimProductService.registDmDimProduct(sample());
		dmDimProductService.modifyDmDimProduct(sample());
		dmDimProductProcService.extract(NO, user("user01"), "정상 처리");
		try {
			dmDimProductService.modifyDmDimProduct(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			dmDimProductService.removeDmDimProduct(sample());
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
		assertEquals(10, dmDimProductService.retrieveDmDimProductList(searchVO).size());
		assertTrue(dmDimProductService.retrieveDmDimProductListCnt(searchVO) >= 15);
		assertFalse(dmDimProductProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(dmDimProductProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		dmDimProductService.registDmDimProduct(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = dmDimProductBatchJob.exportFile("20230301", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = dmDimProductBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		dmDimProductService.registDmDimProduct(sample());
		int first = dmDimProductProcService.summarizeDaily("20230301", "T1");
		assertTrue(first >= 1);
		assertEquals(first, dmDimProductProcService.summarizeDaily("20230301", "T2"));
		assertTrue(dmDimProductBatchJob.summarize("20230301").getSuccessCnt() >= first);
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		dmDimProductService.registDmDimProduct(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		dmDimProductBatchJob.exportFile("20230301", out);
		assertEquals(0, dmDimProductBatchJob.reconcileFile("20230301", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(dmDimProductProcService.reconcile("20230301", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		dmDimProductService.registDmDimProduct(sample());
		dmDimProductProcService.correct(NO, "2500000", "오기 정정", user("user01"));
		try {
			dmDimProductProcService.correct(NO, "2500000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		DmDimProductHistVO vo = new DmDimProductHistVO();
		vo.setProdKey("DDP00002024001");
		vo.setHistSeq("99");
		vo.setProdNm("상품명 1");
		vo.setBasePremAmt("2500000");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("04");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230109133700");
		vo.setChgIp("10.20.20.211");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimProductHistService.registDmDimProductHist(vo);
		vo.setProdNm("수정");
		dmDimProductHistService.modifyDmDimProductHist(vo);
		assertEquals("수정", dmDimProductHistService.retrieveDmDimProductHist(vo).getProdNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimProductHistService.retrieveDmDimProductHistListCnt(searchVO);
		assertFalse(dmDimProductHistService.retrieveDmDimProductHistList(searchVO).isEmpty());
		dmDimProductHistService.removeDmDimProductHist(vo);
		assertEquals(before - 1, dmDimProductHistService.retrieveDmDimProductHistListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		DmDimProductCrctVO vo = new DmDimProductCrctVO();
		vo.setProdKey("DDP00002024001");
		vo.setCrctSeq("99");
		vo.setProdNm("상품명 1");
		vo.setBasePremAmt("3000000");
		vo.setCrctTypeCd("02");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("3000000");
		vo.setAftCrctAmt("100000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220527");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimProductCrctService.registDmDimProductCrct(vo);
		vo.setProdNm("수정");
		dmDimProductCrctService.modifyDmDimProductCrct(vo);
		assertEquals("수정", dmDimProductCrctService.retrieveDmDimProductCrct(vo).getProdNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimProductCrctService.retrieveDmDimProductCrctListCnt(searchVO);
		assertFalse(dmDimProductCrctService.retrieveDmDimProductCrctList(searchVO).isEmpty());
		dmDimProductCrctService.removeDmDimProductCrct(vo);
		assertEquals(before - 1, dmDimProductCrctService.retrieveDmDimProductCrctListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		DmDimProductReconVO vo = new DmDimProductReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR0391");
		vo.setSrcCnt("47");
		vo.setSrcAmt("1000000");
		vo.setTgtCnt("11");
		vo.setTgtAmt("100000");
		vo.setDiffCnt("417");
		vo.setDiffAmt("2500000");
		vo.setReconStatCd("03");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimProductReconService.registDmDimProductRecon(vo);
		vo.setDiffReasonCn("수정");
		dmDimProductReconService.modifyDmDimProductRecon(vo);
		assertEquals("수정", dmDimProductReconService.retrieveDmDimProductRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimProductReconService.retrieveDmDimProductReconListCnt(searchVO);
		assertFalse(dmDimProductReconService.retrieveDmDimProductReconList(searchVO).isEmpty());
		dmDimProductReconService.removeDmDimProductRecon(vo);
		assertEquals(before - 1, dmDimProductReconService.retrieveDmDimProductReconListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		DmDimProductDaySumVO vo = new DmDimProductDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00004404");
		vo.setProdCatCd("01");
		vo.setNewCnt("215");
		vo.setDoneCnt("499");
		vo.setCancelCnt("246");
		vo.setSumCnt("57");
		vo.setSumAmt("100000");
		vo.setBefDayCnt("483");
		vo.setBefDayAmt("3000000");
		vo.setMonAccumCnt("9");
		vo.setMonAccumAmt("1000000");
		vo.setJobRunNo("JO00005437");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimProductDaySumService.registDmDimProductDaySum(vo);
		vo.setJobRunNo("수정");
		dmDimProductDaySumService.modifyDmDimProductDaySum(vo);
		assertEquals("수정", dmDimProductDaySumService.retrieveDmDimProductDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimProductDaySumService.retrieveDmDimProductDaySumListCnt(searchVO);
		assertFalse(dmDimProductDaySumService.retrieveDmDimProductDaySumList(searchVO).isEmpty());
		dmDimProductDaySumService.removeDmDimProductDaySum(vo);
		assertEquals(before - 1, dmDimProductDaySumService.retrieveDmDimProductDaySumListCnt(searchVO));
	}
}
