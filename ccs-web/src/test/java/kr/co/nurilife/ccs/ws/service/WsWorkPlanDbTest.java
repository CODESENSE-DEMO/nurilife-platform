package kr.co.nurilife.ccs.ws.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.batch.WsWorkPlanBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 근무계획 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class WsWorkPlanDbTest extends DbTestBase {

	@Resource(name = "wsWorkPlanService")
	private WsWorkPlanService wsWorkPlanService;

	@Resource(name = "wsWorkPlanProcService")
	private WsWorkPlanProcService wsWorkPlanProcService;

	@Resource(name = "wsWorkPlanBatchJob")
	private WsWorkPlanBatchJob wsWorkPlanBatchJob;

	@Resource(name = "wsWorkPlanHistService")
	private WsWorkPlanHistService wsWorkPlanHistService;

	@Resource(name = "wsWorkPlanAprvService")
	private WsWorkPlanAprvService wsWorkPlanAprvService;

	@Resource(name = "wsWorkPlanDtlService")
	private WsWorkPlanDtlService wsWorkPlanDtlService;

	@Resource(name = "wsWorkPlanDaySumService")
	private WsWorkPlanDaySumService wsWorkPlanDaySumService;

	private static final String NO = "TWWP0000202400";

	private WsWorkPlanVO sample() {
		WsWorkPlanVO vo = new WsWorkPlanVO();
		vo.setWorkDt("20230426");
		vo.setAgentId("user01");
		vo.setAgentNm("최지우");
		vo.setTeamCd("TE5769");
		vo.setShiftCd("05");
		vo.setStartTm("1017");
		vo.setEndTm("0931");
		vo.setBreakMi("24");
		vo.setOvertimeYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setWorkPlanNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		wsWorkPlanService.insertWsWorkPlan(sample());
		wsWorkPlanProcService.allocate(NO, user("user01"), "정상 처리");
		wsWorkPlanProcService.begin(NO, user("user01"), "정상 처리");
		wsWorkPlanProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", wsWorkPlanService.selectWsWorkPlan(sample()).getStatCd());
		assertEquals(3, wsWorkPlanProcService.retrieveHistory(NO).size());
		try {
			wsWorkPlanProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		WsWorkPlanVO vo = sample();
		vo.setStatCd("04");
		wsWorkPlanService.insertWsWorkPlan(vo);
		assertEquals("01", wsWorkPlanService.selectWsWorkPlan(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		wsWorkPlanService.insertWsWorkPlan(sample());
		wsWorkPlanService.updateWsWorkPlan(sample());
		wsWorkPlanProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			wsWorkPlanService.updateWsWorkPlan(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			wsWorkPlanService.deleteWsWorkPlan(sample());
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
		assertEquals(10, wsWorkPlanService.selectWsWorkPlanList(searchVO).size());
		assertTrue(wsWorkPlanService.selectWsWorkPlanListTotCnt(searchVO) >= 15);
		assertFalse(wsWorkPlanProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(wsWorkPlanProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		wsWorkPlanService.insertWsWorkPlan(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = wsWorkPlanBatchJob.exportFile("20230426", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = wsWorkPlanBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		wsWorkPlanService.insertWsWorkPlan(sample());
		int first = wsWorkPlanProcService.summarizeDaily("20230426", "T1");
		assertTrue(first >= 1);
		assertEquals(first, wsWorkPlanProcService.summarizeDaily("20230426", "T2"));
		assertTrue(wsWorkPlanBatchJob.summarize("20230426").getSuccessCnt() >= first);
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		wsWorkPlanService.insertWsWorkPlan(sample());
		wsWorkPlanProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			wsWorkPlanProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		wsWorkPlanProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		WsWorkPlanHistVO vo = new WsWorkPlanHistVO();
		vo.setWorkPlanNo("WWP00002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("최지우");
		vo.setWorkDt("20221209");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("04");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20221206181500");
		vo.setChgIp("10.20.15.151");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsWorkPlanHistService.insertWsWorkPlanHist(vo);
		vo.setAgentNm("수정");
		wsWorkPlanHistService.updateWsWorkPlanHist(vo);
		assertEquals("수정", wsWorkPlanHistService.selectWsWorkPlanHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsWorkPlanHistService.selectWsWorkPlanHistListTotCnt(searchVO);
		assertFalse(wsWorkPlanHistService.selectWsWorkPlanHistList(searchVO).isEmpty());
		wsWorkPlanHistService.deleteWsWorkPlanHist(vo);
		assertEquals(before - 1, wsWorkPlanHistService.selectWsWorkPlanHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		WsWorkPlanAprvVO vo = new WsWorkPlanAprvVO();
		vo.setWorkPlanNo("WWP00002024001");
		vo.setAprvSeq("99");
		vo.setAgentNm("박도윤");
		vo.setWorkDt("20230804");
		vo.setAprvStepCd("01");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20230802");
		vo.setAprvDt("20230813103500");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsWorkPlanAprvService.insertWsWorkPlanAprv(vo);
		vo.setAgentNm("수정");
		wsWorkPlanAprvService.updateWsWorkPlanAprv(vo);
		assertEquals("수정", wsWorkPlanAprvService.selectWsWorkPlanAprv(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsWorkPlanAprvService.selectWsWorkPlanAprvListTotCnt(searchVO);
		assertFalse(wsWorkPlanAprvService.selectWsWorkPlanAprvList(searchVO).isEmpty());
		wsWorkPlanAprvService.deleteWsWorkPlanAprv(vo);
		assertEquals(before - 1, wsWorkPlanAprvService.selectWsWorkPlanAprvListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		WsWorkPlanDtlVO vo = new WsWorkPlanDtlVO();
		vo.setWorkPlanNo("WWP00002024001");
		vo.setDtlSeq("99");
		vo.setAgentNm("이서연");
		vo.setWorkDt("20231220");
		vo.setItemCd("IT00007009");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("02");
		vo.setItemQty("211");
		vo.setUnitAmt("100000");
		vo.setDtlAmt("100000");
		vo.setMgmtNo("MG00005172");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsWorkPlanDtlService.insertWsWorkPlanDtl(vo);
		vo.setAgentNm("수정");
		wsWorkPlanDtlService.updateWsWorkPlanDtl(vo);
		assertEquals("수정", wsWorkPlanDtlService.selectWsWorkPlanDtl(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsWorkPlanDtlService.selectWsWorkPlanDtlListTotCnt(searchVO);
		assertFalse(wsWorkPlanDtlService.selectWsWorkPlanDtlList(searchVO).isEmpty());
		wsWorkPlanDtlService.deleteWsWorkPlanDtl(vo);
		assertEquals(before - 1, wsWorkPlanDtlService.selectWsWorkPlanDtlListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		WsWorkPlanDaySumVO vo = new WsWorkPlanDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00005305");
		vo.setShiftCd("01");
		vo.setNewCnt("324");
		vo.setDoneCnt("298");
		vo.setCancelCnt("203");
		vo.setSumCnt("281");
		vo.setSumAmt("100000");
		vo.setBefDayCnt("154");
		vo.setBefDayAmt("3000000");
		vo.setMonAccumCnt("419");
		vo.setMonAccumAmt("2500000");
		vo.setJobRunNo("JO00002008");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsWorkPlanDaySumService.insertWsWorkPlanDaySum(vo);
		vo.setJobRunNo("수정");
		wsWorkPlanDaySumService.updateWsWorkPlanDaySum(vo);
		assertEquals("수정", wsWorkPlanDaySumService.selectWsWorkPlanDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsWorkPlanDaySumService.selectWsWorkPlanDaySumListTotCnt(searchVO);
		assertFalse(wsWorkPlanDaySumService.selectWsWorkPlanDaySumList(searchVO).isEmpty());
		wsWorkPlanDaySumService.deleteWsWorkPlanDaySum(vo);
		assertEquals(before - 1, wsWorkPlanDaySumService.selectWsWorkPlanDaySumListTotCnt(searchVO));
	}
}
