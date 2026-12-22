package kr.co.nurilife.ccs.ws.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.batch.WsSkillGroupBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 스킬그룹 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class WsSkillGroupDbTest extends DbTestBase {

	@Resource(name = "wsSkillGroupService")
	private WsSkillGroupService wsSkillGroupService;

	@Resource(name = "wsSkillGroupProcService")
	private WsSkillGroupProcService wsSkillGroupProcService;

	@Resource(name = "wsSkillGroupBatchJob")
	private WsSkillGroupBatchJob wsSkillGroupBatchJob;

	@Resource(name = "wsSkillGroupHistService")
	private WsSkillGroupHistService wsSkillGroupHistService;

	@Resource(name = "wsSkillGroupDtlService")
	private WsSkillGroupDtlService wsSkillGroupDtlService;

	@Resource(name = "wsSkillGroupCrctService")
	private WsSkillGroupCrctService wsSkillGroupCrctService;

	@Resource(name = "wsSkillGroupDaySumService")
	private WsSkillGroupDaySumService wsSkillGroupDaySumService;

	private static final String NO = "TWSG0000202400";

	private WsSkillGroupVO sample() {
		WsSkillGroupVO vo = new WsSkillGroupVO();
		vo.setSkillNm("스킬명 1");
		vo.setSkillTypeCd("01");
		vo.setPriorityNo("25");
		vo.setAgentCnt("302");
		vo.setSlaSec("4");
		vo.setTargetRate("19.8");
		vo.setOverflowSkillNo("OV00001886");
		vo.setApplyDt("20230204");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setSkillNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		wsSkillGroupService.insertWsSkillGroup(sample());
		wsSkillGroupProcService.allocate(NO, user("user01"), "정상 처리");
		wsSkillGroupProcService.begin(NO, user("user01"), "정상 처리");
		wsSkillGroupProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", wsSkillGroupService.selectWsSkillGroup(sample()).getStatCd());
		assertEquals(3, wsSkillGroupProcService.retrieveHistory(NO).size());
		try {
			wsSkillGroupProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		WsSkillGroupVO vo = sample();
		vo.setStatCd("04");
		wsSkillGroupService.insertWsSkillGroup(vo);
		assertEquals("01", wsSkillGroupService.selectWsSkillGroup(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		wsSkillGroupService.insertWsSkillGroup(sample());
		wsSkillGroupService.updateWsSkillGroup(sample());
		wsSkillGroupProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			wsSkillGroupService.updateWsSkillGroup(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			wsSkillGroupService.deleteWsSkillGroup(sample());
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
		assertEquals(10, wsSkillGroupService.selectWsSkillGroupList(searchVO).size());
		assertTrue(wsSkillGroupService.selectWsSkillGroupListTotCnt(searchVO) >= 15);
		assertFalse(wsSkillGroupProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(wsSkillGroupProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		wsSkillGroupService.insertWsSkillGroup(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = wsSkillGroupBatchJob.exportFile("20230204", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = wsSkillGroupBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		wsSkillGroupService.insertWsSkillGroup(sample());
		int first = wsSkillGroupProcService.summarizeDaily("20230204", "T1");
		assertTrue(first >= 1);
		assertEquals(first, wsSkillGroupProcService.summarizeDaily("20230204", "T2"));
		assertTrue(wsSkillGroupBatchJob.summarize("20230204").getSuccessCnt() >= first);
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		wsSkillGroupService.insertWsSkillGroup(sample());
		wsSkillGroupProcService.correct(NO, "스킬명 1", "오기 정정", user("user01"));
		try {
			wsSkillGroupProcService.correct(NO, "스킬명 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		WsSkillGroupHistVO vo = new WsSkillGroupHistVO();
		vo.setSkillNo("WSG00002024001");
		vo.setHistSeq("99");
		vo.setSkillNm("스킬명 1");
		vo.setApplyDt("20230410");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("04");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230411153300");
		vo.setChgIp("10.20.14.181");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsSkillGroupHistService.insertWsSkillGroupHist(vo);
		vo.setSkillNm("수정");
		wsSkillGroupHistService.updateWsSkillGroupHist(vo);
		assertEquals("수정", wsSkillGroupHistService.selectWsSkillGroupHist(vo).getSkillNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsSkillGroupHistService.selectWsSkillGroupHistListTotCnt(searchVO);
		assertFalse(wsSkillGroupHistService.selectWsSkillGroupHistList(searchVO).isEmpty());
		wsSkillGroupHistService.deleteWsSkillGroupHist(vo);
		assertEquals(before - 1, wsSkillGroupHistService.selectWsSkillGroupHistListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		WsSkillGroupDtlVO vo = new WsSkillGroupDtlVO();
		vo.setSkillNo("WSG00002024001");
		vo.setDtlSeq("99");
		vo.setSkillNm("스킬명 1");
		vo.setApplyDt("20241004");
		vo.setItemCd("IT00000986");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("01");
		vo.setItemQty("430");
		vo.setUnitAmt("1000000");
		vo.setDtlAmt("2500000");
		vo.setMgmtNo("MG00004964");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsSkillGroupDtlService.insertWsSkillGroupDtl(vo);
		vo.setSkillNm("수정");
		wsSkillGroupDtlService.updateWsSkillGroupDtl(vo);
		assertEquals("수정", wsSkillGroupDtlService.selectWsSkillGroupDtl(vo).getSkillNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsSkillGroupDtlService.selectWsSkillGroupDtlListTotCnt(searchVO);
		assertFalse(wsSkillGroupDtlService.selectWsSkillGroupDtlList(searchVO).isEmpty());
		wsSkillGroupDtlService.deleteWsSkillGroupDtl(vo);
		assertEquals(before - 1, wsSkillGroupDtlService.selectWsSkillGroupDtlListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		WsSkillGroupCrctVO vo = new WsSkillGroupCrctVO();
		vo.setSkillNo("WSG00002024001");
		vo.setCrctSeq("99");
		vo.setSkillNm("스킬명 1");
		vo.setApplyDt("20220803");
		vo.setCrctTypeCd("03");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("100000");
		vo.setAftCrctAmt("100000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220802");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsSkillGroupCrctService.insertWsSkillGroupCrct(vo);
		vo.setSkillNm("수정");
		wsSkillGroupCrctService.updateWsSkillGroupCrct(vo);
		assertEquals("수정", wsSkillGroupCrctService.selectWsSkillGroupCrct(vo).getSkillNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsSkillGroupCrctService.selectWsSkillGroupCrctListTotCnt(searchVO);
		assertFalse(wsSkillGroupCrctService.selectWsSkillGroupCrctList(searchVO).isEmpty());
		wsSkillGroupCrctService.deleteWsSkillGroupCrct(vo);
		assertEquals(before - 1, wsSkillGroupCrctService.selectWsSkillGroupCrctListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		WsSkillGroupDaySumVO vo = new WsSkillGroupDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00007609");
		vo.setSkillTypeCd("01");
		vo.setNewCnt("380");
		vo.setDoneCnt("322");
		vo.setCancelCnt("440");
		vo.setSumCnt("6");
		vo.setSumAmt("1000000");
		vo.setBefDayCnt("283");
		vo.setBefDayAmt("100000");
		vo.setMonAccumCnt("141");
		vo.setMonAccumAmt("500000");
		vo.setJobRunNo("JO00007698");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsSkillGroupDaySumService.insertWsSkillGroupDaySum(vo);
		vo.setJobRunNo("수정");
		wsSkillGroupDaySumService.updateWsSkillGroupDaySum(vo);
		assertEquals("수정", wsSkillGroupDaySumService.selectWsSkillGroupDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsSkillGroupDaySumService.selectWsSkillGroupDaySumListTotCnt(searchVO);
		assertFalse(wsSkillGroupDaySumService.selectWsSkillGroupDaySumList(searchVO).isEmpty());
		wsSkillGroupDaySumService.deleteWsSkillGroupDaySum(vo);
		assertEquals(before - 1, wsSkillGroupDaySumService.selectWsSkillGroupDaySumListTotCnt(searchVO));
	}
}
