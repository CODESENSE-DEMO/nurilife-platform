package kr.co.nurilife.dws.rp.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.batch.RpSubscriptionBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 보고서구독 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RpSubscriptionDbTest extends DbTestBase {

	@Resource(name = "rpSubscriptionService")
	private RpSubscriptionService rpSubscriptionService;

	@Resource(name = "rpSubscriptionProcService")
	private RpSubscriptionProcService rpSubscriptionProcService;

	@Resource(name = "rpSubscriptionBatchJob")
	private RpSubscriptionBatchJob rpSubscriptionBatchJob;

	@Resource(name = "rpSubscriptionHistService")
	private RpSubscriptionHistService rpSubscriptionHistService;

	@Resource(name = "rpSubscriptionNotiService")
	private RpSubscriptionNotiService rpSubscriptionNotiService;

	@Resource(name = "rpSubscriptionErrService")
	private RpSubscriptionErrService rpSubscriptionErrService;

	@Resource(name = "rpSubscriptionDaySumService")
	private RpSubscriptionDaySumService rpSubscriptionDaySumService;

	private static final String NO = "TRS00000202400";

	private RpSubscriptionVO sample() {
		RpSubscriptionVO vo = new RpSubscriptionVO();
		vo.setReportNo("RR000002024001");
		vo.setUserId("user01");
		vo.setUserNm("최지우");
		vo.setChannelCd("01");
		vo.setStartDt("20241213");
		vo.setEndDt("20241222");
		vo.setSendTm("1214");
		vo.setFormatCd("01");
		vo.setSendCnt("121");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setSubscNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rpSubscriptionService.registRpSubscription(sample());
		rpSubscriptionProcService.extract(NO, user("user01"), "정상 처리");
		rpSubscriptionProcService.cleanse(NO, user("user01"), "정상 처리");
		rpSubscriptionProcService.load(NO, user("user01"), "정상 처리");
		rpSubscriptionProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", rpSubscriptionService.retrieveRpSubscription(sample()).getStatCd());
		assertEquals(4, rpSubscriptionProcService.retrieveHistory(NO).size());
		try {
			rpSubscriptionProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RpSubscriptionVO vo = sample();
		vo.setStatCd("05");
		rpSubscriptionService.registRpSubscription(vo);
		assertEquals("01", rpSubscriptionService.retrieveRpSubscription(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rpSubscriptionService.registRpSubscription(sample());
		rpSubscriptionService.modifyRpSubscription(sample());
		rpSubscriptionProcService.extract(NO, user("user01"), "정상 처리");
		try {
			rpSubscriptionService.modifyRpSubscription(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rpSubscriptionService.removeRpSubscription(sample());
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
		assertEquals(10, rpSubscriptionService.retrieveRpSubscriptionList(searchVO).size());
		assertTrue(rpSubscriptionService.retrieveRpSubscriptionListCnt(searchVO) >= 15);
		assertFalse(rpSubscriptionProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rpSubscriptionProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rpSubscriptionService.registRpSubscription(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rpSubscriptionBatchJob.exportFile("20241213", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rpSubscriptionBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		rpSubscriptionService.registRpSubscription(sample());
		int first = rpSubscriptionProcService.summarizeDaily("20241213", "T1");
		assertTrue(first >= 1);
		assertEquals(first, rpSubscriptionProcService.summarizeDaily("20241213", "T2"));
		assertTrue(rpSubscriptionBatchJob.summarize("20241213").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RpSubscriptionHistVO vo = new RpSubscriptionHistVO();
		vo.setSubscNo("RS000002024001");
		vo.setHistSeq("99");
		vo.setUserNm("최지우");
		vo.setStartDt("20230828");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("03");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230801100300");
		vo.setChgIp("10.20.8.39");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpSubscriptionHistService.registRpSubscriptionHist(vo);
		vo.setUserNm("수정");
		rpSubscriptionHistService.modifyRpSubscriptionHist(vo);
		assertEquals("수정", rpSubscriptionHistService.retrieveRpSubscriptionHist(vo).getUserNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpSubscriptionHistService.retrieveRpSubscriptionHistListCnt(searchVO);
		assertFalse(rpSubscriptionHistService.retrieveRpSubscriptionHistList(searchVO).isEmpty());
		rpSubscriptionHistService.removeRpSubscriptionHist(vo);
		assertEquals(before - 1, rpSubscriptionHistService.retrieveRpSubscriptionHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		RpSubscriptionNotiVO vo = new RpSubscriptionNotiVO();
		vo.setSubscNo("RS000002024001");
		vo.setNotiSeq("99");
		vo.setUserNm("이서연");
		vo.setStartDt("20231020");
		vo.setNotiChannelCd("02");
		vo.setNotiTypeCd("05");
		vo.setRecvUserId("user01");
		vo.setRecvNm("김민준");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20231010110100");
		vo.setReadYn("Y");
		vo.setSendResultCd("03");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpSubscriptionNotiService.registRpSubscriptionNoti(vo);
		vo.setUserNm("수정");
		rpSubscriptionNotiService.modifyRpSubscriptionNoti(vo);
		assertEquals("수정", rpSubscriptionNotiService.retrieveRpSubscriptionNoti(vo).getUserNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpSubscriptionNotiService.retrieveRpSubscriptionNotiListCnt(searchVO);
		assertFalse(rpSubscriptionNotiService.retrieveRpSubscriptionNotiList(searchVO).isEmpty());
		rpSubscriptionNotiService.removeRpSubscriptionNoti(vo);
		assertEquals(before - 1, rpSubscriptionNotiService.retrieveRpSubscriptionNotiListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		RpSubscriptionErrVO vo = new RpSubscriptionErrVO();
		vo.setSubscNo("RS000002024001");
		vo.setErrSeq("99");
		vo.setUserNm("김민준");
		vo.setStartDt("20220421");
		vo.setErrCd("ER00004493");
		vo.setErrStepCd("05");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20220425141700");
		vo.setRetryCnt("458");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20220419");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpSubscriptionErrService.registRpSubscriptionErr(vo);
		vo.setUserNm("수정");
		rpSubscriptionErrService.modifyRpSubscriptionErr(vo);
		assertEquals("수정", rpSubscriptionErrService.retrieveRpSubscriptionErr(vo).getUserNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpSubscriptionErrService.retrieveRpSubscriptionErrListCnt(searchVO);
		assertFalse(rpSubscriptionErrService.retrieveRpSubscriptionErrList(searchVO).isEmpty());
		rpSubscriptionErrService.removeRpSubscriptionErr(vo);
		assertEquals(before - 1, rpSubscriptionErrService.retrieveRpSubscriptionErrListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		RpSubscriptionDaySumVO vo = new RpSubscriptionDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00002117");
		vo.setChannelCd("02");
		vo.setNewCnt("20");
		vo.setDoneCnt("372");
		vo.setCancelCnt("306");
		vo.setSumCnt("19");
		vo.setSumAmt("2500000");
		vo.setBefDayCnt("167");
		vo.setBefDayAmt("3000000");
		vo.setMonAccumCnt("450");
		vo.setMonAccumAmt("500000");
		vo.setJobRunNo("JO00001248");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpSubscriptionDaySumService.registRpSubscriptionDaySum(vo);
		vo.setJobRunNo("수정");
		rpSubscriptionDaySumService.modifyRpSubscriptionDaySum(vo);
		assertEquals("수정", rpSubscriptionDaySumService.retrieveRpSubscriptionDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpSubscriptionDaySumService.retrieveRpSubscriptionDaySumListCnt(searchVO);
		assertFalse(rpSubscriptionDaySumService.retrieveRpSubscriptionDaySumList(searchVO).isEmpty());
		rpSubscriptionDaySumService.removeRpSubscriptionDaySum(vo);
		assertEquals(before - 1, rpSubscriptionDaySumService.retrieveRpSubscriptionDaySumListCnt(searchVO));
	}
}
