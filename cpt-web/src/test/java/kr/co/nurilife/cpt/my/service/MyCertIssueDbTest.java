package kr.co.nurilife.cpt.my.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.batch.MyCertIssueBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 증명서발급 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class MyCertIssueDbTest extends DbTestBase {

	@Resource(name = "myCertIssueService")
	private MyCertIssueService myCertIssueService;

	@Resource(name = "myCertIssueProcService")
	private MyCertIssueProcService myCertIssueProcService;

	@Resource(name = "myCertIssueBatchJob")
	private MyCertIssueBatchJob myCertIssueBatchJob;

	@Resource(name = "myCertIssueHistService")
	private MyCertIssueHistService myCertIssueHistService;

	@Resource(name = "myCertIssueAtchService")
	private MyCertIssueAtchService myCertIssueAtchService;

	@Resource(name = "myCertIssueNotiService")
	private MyCertIssueNotiService myCertIssueNotiService;

	@Resource(name = "myCertIssueDaySumService")
	private MyCertIssueDaySumService myCertIssueDaySumService;

	private static final String NO = "TMCI00002024001";

	private MyCertIssueVO sample() {
		MyCertIssueVO vo = new MyCertIssueVO();
		vo.setContNo("CO00001325");
		vo.setMemberNm("최지우");
		vo.setCertTypeCd("01");
		vo.setIssueDt("20240717");
		vo.setIssueCnt("380");
		vo.setExpireDt("20240723");
		vo.setSubmitOrgNm("제출처명 1");
		vo.setEnglishYn("N");
		vo.setFeeAmt("2500000");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setCertNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		myCertIssueService.registMyCertIssue(sample());
		MyCertIssueAtchVO atch = new MyCertIssueAtchVO();
		atch.setCertNo(NO);
		atch.setAtchSeq("1");
		atch.setMemberNm("박도윤");
		atch.setFeeAmt("3000000");
		atch.setAtchTypeCd("04");
		atch.setAtchFileId("user01");
		atch.setOrignlFileNm("원파일명 1");
		atch.setFileExtsn("FI00003446");
		atch.setFileSize("9");
		atch.setUploadUserId("user01");
		atch.setUploadDt("20230213");
		atch.setDelYn("N");
		myCertIssueAtchService.registMyCertIssueAtch(atch);
		myCertIssueProcService.verify(NO, user("user01"), "정상 처리");
		myCertIssueProcService.receive(NO, user("user01"), "정상 처리");
		myCertIssueProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", myCertIssueService.retrieveMyCertIssue(sample()).getStatCd());
		assertEquals(3, myCertIssueProcService.retrieveHistory(NO).size());
		try {
			myCertIssueProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		MyCertIssueVO vo = sample();
		vo.setStatCd("04");
		myCertIssueService.registMyCertIssue(vo);
		assertEquals("01", myCertIssueService.retrieveMyCertIssue(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		myCertIssueService.registMyCertIssue(sample());
		myCertIssueService.modifyMyCertIssue(sample());
		myCertIssueProcService.verify(NO, user("user01"), "정상 처리");
		try {
			myCertIssueService.modifyMyCertIssue(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			myCertIssueService.removeMyCertIssue(sample());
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
		assertEquals(10, myCertIssueService.retrieveMyCertIssueList(searchVO).size());
		assertTrue(myCertIssueService.retrieveMyCertIssueListCnt(searchVO) >= 15);
		assertFalse(myCertIssueProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(myCertIssueProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		myCertIssueService.registMyCertIssue(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = myCertIssueBatchJob.exportFile("20240717", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = myCertIssueBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		myCertIssueService.registMyCertIssue(sample());
		int first = myCertIssueProcService.summarizeDaily("20240717", "T1");
		assertTrue(first >= 1);
		assertEquals(first, myCertIssueProcService.summarizeDaily("20240717", "T2"));
		assertTrue(myCertIssueBatchJob.summarize("20240717").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		MyCertIssueHistVO vo = new MyCertIssueHistVO();
		vo.setCertNo("MCI00002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("박도윤");
		vo.setFeeAmt("500000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("05");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220805102400");
		vo.setChgIp("10.20.3.53");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		myCertIssueHistService.registMyCertIssueHist(vo);
		vo.setMemberNm("수정");
		myCertIssueHistService.modifyMyCertIssueHist(vo);
		assertEquals("수정", myCertIssueHistService.retrieveMyCertIssueHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = myCertIssueHistService.retrieveMyCertIssueHistListCnt(searchVO);
		assertFalse(myCertIssueHistService.retrieveMyCertIssueHistList(searchVO).isEmpty());
		myCertIssueHistService.removeMyCertIssueHist(vo);
		assertEquals(before - 1, myCertIssueHistService.retrieveMyCertIssueHistListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		MyCertIssueAtchVO vo = new MyCertIssueAtchVO();
		vo.setCertNo("MCI00002024001");
		vo.setAtchSeq("99");
		vo.setMemberNm("박도윤");
		vo.setFeeAmt("3000000");
		vo.setAtchTypeCd("04");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00003446");
		vo.setFileSize("9");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230213");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		myCertIssueAtchService.registMyCertIssueAtch(vo);
		vo.setMemberNm("수정");
		myCertIssueAtchService.modifyMyCertIssueAtch(vo);
		assertEquals("수정", myCertIssueAtchService.retrieveMyCertIssueAtch(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = myCertIssueAtchService.retrieveMyCertIssueAtchListCnt(searchVO);
		assertFalse(myCertIssueAtchService.retrieveMyCertIssueAtchList(searchVO).isEmpty());
		myCertIssueAtchService.removeMyCertIssueAtch(vo);
		assertEquals(before - 1, myCertIssueAtchService.retrieveMyCertIssueAtchListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		MyCertIssueNotiVO vo = new MyCertIssueNotiVO();
		vo.setCertNo("MCI00002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("박도윤");
		vo.setFeeAmt("3000000");
		vo.setNotiChannelCd("02");
		vo.setNotiTypeCd("04");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20221207165900");
		vo.setReadYn("Y");
		vo.setSendResultCd("02");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		myCertIssueNotiService.registMyCertIssueNoti(vo);
		vo.setMemberNm("수정");
		myCertIssueNotiService.modifyMyCertIssueNoti(vo);
		assertEquals("수정", myCertIssueNotiService.retrieveMyCertIssueNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = myCertIssueNotiService.retrieveMyCertIssueNotiListCnt(searchVO);
		assertFalse(myCertIssueNotiService.retrieveMyCertIssueNotiList(searchVO).isEmpty());
		myCertIssueNotiService.removeMyCertIssueNoti(vo);
		assertEquals(before - 1, myCertIssueNotiService.retrieveMyCertIssueNotiListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		MyCertIssueDaySumVO vo = new MyCertIssueDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00001502");
		vo.setCertTypeCd("01");
		vo.setNewCnt("362");
		vo.setDoneCnt("439");
		vo.setCancelCnt("412");
		vo.setSumCnt("290");
		vo.setSumAmt("100000");
		vo.setBefDayCnt("494");
		vo.setBefDayAmt("500000");
		vo.setMonAccumCnt("171");
		vo.setMonAccumAmt("500000");
		vo.setJobRunNo("JO00007076");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		myCertIssueDaySumService.registMyCertIssueDaySum(vo);
		vo.setJobRunNo("수정");
		myCertIssueDaySumService.modifyMyCertIssueDaySum(vo);
		assertEquals("수정", myCertIssueDaySumService.retrieveMyCertIssueDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = myCertIssueDaySumService.retrieveMyCertIssueDaySumListCnt(searchVO);
		assertFalse(myCertIssueDaySumService.retrieveMyCertIssueDaySumList(searchVO).isEmpty());
		myCertIssueDaySumService.removeMyCertIssueDaySum(vo);
		assertEquals(before - 1, myCertIssueDaySumService.retrieveMyCertIssueDaySumListCnt(searchVO));
	}
}
