package kr.co.nurilife.sfa.cm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.batch.CmCampaignBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 캠페인 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CmCampaignDbTest extends DbTestBase {

	@Resource(name = "cmCampaignService")
	private CmCampaignService cmCampaignService;

	@Resource(name = "cmCampaignProcService")
	private CmCampaignProcService cmCampaignProcService;

	@Resource(name = "cmCampaignBatchJob")
	private CmCampaignBatchJob cmCampaignBatchJob;

	@Resource(name = "cmCampaignHistService")
	private CmCampaignHistService cmCampaignHistService;

	@Resource(name = "cmCampaignAprvService")
	private CmCampaignAprvService cmCampaignAprvService;

	@Resource(name = "cmCampaignTrgtService")
	private CmCampaignTrgtService cmCampaignTrgtService;

	@Resource(name = "cmCampaignDaySumService")
	private CmCampaignDaySumService cmCampaignDaySumService;

	private static final String NO = "TCC00000202400";

	private CmCampaignVO sample() {
		CmCampaignVO vo = new CmCampaignVO();
		vo.setCampNm("캠페인명 1");
		vo.setCampTypeCd("05");
		vo.setStartDt("20230324");
		vo.setEndDt("20230324");
		vo.setTargetCnt("320");
		vo.setBudgetAmt("500000");
		vo.setUsedAmt("100000");
		vo.setGoalRate("7.7");
		vo.setOwnerDeptCd("OW00000491");
		vo.setContactLimitCnt("121");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setCampNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		cmCampaignService.registCmCampaign(sample());
		cmCampaignProcService.assign(NO, user("user01"), "정상 처리");
		cmCampaignProcService.start(NO, user("user01"), "정상 처리");
		cmCampaignProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", cmCampaignService.retrieveCmCampaign(sample()).getStatCd());
		assertEquals(3, cmCampaignProcService.retrieveHistory(NO).size());
		try {
			cmCampaignProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CmCampaignVO vo = sample();
		vo.setStatCd("04");
		cmCampaignService.registCmCampaign(vo);
		assertEquals("01", cmCampaignService.retrieveCmCampaign(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		cmCampaignService.registCmCampaign(sample());
		cmCampaignService.modifyCmCampaign(sample());
		cmCampaignProcService.assign(NO, user("user01"), "정상 처리");
		try {
			cmCampaignService.modifyCmCampaign(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			cmCampaignService.removeCmCampaign(sample());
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
		assertEquals(10, cmCampaignService.retrieveCmCampaignList(searchVO).size());
		assertTrue(cmCampaignService.retrieveCmCampaignListCnt(searchVO) >= 15);
		assertFalse(cmCampaignProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(cmCampaignProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		cmCampaignService.registCmCampaign(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = cmCampaignBatchJob.exportFile("20230324", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = cmCampaignBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		cmCampaignService.registCmCampaign(sample());
		int first = cmCampaignProcService.summarizeDaily("20230324", "T1");
		assertTrue(first >= 1);
		assertEquals(first, cmCampaignProcService.summarizeDaily("20230324", "T2"));
		assertTrue(cmCampaignBatchJob.summarize("20230324").getSuccessCnt() >= first);
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		cmCampaignService.registCmCampaign(sample());
		BatchResult result = cmCampaignBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", cmCampaignService.retrieveCmCampaign(sample()).getStatCd());
		assertEquals(result.getFailCnt(), cmCampaignProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		cmCampaignService.registCmCampaign(sample());
		cmCampaignProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			cmCampaignProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		cmCampaignProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CmCampaignHistVO vo = new CmCampaignHistVO();
		vo.setCampNo("CC000002024001");
		vo.setHistSeq("99");
		vo.setCampNm("캠페인명 1");
		vo.setBudgetAmt("3000000");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("05");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20221205115500");
		vo.setChgIp("10.20.20.136");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmCampaignHistService.registCmCampaignHist(vo);
		vo.setCampNm("수정");
		cmCampaignHistService.modifyCmCampaignHist(vo);
		assertEquals("수정", cmCampaignHistService.retrieveCmCampaignHist(vo).getCampNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmCampaignHistService.retrieveCmCampaignHistListCnt(searchVO);
		assertFalse(cmCampaignHistService.retrieveCmCampaignHistList(searchVO).isEmpty());
		cmCampaignHistService.removeCmCampaignHist(vo);
		assertEquals(before - 1, cmCampaignHistService.retrieveCmCampaignHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		CmCampaignAprvVO vo = new CmCampaignAprvVO();
		vo.setCampNo("CC000002024001");
		vo.setAprvSeq("99");
		vo.setCampNm("캠페인명 1");
		vo.setBudgetAmt("100000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20220501");
		vo.setAprvDt("20220503122400");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmCampaignAprvService.registCmCampaignAprv(vo);
		vo.setCampNm("수정");
		cmCampaignAprvService.modifyCmCampaignAprv(vo);
		assertEquals("수정", cmCampaignAprvService.retrieveCmCampaignAprv(vo).getCampNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmCampaignAprvService.retrieveCmCampaignAprvListCnt(searchVO);
		assertFalse(cmCampaignAprvService.retrieveCmCampaignAprvList(searchVO).isEmpty());
		cmCampaignAprvService.removeCmCampaignAprv(vo);
		assertEquals(before - 1, cmCampaignAprvService.retrieveCmCampaignAprvListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		CmCampaignTrgtVO vo = new CmCampaignTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("01");
		vo.setTrgtNo("TR00006730");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("300000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20220723");
		vo.setProcResultCd("05");
		vo.setRetryCnt("385");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmCampaignTrgtService.registCmCampaignTrgt(vo);
		vo.setTrgtNo("수정");
		cmCampaignTrgtService.modifyCmCampaignTrgt(vo);
		assertEquals("수정", cmCampaignTrgtService.retrieveCmCampaignTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmCampaignTrgtService.retrieveCmCampaignTrgtListCnt(searchVO);
		assertFalse(cmCampaignTrgtService.retrieveCmCampaignTrgtList(searchVO).isEmpty());
		cmCampaignTrgtService.removeCmCampaignTrgt(vo);
		assertEquals(before - 1, cmCampaignTrgtService.retrieveCmCampaignTrgtListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		CmCampaignDaySumVO vo = new CmCampaignDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00003655");
		vo.setCampTypeCd("01");
		vo.setNewCnt("259");
		vo.setDoneCnt("476");
		vo.setCancelCnt("456");
		vo.setSumCnt("180");
		vo.setSumAmt("500000");
		vo.setBefDayCnt("287");
		vo.setBefDayAmt("100000");
		vo.setMonAccumCnt("362");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00006281");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmCampaignDaySumService.registCmCampaignDaySum(vo);
		vo.setJobRunNo("수정");
		cmCampaignDaySumService.modifyCmCampaignDaySum(vo);
		assertEquals("수정", cmCampaignDaySumService.retrieveCmCampaignDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmCampaignDaySumService.retrieveCmCampaignDaySumListCnt(searchVO);
		assertFalse(cmCampaignDaySumService.retrieveCmCampaignDaySumList(searchVO).isEmpty());
		cmCampaignDaySumService.removeCmCampaignDaySum(vo);
		assertEquals(before - 1, cmCampaignDaySumService.retrieveCmCampaignDaySumListCnt(searchVO));
	}
}
