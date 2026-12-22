package kr.co.nurilife.ccs.ws.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.batch.WsForecastBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 콜예측 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class WsForecastDbTest extends DbTestBase {

	@Resource(name = "wsForecastService")
	private WsForecastService wsForecastService;

	@Resource(name = "wsForecastProcService")
	private WsForecastProcService wsForecastProcService;

	@Resource(name = "wsForecastBatchJob")
	private WsForecastBatchJob wsForecastBatchJob;

	@Resource(name = "wsForecastHistService")
	private WsForecastHistService wsForecastHistService;

	@Resource(name = "wsForecastDaySumService")
	private WsForecastDaySumService wsForecastDaySumService;

	@Resource(name = "wsForecastMonClsService")
	private WsForecastMonClsService wsForecastMonClsService;

	@Resource(name = "wsForecastCrctService")
	private WsForecastCrctService wsForecastCrctService;

	private static final String NO = "TWF00000202400";

	private WsForecastVO sample() {
		WsForecastVO vo = new WsForecastVO();
		vo.setBaseDt("20220712");
		vo.setTimeSlotCd("02");
		vo.setForecastNm("예측명 1");
		vo.setExpectCnt("241");
		vo.setActualCnt("164");
		vo.setAhtSec("3");
		vo.setNeedAgentCnt("203");
		vo.setErrorRate("25");
		vo.setHolidayYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setForecastNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		wsForecastService.insertWsForecast(sample());
		wsForecastProcService.allocate(NO, user("user01"), "정상 처리");
		wsForecastProcService.begin(NO, user("user01"), "정상 처리");
		wsForecastProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", wsForecastService.selectWsForecast(sample()).getStatCd());
		assertEquals(3, wsForecastProcService.retrieveHistory(NO).size());
		try {
			wsForecastProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		WsForecastVO vo = sample();
		vo.setStatCd("04");
		wsForecastService.insertWsForecast(vo);
		assertEquals("01", wsForecastService.selectWsForecast(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		wsForecastService.insertWsForecast(sample());
		wsForecastService.updateWsForecast(sample());
		wsForecastProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			wsForecastService.updateWsForecast(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			wsForecastService.deleteWsForecast(sample());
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
		assertEquals(10, wsForecastService.selectWsForecastList(searchVO).size());
		assertTrue(wsForecastService.selectWsForecastListTotCnt(searchVO) >= 15);
		assertFalse(wsForecastProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(wsForecastProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		wsForecastService.insertWsForecast(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = wsForecastBatchJob.exportFile("20220712", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = wsForecastBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		wsForecastService.insertWsForecast(sample());
		int first = wsForecastProcService.summarizeDaily("20220712", "T1");
		assertTrue(first >= 1);
		assertEquals(first, wsForecastProcService.summarizeDaily("20220712", "T2"));
		assertTrue(wsForecastBatchJob.summarize("20220712").getSuccessCnt() >= first);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		wsForecastService.insertWsForecast(sample());
		int rows = wsForecastProcService.closeMonth("202207", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(wsForecastProcService.closeMonth(DtUtil.addYm("202207", 1), user("user01")) >= rows);
		try {
			wsForecastProcService.reopenMonth("202207", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		wsForecastProcService.reopenMonth(DtUtil.addYm("202207", 1), user("user01"));
		wsForecastProcService.reopenMonth("202207", user("user01"));
		assertEquals(rows, wsForecastProcService.closeMonth("202207", user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		wsForecastService.insertWsForecast(sample());
		wsForecastProcService.correct(NO, "예측명 1", "오기 정정", user("user01"));
		try {
			wsForecastProcService.correct(NO, "예측명 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		WsForecastHistVO vo = new WsForecastHistVO();
		vo.setForecastNo("WF000002024001");
		vo.setHistSeq("99");
		vo.setForecastNm("예측명 1");
		vo.setBaseDt("20230215");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("05");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230218152700");
		vo.setChgIp("10.20.23.232");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsForecastHistService.insertWsForecastHist(vo);
		vo.setForecastNm("수정");
		wsForecastHistService.updateWsForecastHist(vo);
		assertEquals("수정", wsForecastHistService.selectWsForecastHist(vo).getForecastNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsForecastHistService.selectWsForecastHistListTotCnt(searchVO);
		assertFalse(wsForecastHistService.selectWsForecastHistList(searchVO).isEmpty());
		wsForecastHistService.deleteWsForecastHist(vo);
		assertEquals(before - 1, wsForecastHistService.selectWsForecastHistListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		WsForecastDaySumVO vo = new WsForecastDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00000012");
		vo.setTimeSlotCd("05");
		vo.setNewCnt("493");
		vo.setDoneCnt("22");
		vo.setCancelCnt("175");
		vo.setSumCnt("435");
		vo.setSumAmt("100000");
		vo.setBefDayCnt("326");
		vo.setBefDayAmt("500000");
		vo.setMonAccumCnt("136");
		vo.setMonAccumAmt("100000");
		vo.setJobRunNo("JO00003744");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsForecastDaySumService.insertWsForecastDaySum(vo);
		vo.setJobRunNo("수정");
		wsForecastDaySumService.updateWsForecastDaySum(vo);
		assertEquals("수정", wsForecastDaySumService.selectWsForecastDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsForecastDaySumService.selectWsForecastDaySumListTotCnt(searchVO);
		assertFalse(wsForecastDaySumService.selectWsForecastDaySumList(searchVO).isEmpty());
		wsForecastDaySumService.deleteWsForecastDaySum(vo);
		assertEquals(before - 1, wsForecastDaySumService.selectWsForecastDaySumListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		WsForecastMonClsVO vo = new WsForecastMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00005908");
		vo.setTimeSlotCd("01");
		vo.setOpenCnt("83");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("500000");
		vo.setDecAmt("100000");
		vo.setCloseCnt("245");
		vo.setCloseAmt("500000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20230318");
		vo.setCloseYn("N");
		vo.setReopenCnt("143");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsForecastMonClsService.insertWsForecastMonCls(vo);
		vo.setCloseUserId("수정");
		wsForecastMonClsService.updateWsForecastMonCls(vo);
		assertEquals("수정", wsForecastMonClsService.selectWsForecastMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsForecastMonClsService.selectWsForecastMonClsListTotCnt(searchVO);
		assertFalse(wsForecastMonClsService.selectWsForecastMonClsList(searchVO).isEmpty());
		wsForecastMonClsService.deleteWsForecastMonCls(vo);
		assertEquals(before - 1, wsForecastMonClsService.selectWsForecastMonClsListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		WsForecastCrctVO vo = new WsForecastCrctVO();
		vo.setForecastNo("WF000002024001");
		vo.setCrctSeq("99");
		vo.setForecastNm("예측명 1");
		vo.setBaseDt("20220721");
		vo.setCrctTypeCd("05");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("500000");
		vo.setAftCrctAmt("2500000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220719");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		wsForecastCrctService.insertWsForecastCrct(vo);
		vo.setForecastNm("수정");
		wsForecastCrctService.updateWsForecastCrct(vo);
		assertEquals("수정", wsForecastCrctService.selectWsForecastCrct(vo).getForecastNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = wsForecastCrctService.selectWsForecastCrctListTotCnt(searchVO);
		assertFalse(wsForecastCrctService.selectWsForecastCrctList(searchVO).isEmpty());
		wsForecastCrctService.deleteWsForecastCrct(vo);
		assertEquals(before - 1, wsForecastCrctService.selectWsForecastCrctListTotCnt(searchVO));
	}
}
