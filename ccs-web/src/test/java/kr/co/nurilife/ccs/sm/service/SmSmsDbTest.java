package kr.co.nurilife.ccs.sm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.batch.SmSmsBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 문자발송 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class SmSmsDbTest extends DbTestBase {

	@Resource(name = "smSmsService")
	private SmSmsService smSmsService;

	@Resource(name = "smSmsProcService")
	private SmSmsProcService smSmsProcService;

	@Resource(name = "smSmsBatchJob")
	private SmSmsBatchJob smSmsBatchJob;

	@Resource(name = "smSmsHistService")
	private SmSmsHistService smSmsHistService;

	@Resource(name = "smSmsTrgtService")
	private SmSmsTrgtService smSmsTrgtService;

	@Resource(name = "smSmsErrService")
	private SmSmsErrService smSmsErrService;

	@Resource(name = "smSmsDaySumService")
	private SmSmsDaySumService smSmsDaySumService;

	private static final String NO = "TSS000002024001";

	private SmSmsVO sample() {
		SmSmsVO vo = new SmSmsVO();
		vo.setSendDt("20220211");
		vo.setSendTm("163526");
		vo.setRecvTelNo("010-7028-8990");
		vo.setCustNm("최지우");
		vo.setTemplateCd("TE00005531");
		vo.setMsgCn("메시지내용 1");
		vo.setMsgTypeCd("04");
		vo.setUnitAmt("300000");
		vo.setResultCd("04");
		vo.setAdYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setSmsNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		smSmsService.insertSmSms(sample());
		smSmsProcService.allocate(NO, user("user01"), "정상 처리");
		smSmsProcService.begin(NO, user("user01"), "정상 처리");
		smSmsProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", smSmsService.selectSmSms(sample()).getStatCd());
		assertEquals(3, smSmsProcService.retrieveHistory(NO).size());
		try {
			smSmsProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		SmSmsVO vo = sample();
		vo.setStatCd("04");
		smSmsService.insertSmSms(vo);
		assertEquals("01", smSmsService.selectSmSms(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		smSmsService.insertSmSms(sample());
		smSmsService.updateSmSms(sample());
		smSmsProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			smSmsService.updateSmSms(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			smSmsService.deleteSmSms(sample());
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
		assertEquals(10, smSmsService.selectSmSmsList(searchVO).size());
		assertTrue(smSmsService.selectSmSmsListTotCnt(searchVO) >= 15);
		assertFalse(smSmsProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(smSmsProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		smSmsService.insertSmSms(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = smSmsBatchJob.exportFile("20220211", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = smSmsBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		smSmsService.insertSmSms(sample());
		int first = smSmsProcService.summarizeDaily("20220211", "T1");
		assertTrue(first >= 1);
		assertEquals(first, smSmsProcService.summarizeDaily("20220211", "T2"));
		assertTrue(smSmsBatchJob.summarize("20220211").getSuccessCnt() >= first);
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		smSmsService.insertSmSms(sample());
		BatchResult result = smSmsBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", smSmsService.selectSmSms(sample()).getStatCd());
		assertEquals(result.getFailCnt(), smSmsProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		SmSmsHistVO vo = new SmSmsHistVO();
		vo.setSmsNo("SS000002024001");
		vo.setHistSeq("99");
		vo.setCustNm("김민준");
		vo.setUnitAmt("3000000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("04");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240902122200");
		vo.setChgIp("10.20.28.52");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smSmsHistService.insertSmSmsHist(vo);
		vo.setCustNm("수정");
		smSmsHistService.updateSmSmsHist(vo);
		assertEquals("수정", smSmsHistService.selectSmSmsHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smSmsHistService.selectSmSmsHistListTotCnt(searchVO);
		assertFalse(smSmsHistService.selectSmSmsHistList(searchVO).isEmpty());
		smSmsHistService.deleteSmSmsHist(vo);
		assertEquals(before - 1, smSmsHistService.selectSmSmsHistListTotCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		SmSmsTrgtVO vo = new SmSmsTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("04");
		vo.setTrgtNo("TR00007706");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("3000000");
		vo.setProcYn("N");
		vo.setTrgtProcDt("20240510");
		vo.setProcResultCd("05");
		vo.setRetryCnt("390");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smSmsTrgtService.insertSmSmsTrgt(vo);
		vo.setTrgtNo("수정");
		smSmsTrgtService.updateSmSmsTrgt(vo);
		assertEquals("수정", smSmsTrgtService.selectSmSmsTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smSmsTrgtService.selectSmSmsTrgtListTotCnt(searchVO);
		assertFalse(smSmsTrgtService.selectSmSmsTrgtList(searchVO).isEmpty());
		smSmsTrgtService.deleteSmSmsTrgt(vo);
		assertEquals(before - 1, smSmsTrgtService.selectSmSmsTrgtListTotCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		SmSmsErrVO vo = new SmSmsErrVO();
		vo.setSmsNo("SS000002024001");
		vo.setErrSeq("99");
		vo.setCustNm("최지우");
		vo.setUnitAmt("500000");
		vo.setErrCd("ER00009523");
		vo.setErrStepCd("01");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230113141400");
		vo.setRetryCnt("405");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230106");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smSmsErrService.insertSmSmsErr(vo);
		vo.setCustNm("수정");
		smSmsErrService.updateSmSmsErr(vo);
		assertEquals("수정", smSmsErrService.selectSmSmsErr(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smSmsErrService.selectSmSmsErrListTotCnt(searchVO);
		assertFalse(smSmsErrService.selectSmSmsErrList(searchVO).isEmpty());
		smSmsErrService.deleteSmSmsErr(vo);
		assertEquals(before - 1, smSmsErrService.selectSmSmsErrListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		SmSmsDaySumVO vo = new SmSmsDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00006286");
		vo.setMsgTypeCd("02");
		vo.setNewCnt("156");
		vo.setDoneCnt("400");
		vo.setCancelCnt("121");
		vo.setSumCnt("275");
		vo.setSumAmt("2500000");
		vo.setBefDayCnt("433");
		vo.setBefDayAmt("1000000");
		vo.setMonAccumCnt("4");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00007889");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smSmsDaySumService.insertSmSmsDaySum(vo);
		vo.setJobRunNo("수정");
		smSmsDaySumService.updateSmSmsDaySum(vo);
		assertEquals("수정", smSmsDaySumService.selectSmSmsDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smSmsDaySumService.selectSmSmsDaySumListTotCnt(searchVO);
		assertFalse(smSmsDaySumService.selectSmSmsDaySumList(searchVO).isEmpty());
		smSmsDaySumService.deleteSmSmsDaySum(vo);
		assertEquals(before - 1, smSmsDaySumService.selectSmSmsDaySumListTotCnt(searchVO));
	}
}
