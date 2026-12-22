package kr.co.nurilife.cpt.rq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.batch.RqReservationBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 상담예약 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RqReservationDbTest extends DbTestBase {

	@Resource(name = "rqReservationService")
	private RqReservationService rqReservationService;

	@Resource(name = "rqReservationProcService")
	private RqReservationProcService rqReservationProcService;

	@Resource(name = "rqReservationBatchJob")
	private RqReservationBatchJob rqReservationBatchJob;

	@Resource(name = "rqReservationHistService")
	private RqReservationHistService rqReservationHistService;

	@Resource(name = "rqReservationNotiService")
	private RqReservationNotiService rqReservationNotiService;

	@Resource(name = "rqReservationErrService")
	private RqReservationErrService rqReservationErrService;

	@Resource(name = "rqReservationDaySumService")
	private RqReservationDaySumService rqReservationDaySumService;

	private static final String NO = "TRR00000202400";

	private RqReservationVO sample() {
		RqReservationVO vo = new RqReservationVO();
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("이서연");
		vo.setBranchCd("BR1973");
		vo.setReserveDt("20230503");
		vo.setReserveTm("1351");
		vo.setConsultTypeCd("02");
		vo.setTelNo("010-5372-4228");
		vo.setVisitYn("Y");
		vo.setNoShowCnt("467");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setReserveNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rqReservationService.registRqReservation(sample());
		rqReservationProcService.verify(NO, user("user01"), "정상 처리");
		rqReservationProcService.receive(NO, user("user01"), "정상 처리");
		rqReservationProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", rqReservationService.retrieveRqReservation(sample()).getStatCd());
		assertEquals(3, rqReservationProcService.retrieveHistory(NO).size());
		try {
			rqReservationProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RqReservationVO vo = sample();
		vo.setStatCd("04");
		rqReservationService.registRqReservation(vo);
		assertEquals("01", rqReservationService.retrieveRqReservation(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rqReservationService.registRqReservation(sample());
		rqReservationService.modifyRqReservation(sample());
		rqReservationProcService.verify(NO, user("user01"), "정상 처리");
		try {
			rqReservationService.modifyRqReservation(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rqReservationService.removeRqReservation(sample());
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
		assertEquals(10, rqReservationService.retrieveRqReservationList(searchVO).size());
		assertTrue(rqReservationService.retrieveRqReservationListCnt(searchVO) >= 15);
		assertFalse(rqReservationProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rqReservationProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rqReservationService.registRqReservation(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rqReservationBatchJob.exportFile("20230503", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rqReservationBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		rqReservationService.registRqReservation(sample());
		int first = rqReservationProcService.summarizeDaily("20230503", "T1");
		assertTrue(first >= 1);
		assertEquals(first, rqReservationProcService.summarizeDaily("20230503", "T2"));
		assertTrue(rqReservationBatchJob.summarize("20230503").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RqReservationHistVO vo = new RqReservationHistVO();
		vo.setReserveNo("RR000002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("박도윤");
		vo.setReserveDt("20230704");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("01");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230719163200");
		vo.setChgIp("10.20.11.115");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqReservationHistService.registRqReservationHist(vo);
		vo.setMemberNm("수정");
		rqReservationHistService.modifyRqReservationHist(vo);
		assertEquals("수정", rqReservationHistService.retrieveRqReservationHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqReservationHistService.retrieveRqReservationHistListCnt(searchVO);
		assertFalse(rqReservationHistService.retrieveRqReservationHistList(searchVO).isEmpty());
		rqReservationHistService.removeRqReservationHist(vo);
		assertEquals(before - 1, rqReservationHistService.retrieveRqReservationHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		RqReservationNotiVO vo = new RqReservationNotiVO();
		vo.setReserveNo("RR000002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("박도윤");
		vo.setReserveDt("20230927");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("김민준");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20230904114300");
		vo.setReadYn("N");
		vo.setSendResultCd("02");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqReservationNotiService.registRqReservationNoti(vo);
		vo.setMemberNm("수정");
		rqReservationNotiService.modifyRqReservationNoti(vo);
		assertEquals("수정", rqReservationNotiService.retrieveRqReservationNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqReservationNotiService.retrieveRqReservationNotiListCnt(searchVO);
		assertFalse(rqReservationNotiService.retrieveRqReservationNotiList(searchVO).isEmpty());
		rqReservationNotiService.removeRqReservationNoti(vo);
		assertEquals(before - 1, rqReservationNotiService.retrieveRqReservationNotiListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		RqReservationErrVO vo = new RqReservationErrVO();
		vo.setReserveNo("RR000002024001");
		vo.setErrSeq("99");
		vo.setMemberNm("최지우");
		vo.setReserveDt("20241014");
		vo.setErrCd("ER00007270");
		vo.setErrStepCd("05");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20241024155600");
		vo.setRetryCnt("141");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20241016");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqReservationErrService.registRqReservationErr(vo);
		vo.setMemberNm("수정");
		rqReservationErrService.modifyRqReservationErr(vo);
		assertEquals("수정", rqReservationErrService.retrieveRqReservationErr(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqReservationErrService.retrieveRqReservationErrListCnt(searchVO);
		assertFalse(rqReservationErrService.retrieveRqReservationErrList(searchVO).isEmpty());
		rqReservationErrService.removeRqReservationErr(vo);
		assertEquals(before - 1, rqReservationErrService.retrieveRqReservationErrListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		RqReservationDaySumVO vo = new RqReservationDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00002037");
		vo.setConsultTypeCd("01");
		vo.setNewCnt("347");
		vo.setDoneCnt("122");
		vo.setCancelCnt("449");
		vo.setSumCnt("32");
		vo.setSumAmt("300000");
		vo.setBefDayCnt("283");
		vo.setBefDayAmt("1000000");
		vo.setMonAccumCnt("298");
		vo.setMonAccumAmt("300000");
		vo.setJobRunNo("JO00004143");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqReservationDaySumService.registRqReservationDaySum(vo);
		vo.setJobRunNo("수정");
		rqReservationDaySumService.modifyRqReservationDaySum(vo);
		assertEquals("수정", rqReservationDaySumService.retrieveRqReservationDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqReservationDaySumService.retrieveRqReservationDaySumListCnt(searchVO);
		assertFalse(rqReservationDaySumService.retrieveRqReservationDaySumList(searchVO).isEmpty());
		rqReservationDaySumService.removeRqReservationDaySum(vo);
		assertEquals(before - 1, rqReservationDaySumService.retrieveRqReservationDaySumListCnt(searchVO));
	}
}
