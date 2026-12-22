package kr.co.nurilife.cpt.sc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.batch.ScOtpIssueBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 인증번호발급 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class ScOtpIssueDbTest extends DbTestBase {

	@Resource(name = "scOtpIssueService")
	private ScOtpIssueService scOtpIssueService;

	@Resource(name = "scOtpIssueProcService")
	private ScOtpIssueProcService scOtpIssueProcService;

	@Resource(name = "scOtpIssueBatchJob")
	private ScOtpIssueBatchJob scOtpIssueBatchJob;

	@Resource(name = "scOtpIssueHistService")
	private ScOtpIssueHistService scOtpIssueHistService;

	@Resource(name = "scOtpIssueNotiService")
	private ScOtpIssueNotiService scOtpIssueNotiService;

	@Resource(name = "scOtpIssueErrService")
	private ScOtpIssueErrService scOtpIssueErrService;

	@Resource(name = "scOtpIssueDaySumService")
	private ScOtpIssueDaySumService scOtpIssueDaySumService;

	private static final String NO = "TSOI00002024001";

	private ScOtpIssueVO sample() {
		ScOtpIssueVO vo = new ScOtpIssueVO();
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("이서연");
		vo.setMobileNo("010-8106-1391");
		vo.setPurposeCd("01");
		vo.setIssueDt("20221018");
		vo.setExpireSec("6");
		vo.setTryCnt("86");
		vo.setVerifyYn("Y");
		vo.setOtpHash("인증번호해시 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setOtpNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		scOtpIssueService.registScOtpIssue(sample());
		scOtpIssueProcService.verify(NO, user("user01"), "정상 처리");
		scOtpIssueProcService.receive(NO, user("user01"), "정상 처리");
		scOtpIssueProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", scOtpIssueService.retrieveScOtpIssue(sample()).getStatCd());
		assertEquals(3, scOtpIssueProcService.retrieveHistory(NO).size());
		try {
			scOtpIssueProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		ScOtpIssueVO vo = sample();
		vo.setStatCd("04");
		scOtpIssueService.registScOtpIssue(vo);
		assertEquals("01", scOtpIssueService.retrieveScOtpIssue(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		scOtpIssueService.registScOtpIssue(sample());
		scOtpIssueService.modifyScOtpIssue(sample());
		scOtpIssueProcService.verify(NO, user("user01"), "정상 처리");
		try {
			scOtpIssueService.modifyScOtpIssue(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			scOtpIssueService.removeScOtpIssue(sample());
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
		assertEquals(10, scOtpIssueService.retrieveScOtpIssueList(searchVO).size());
		assertTrue(scOtpIssueService.retrieveScOtpIssueListCnt(searchVO) >= 15);
		assertFalse(scOtpIssueProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(scOtpIssueProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		scOtpIssueService.registScOtpIssue(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = scOtpIssueBatchJob.exportFile("20221018", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = scOtpIssueBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		scOtpIssueService.registScOtpIssue(sample());
		int first = scOtpIssueProcService.summarizeDaily("20221018", "T1");
		assertTrue(first >= 1);
		assertEquals(first, scOtpIssueProcService.summarizeDaily("20221018", "T2"));
		assertTrue(scOtpIssueBatchJob.summarize("20221018").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		ScOtpIssueHistVO vo = new ScOtpIssueHistVO();
		vo.setOtpNo("SOI00002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("박도윤");
		vo.setIssueDt("20230214");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("04");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230208181800");
		vo.setChgIp("10.20.18.71");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scOtpIssueHistService.registScOtpIssueHist(vo);
		vo.setMemberNm("수정");
		scOtpIssueHistService.modifyScOtpIssueHist(vo);
		assertEquals("수정", scOtpIssueHistService.retrieveScOtpIssueHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scOtpIssueHistService.retrieveScOtpIssueHistListCnt(searchVO);
		assertFalse(scOtpIssueHistService.retrieveScOtpIssueHistList(searchVO).isEmpty());
		scOtpIssueHistService.removeScOtpIssueHist(vo);
		assertEquals(before - 1, scOtpIssueHistService.retrieveScOtpIssueHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		ScOtpIssueNotiVO vo = new ScOtpIssueNotiVO();
		vo.setOtpNo("SOI00002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("박도윤");
		vo.setIssueDt("20240921");
		vo.setNotiChannelCd("03");
		vo.setNotiTypeCd("01");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240922122400");
		vo.setReadYn("Y");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scOtpIssueNotiService.registScOtpIssueNoti(vo);
		vo.setMemberNm("수정");
		scOtpIssueNotiService.modifyScOtpIssueNoti(vo);
		assertEquals("수정", scOtpIssueNotiService.retrieveScOtpIssueNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scOtpIssueNotiService.retrieveScOtpIssueNotiListCnt(searchVO);
		assertFalse(scOtpIssueNotiService.retrieveScOtpIssueNotiList(searchVO).isEmpty());
		scOtpIssueNotiService.removeScOtpIssueNoti(vo);
		assertEquals(before - 1, scOtpIssueNotiService.retrieveScOtpIssueNotiListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		ScOtpIssueErrVO vo = new ScOtpIssueErrVO();
		vo.setOtpNo("SOI00002024001");
		vo.setErrSeq("99");
		vo.setMemberNm("최지우");
		vo.setIssueDt("20230716");
		vo.setErrCd("ER00008188");
		vo.setErrStepCd("02");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230714131300");
		vo.setRetryCnt("337");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230712");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scOtpIssueErrService.registScOtpIssueErr(vo);
		vo.setMemberNm("수정");
		scOtpIssueErrService.modifyScOtpIssueErr(vo);
		assertEquals("수정", scOtpIssueErrService.retrieveScOtpIssueErr(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scOtpIssueErrService.retrieveScOtpIssueErrListCnt(searchVO);
		assertFalse(scOtpIssueErrService.retrieveScOtpIssueErrList(searchVO).isEmpty());
		scOtpIssueErrService.removeScOtpIssueErr(vo);
		assertEquals(before - 1, scOtpIssueErrService.retrieveScOtpIssueErrListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		ScOtpIssueDaySumVO vo = new ScOtpIssueDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00004545");
		vo.setPurposeCd("05");
		vo.setNewCnt("321");
		vo.setDoneCnt("101");
		vo.setCancelCnt("124");
		vo.setSumCnt("442");
		vo.setSumAmt("100000");
		vo.setBefDayCnt("486");
		vo.setBefDayAmt("3000000");
		vo.setMonAccumCnt("156");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00008704");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scOtpIssueDaySumService.registScOtpIssueDaySum(vo);
		vo.setJobRunNo("수정");
		scOtpIssueDaySumService.modifyScOtpIssueDaySum(vo);
		assertEquals("수정", scOtpIssueDaySumService.retrieveScOtpIssueDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scOtpIssueDaySumService.retrieveScOtpIssueDaySumListCnt(searchVO);
		assertFalse(scOtpIssueDaySumService.retrieveScOtpIssueDaySumList(searchVO).isEmpty());
		scOtpIssueDaySumService.removeScOtpIssueDaySum(vo);
		assertEquals(before - 1, scOtpIssueDaySumService.retrieveScOtpIssueDaySumListCnt(searchVO));
	}
}
