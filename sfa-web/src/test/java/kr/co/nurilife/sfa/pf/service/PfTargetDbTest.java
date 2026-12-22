package kr.co.nurilife.sfa.pf.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.batch.PfTargetBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 영업목표 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class PfTargetDbTest extends DbTestBase {

	@Resource(name = "pfTargetService")
	private PfTargetService pfTargetService;

	@Resource(name = "pfTargetProcService")
	private PfTargetProcService pfTargetProcService;

	@Resource(name = "pfTargetBatchJob")
	private PfTargetBatchJob pfTargetBatchJob;

	@Resource(name = "pfTargetHistService")
	private PfTargetHistService pfTargetHistService;

	@Resource(name = "pfTargetAprvService")
	private PfTargetAprvService pfTargetAprvService;

	@Resource(name = "pfTargetMonClsService")
	private PfTargetMonClsService pfTargetMonClsService;

	@Resource(name = "pfTargetDaySumService")
	private PfTargetDaySumService pfTargetDaySumService;

	private static final String NO = "TPT00000202400";

	private PfTargetVO sample() {
		PfTargetVO vo = new PfTargetVO();
		vo.setTargetYm("202311");
		vo.setOrgCd("OR2295");
		vo.setOrgNm("조직명 1");
		vo.setTargetTypeCd("02");
		vo.setTargetCnt("437");
		vo.setTargetAmt("500000");
		vo.setResultCnt("28");
		vo.setResultAmt("100000");
		vo.setBaseDt("20231124");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setTargetNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		pfTargetService.registPfTarget(sample());
		pfTargetProcService.assign(NO, user("user01"), "정상 처리");
		pfTargetProcService.start(NO, user("user01"), "정상 처리");
		pfTargetProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", pfTargetService.retrievePfTarget(sample()).getStatCd());
		assertEquals(3, pfTargetProcService.retrieveHistory(NO).size());
		try {
			pfTargetProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		PfTargetVO vo = sample();
		vo.setStatCd("04");
		pfTargetService.registPfTarget(vo);
		assertEquals("01", pfTargetService.retrievePfTarget(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		pfTargetService.registPfTarget(sample());
		pfTargetService.modifyPfTarget(sample());
		pfTargetProcService.assign(NO, user("user01"), "정상 처리");
		try {
			pfTargetService.modifyPfTarget(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			pfTargetService.removePfTarget(sample());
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
		assertEquals(10, pfTargetService.retrievePfTargetList(searchVO).size());
		assertTrue(pfTargetService.retrievePfTargetListCnt(searchVO) >= 15);
		assertFalse(pfTargetProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(pfTargetProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		pfTargetService.registPfTarget(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = pfTargetBatchJob.exportFile("20231124", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = pfTargetBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		pfTargetService.registPfTarget(sample());
		int first = pfTargetProcService.summarizeDaily("20231124", "T1");
		assertTrue(first >= 1);
		assertEquals(first, pfTargetProcService.summarizeDaily("20231124", "T2"));
		assertTrue(pfTargetBatchJob.summarize("20231124").getSuccessCnt() >= first);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		pfTargetService.registPfTarget(sample());
		int rows = pfTargetProcService.closeMonth("202311", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(pfTargetProcService.closeMonth(DtUtil.addYm("202311", 1), user("user01")) >= rows);
		try {
			pfTargetProcService.reopenMonth("202311", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		pfTargetProcService.reopenMonth(DtUtil.addYm("202311", 1), user("user01"));
		pfTargetProcService.reopenMonth("202311", user("user01"));
		assertEquals(rows, pfTargetProcService.closeMonth("202311", user("user01")));
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		pfTargetService.registPfTarget(sample());
		pfTargetProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			pfTargetProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		pfTargetProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		PfTargetHistVO vo = new PfTargetHistVO();
		vo.setTargetNo("PT000002024001");
		vo.setHistSeq("99");
		vo.setOrgNm("조직명 1");
		vo.setTargetAmt("300000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("03");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240410163900");
		vo.setChgIp("10.20.6.3");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfTargetHistService.registPfTargetHist(vo);
		vo.setOrgNm("수정");
		pfTargetHistService.modifyPfTargetHist(vo);
		assertEquals("수정", pfTargetHistService.retrievePfTargetHist(vo).getOrgNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfTargetHistService.retrievePfTargetHistListCnt(searchVO);
		assertFalse(pfTargetHistService.retrievePfTargetHistList(searchVO).isEmpty());
		pfTargetHistService.removePfTargetHist(vo);
		assertEquals(before - 1, pfTargetHistService.retrievePfTargetHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		PfTargetAprvVO vo = new PfTargetAprvVO();
		vo.setTargetNo("PT000002024001");
		vo.setAprvSeq("99");
		vo.setOrgNm("조직명 1");
		vo.setTargetAmt("1000000");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("이서연");
		vo.setReqUserId("user01");
		vo.setReqDt("20221010");
		vo.setAprvDt("20221027120800");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfTargetAprvService.registPfTargetAprv(vo);
		vo.setOrgNm("수정");
		pfTargetAprvService.modifyPfTargetAprv(vo);
		assertEquals("수정", pfTargetAprvService.retrievePfTargetAprv(vo).getOrgNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfTargetAprvService.retrievePfTargetAprvListCnt(searchVO);
		assertFalse(pfTargetAprvService.retrievePfTargetAprvList(searchVO).isEmpty());
		pfTargetAprvService.removePfTargetAprv(vo);
		assertEquals(before - 1, pfTargetAprvService.retrievePfTargetAprvListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		PfTargetMonClsVO vo = new PfTargetMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00005808");
		vo.setTargetTypeCd("05");
		vo.setOpenCnt("361");
		vo.setOpenAmt("1000000");
		vo.setIncAmt("3000000");
		vo.setDecAmt("500000");
		vo.setCloseCnt("194");
		vo.setCloseAmt("2500000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20230905");
		vo.setCloseYn("N");
		vo.setReopenCnt("412");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfTargetMonClsService.registPfTargetMonCls(vo);
		vo.setCloseUserId("수정");
		pfTargetMonClsService.modifyPfTargetMonCls(vo);
		assertEquals("수정", pfTargetMonClsService.retrievePfTargetMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfTargetMonClsService.retrievePfTargetMonClsListCnt(searchVO);
		assertFalse(pfTargetMonClsService.retrievePfTargetMonClsList(searchVO).isEmpty());
		pfTargetMonClsService.removePfTargetMonCls(vo);
		assertEquals(before - 1, pfTargetMonClsService.retrievePfTargetMonClsListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		PfTargetDaySumVO vo = new PfTargetDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00002738");
		vo.setTargetTypeCd("01");
		vo.setNewCnt("384");
		vo.setDoneCnt("306");
		vo.setCancelCnt("168");
		vo.setSumCnt("242");
		vo.setSumAmt("2500000");
		vo.setBefDayCnt("174");
		vo.setBefDayAmt("500000");
		vo.setMonAccumCnt("238");
		vo.setMonAccumAmt("100000");
		vo.setJobRunNo("JO00009630");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfTargetDaySumService.registPfTargetDaySum(vo);
		vo.setJobRunNo("수정");
		pfTargetDaySumService.modifyPfTargetDaySum(vo);
		assertEquals("수정", pfTargetDaySumService.retrievePfTargetDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfTargetDaySumService.retrievePfTargetDaySumListCnt(searchVO);
		assertFalse(pfTargetDaySumService.retrievePfTargetDaySumList(searchVO).isEmpty());
		pfTargetDaySumService.removePfTargetDaySum(vo);
		assertEquals(before - 1, pfTargetDaySumService.retrievePfTargetDaySumListCnt(searchVO));
	}
}
