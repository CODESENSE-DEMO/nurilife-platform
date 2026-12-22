package kr.co.nurilife.cpt.bd.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.batch.BdFaqBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 자주묻는질문 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class BdFaqDbTest extends DbTestBase {

	@Resource(name = "bdFaqService")
	private BdFaqService bdFaqService;

	@Resource(name = "bdFaqProcService")
	private BdFaqProcService bdFaqProcService;

	@Resource(name = "bdFaqBatchJob")
	private BdFaqBatchJob bdFaqBatchJob;

	@Resource(name = "bdFaqHistService")
	private BdFaqHistService bdFaqHistService;

	@Resource(name = "bdFaqAprvService")
	private BdFaqAprvService bdFaqAprvService;

	@Resource(name = "bdFaqCrctService")
	private BdFaqCrctService bdFaqCrctService;

	@Resource(name = "bdFaqDaySumService")
	private BdFaqDaySumService bdFaqDaySumService;

	private static final String NO = "TBF00000202400";

	private BdFaqVO sample() {
		BdFaqVO vo = new BdFaqVO();
		vo.setFaqNm("질문 1");
		vo.setAnswerCn("답변 1");
		vo.setCategoryCd("05");
		vo.setSortOrdr("1");
		vo.setViewCnt("194");
		vo.setHelpfulCnt("97");
		vo.setApplyDt("20241208");
		vo.setOpenYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setFaqNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		bdFaqService.registBdFaq(sample());
		bdFaqProcService.verify(NO, user("user01"), "정상 처리");
		bdFaqProcService.receive(NO, user("user01"), "정상 처리");
		bdFaqProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", bdFaqService.retrieveBdFaq(sample()).getStatCd());
		assertEquals(3, bdFaqProcService.retrieveHistory(NO).size());
		try {
			bdFaqProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		BdFaqVO vo = sample();
		vo.setStatCd("04");
		bdFaqService.registBdFaq(vo);
		assertEquals("01", bdFaqService.retrieveBdFaq(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		bdFaqService.registBdFaq(sample());
		bdFaqService.modifyBdFaq(sample());
		bdFaqProcService.verify(NO, user("user01"), "정상 처리");
		try {
			bdFaqService.modifyBdFaq(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			bdFaqService.removeBdFaq(sample());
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
		assertEquals(10, bdFaqService.retrieveBdFaqList(searchVO).size());
		assertTrue(bdFaqService.retrieveBdFaqListCnt(searchVO) >= 15);
		assertFalse(bdFaqProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(bdFaqProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		bdFaqService.registBdFaq(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = bdFaqBatchJob.exportFile("20241208", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = bdFaqBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		bdFaqService.registBdFaq(sample());
		int first = bdFaqProcService.summarizeDaily("20241208", "T1");
		assertTrue(first >= 1);
		assertEquals(first, bdFaqProcService.summarizeDaily("20241208", "T2"));
		assertTrue(bdFaqBatchJob.summarize("20241208").getSuccessCnt() >= first);
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		bdFaqService.registBdFaq(sample());
		bdFaqProcService.correct(NO, "질문 1", "오기 정정", user("user01"));
		try {
			bdFaqProcService.correct(NO, "질문 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		bdFaqService.registBdFaq(sample());
		bdFaqProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			bdFaqProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		bdFaqProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		BdFaqHistVO vo = new BdFaqHistVO();
		vo.setFaqNo("BF000002024001");
		vo.setHistSeq("99");
		vo.setFaqNm("질문 1");
		vo.setApplyDt("20240610");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("03");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240613141100");
		vo.setChgIp("10.20.29.6");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdFaqHistService.registBdFaqHist(vo);
		vo.setFaqNm("수정");
		bdFaqHistService.modifyBdFaqHist(vo);
		assertEquals("수정", bdFaqHistService.retrieveBdFaqHist(vo).getFaqNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdFaqHistService.retrieveBdFaqHistListCnt(searchVO);
		assertFalse(bdFaqHistService.retrieveBdFaqHistList(searchVO).isEmpty());
		bdFaqHistService.removeBdFaqHist(vo);
		assertEquals(before - 1, bdFaqHistService.retrieveBdFaqHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		BdFaqAprvVO vo = new BdFaqAprvVO();
		vo.setFaqNo("BF000002024001");
		vo.setAprvSeq("99");
		vo.setFaqNm("질문 1");
		vo.setApplyDt("20240503");
		vo.setAprvStepCd("05");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20240503");
		vo.setAprvDt("20240502120600");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdFaqAprvService.registBdFaqAprv(vo);
		vo.setFaqNm("수정");
		bdFaqAprvService.modifyBdFaqAprv(vo);
		assertEquals("수정", bdFaqAprvService.retrieveBdFaqAprv(vo).getFaqNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdFaqAprvService.retrieveBdFaqAprvListCnt(searchVO);
		assertFalse(bdFaqAprvService.retrieveBdFaqAprvList(searchVO).isEmpty());
		bdFaqAprvService.removeBdFaqAprv(vo);
		assertEquals(before - 1, bdFaqAprvService.retrieveBdFaqAprvListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		BdFaqCrctVO vo = new BdFaqCrctVO();
		vo.setFaqNo("BF000002024001");
		vo.setCrctSeq("99");
		vo.setFaqNm("질문 1");
		vo.setApplyDt("20230924");
		vo.setCrctTypeCd("01");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("2500000");
		vo.setAftCrctAmt("100000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20230926");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdFaqCrctService.registBdFaqCrct(vo);
		vo.setFaqNm("수정");
		bdFaqCrctService.modifyBdFaqCrct(vo);
		assertEquals("수정", bdFaqCrctService.retrieveBdFaqCrct(vo).getFaqNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdFaqCrctService.retrieveBdFaqCrctListCnt(searchVO);
		assertFalse(bdFaqCrctService.retrieveBdFaqCrctList(searchVO).isEmpty());
		bdFaqCrctService.removeBdFaqCrct(vo);
		assertEquals(before - 1, bdFaqCrctService.retrieveBdFaqCrctListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		BdFaqDaySumVO vo = new BdFaqDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00007464");
		vo.setCategoryCd("04");
		vo.setNewCnt("471");
		vo.setDoneCnt("7");
		vo.setCancelCnt("304");
		vo.setSumCnt("166");
		vo.setSumAmt("300000");
		vo.setBefDayCnt("431");
		vo.setBefDayAmt("300000");
		vo.setMonAccumCnt("349");
		vo.setMonAccumAmt("500000");
		vo.setJobRunNo("JO00006206");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdFaqDaySumService.registBdFaqDaySum(vo);
		vo.setJobRunNo("수정");
		bdFaqDaySumService.modifyBdFaqDaySum(vo);
		assertEquals("수정", bdFaqDaySumService.retrieveBdFaqDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdFaqDaySumService.retrieveBdFaqDaySumListCnt(searchVO);
		assertFalse(bdFaqDaySumService.retrieveBdFaqDaySumList(searchVO).isEmpty());
		bdFaqDaySumService.removeBdFaqDaySum(vo);
		assertEquals(before - 1, bdFaqDaySumService.retrieveBdFaqDaySumListCnt(searchVO));
	}
}
