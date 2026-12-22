package kr.co.nurilife.sfa.ac.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.batch.AcScheduleBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 영업일정 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class AcScheduleDbTest extends DbTestBase {

	@Resource(name = "acScheduleService")
	private AcScheduleService acScheduleService;

	@Resource(name = "acScheduleProcService")
	private AcScheduleProcService acScheduleProcService;

	@Resource(name = "acScheduleBatchJob")
	private AcScheduleBatchJob acScheduleBatchJob;

	@Resource(name = "acScheduleHistService")
	private AcScheduleHistService acScheduleHistService;

	@Resource(name = "acScheduleNotiService")
	private AcScheduleNotiService acScheduleNotiService;

	@Resource(name = "acScheduleErrService")
	private AcScheduleErrService acScheduleErrService;

	@Resource(name = "acScheduleDaySumService")
	private AcScheduleDaySumService acScheduleDaySumService;

	private static final String NO = "TAS00000202400";

	private AcScheduleVO sample() {
		AcScheduleVO vo = new AcScheduleVO();
		vo.setAgentCd("AG000962");
		vo.setScheduleNm("일정명 1");
		vo.setStartDt("20220708");
		vo.setEndDt("20220728");
		vo.setScheduleTypeCd("01");
		vo.setRepeatCd("02");
		vo.setAlarmMi("25");
		vo.setShareYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setScheduleNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		acScheduleService.registAcSchedule(sample());
		acScheduleProcService.assign(NO, user("user01"), "정상 처리");
		acScheduleProcService.start(NO, user("user01"), "정상 처리");
		acScheduleProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", acScheduleService.retrieveAcSchedule(sample()).getStatCd());
		assertEquals(3, acScheduleProcService.retrieveHistory(NO).size());
		try {
			acScheduleProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		AcScheduleVO vo = sample();
		vo.setStatCd("04");
		acScheduleService.registAcSchedule(vo);
		assertEquals("01", acScheduleService.retrieveAcSchedule(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		acScheduleService.registAcSchedule(sample());
		acScheduleService.modifyAcSchedule(sample());
		acScheduleProcService.assign(NO, user("user01"), "정상 처리");
		try {
			acScheduleService.modifyAcSchedule(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			acScheduleService.removeAcSchedule(sample());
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
		assertEquals(10, acScheduleService.retrieveAcScheduleList(searchVO).size());
		assertTrue(acScheduleService.retrieveAcScheduleListCnt(searchVO) >= 15);
		assertFalse(acScheduleProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(acScheduleProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		acScheduleService.registAcSchedule(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = acScheduleBatchJob.exportFile("20220708", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = acScheduleBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		acScheduleService.registAcSchedule(sample());
		int first = acScheduleProcService.summarizeDaily("20220708", "T1");
		assertTrue(first >= 1);
		assertEquals(first, acScheduleProcService.summarizeDaily("20220708", "T2"));
		assertTrue(acScheduleBatchJob.summarize("20220708").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		AcScheduleHistVO vo = new AcScheduleHistVO();
		vo.setScheduleNo("AS000002024001");
		vo.setHistSeq("99");
		vo.setScheduleNm("일정명 1");
		vo.setStartDt("20220117");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("02");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220121180500");
		vo.setChgIp("10.20.20.25");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acScheduleHistService.registAcScheduleHist(vo);
		vo.setScheduleNm("수정");
		acScheduleHistService.modifyAcScheduleHist(vo);
		assertEquals("수정", acScheduleHistService.retrieveAcScheduleHist(vo).getScheduleNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acScheduleHistService.retrieveAcScheduleHistListCnt(searchVO);
		assertFalse(acScheduleHistService.retrieveAcScheduleHistList(searchVO).isEmpty());
		acScheduleHistService.removeAcScheduleHist(vo);
		assertEquals(before - 1, acScheduleHistService.retrieveAcScheduleHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		AcScheduleNotiVO vo = new AcScheduleNotiVO();
		vo.setScheduleNo("AS000002024001");
		vo.setNotiSeq("99");
		vo.setScheduleNm("일정명 1");
		vo.setStartDt("20220109");
		vo.setNotiChannelCd("02");
		vo.setNotiTypeCd("04");
		vo.setRecvUserId("user01");
		vo.setRecvNm("김민준");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20220125144700");
		vo.setReadYn("Y");
		vo.setSendResultCd("03");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acScheduleNotiService.registAcScheduleNoti(vo);
		vo.setScheduleNm("수정");
		acScheduleNotiService.modifyAcScheduleNoti(vo);
		assertEquals("수정", acScheduleNotiService.retrieveAcScheduleNoti(vo).getScheduleNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acScheduleNotiService.retrieveAcScheduleNotiListCnt(searchVO);
		assertFalse(acScheduleNotiService.retrieveAcScheduleNotiList(searchVO).isEmpty());
		acScheduleNotiService.removeAcScheduleNoti(vo);
		assertEquals(before - 1, acScheduleNotiService.retrieveAcScheduleNotiListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		AcScheduleErrVO vo = new AcScheduleErrVO();
		vo.setScheduleNo("AS000002024001");
		vo.setErrSeq("99");
		vo.setScheduleNm("일정명 1");
		vo.setStartDt("20220602");
		vo.setErrCd("ER00008120");
		vo.setErrStepCd("02");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20220611110100");
		vo.setRetryCnt("332");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20220622");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acScheduleErrService.registAcScheduleErr(vo);
		vo.setScheduleNm("수정");
		acScheduleErrService.modifyAcScheduleErr(vo);
		assertEquals("수정", acScheduleErrService.retrieveAcScheduleErr(vo).getScheduleNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acScheduleErrService.retrieveAcScheduleErrListCnt(searchVO);
		assertFalse(acScheduleErrService.retrieveAcScheduleErrList(searchVO).isEmpty());
		acScheduleErrService.removeAcScheduleErr(vo);
		assertEquals(before - 1, acScheduleErrService.retrieveAcScheduleErrListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		AcScheduleDaySumVO vo = new AcScheduleDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00008839");
		vo.setScheduleTypeCd("04");
		vo.setNewCnt("107");
		vo.setDoneCnt("306");
		vo.setCancelCnt("213");
		vo.setSumCnt("465");
		vo.setSumAmt("3000000");
		vo.setBefDayCnt("356");
		vo.setBefDayAmt("1000000");
		vo.setMonAccumCnt("204");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00006595");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acScheduleDaySumService.registAcScheduleDaySum(vo);
		vo.setJobRunNo("수정");
		acScheduleDaySumService.modifyAcScheduleDaySum(vo);
		assertEquals("수정", acScheduleDaySumService.retrieveAcScheduleDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acScheduleDaySumService.retrieveAcScheduleDaySumListCnt(searchVO);
		assertFalse(acScheduleDaySumService.retrieveAcScheduleDaySumList(searchVO).isEmpty());
		acScheduleDaySumService.removeAcScheduleDaySum(vo);
		assertEquals(before - 1, acScheduleDaySumService.retrieveAcScheduleDaySumListCnt(searchVO));
	}
}
