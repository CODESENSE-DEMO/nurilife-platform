package kr.co.nurilife.ccs.cb.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.batch.CbOutCallBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 아웃바운드콜 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CbOutCallDbTest extends DbTestBase {

	@Resource(name = "cbOutCallService")
	private CbOutCallService cbOutCallService;

	@Resource(name = "cbOutCallProcService")
	private CbOutCallProcService cbOutCallProcService;

	@Resource(name = "cbOutCallBatchJob")
	private CbOutCallBatchJob cbOutCallBatchJob;

	@Resource(name = "cbOutCallHistService")
	private CbOutCallHistService cbOutCallHistService;

	@Resource(name = "cbOutCallTrgtService")
	private CbOutCallTrgtService cbOutCallTrgtService;

	@Resource(name = "cbOutCallDaySumService")
	private CbOutCallDaySumService cbOutCallDaySumService;

	@Resource(name = "cbOutCallErrService")
	private CbOutCallErrService cbOutCallErrService;

	private static final String NO = "TCOC00002024001";

	private CbOutCallVO sample() {
		CbOutCallVO vo = new CbOutCallVO();
		vo.setCallDt("20230406");
		vo.setCampNo("CA00007501");
		vo.setCustNo("CU00002238");
		vo.setCustNm("김민준");
		vo.setTelNo("010-4476-8407");
		vo.setTryCnt("470");
		vo.setTalkSec("14");
		vo.setResultCd("05");
		vo.setNextCallDt("20230407");
		vo.setDncYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setOutCallNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		cbOutCallService.insertCbOutCall(sample());
		cbOutCallProcService.allocate(NO, user("user01"), "정상 처리");
		cbOutCallProcService.begin(NO, user("user01"), "정상 처리");
		cbOutCallProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", cbOutCallService.selectCbOutCall(sample()).getStatCd());
		assertEquals(3, cbOutCallProcService.retrieveHistory(NO).size());
		try {
			cbOutCallProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CbOutCallVO vo = sample();
		vo.setStatCd("04");
		cbOutCallService.insertCbOutCall(vo);
		assertEquals("01", cbOutCallService.selectCbOutCall(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		cbOutCallService.insertCbOutCall(sample());
		cbOutCallService.updateCbOutCall(sample());
		cbOutCallProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			cbOutCallService.updateCbOutCall(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			cbOutCallService.deleteCbOutCall(sample());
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
		assertEquals(10, cbOutCallService.selectCbOutCallList(searchVO).size());
		assertTrue(cbOutCallService.selectCbOutCallListTotCnt(searchVO) >= 15);
		assertFalse(cbOutCallProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(cbOutCallProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		cbOutCallService.insertCbOutCall(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = cbOutCallBatchJob.exportFile("20230406", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = cbOutCallBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		cbOutCallService.insertCbOutCall(sample());
		int first = cbOutCallProcService.summarizeDaily("20230406", "T1");
		assertTrue(first >= 1);
		assertEquals(first, cbOutCallProcService.summarizeDaily("20230406", "T2"));
		assertTrue(cbOutCallBatchJob.summarize("20230406").getSuccessCnt() >= first);
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		cbOutCallService.insertCbOutCall(sample());
		BatchResult result = cbOutCallBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", cbOutCallService.selectCbOutCall(sample()).getStatCd());
		assertEquals(result.getFailCnt(), cbOutCallProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CbOutCallHistVO vo = new CbOutCallHistVO();
		vo.setOutCallNo("COC00002024001");
		vo.setHistSeq("99");
		vo.setCustNm("김민준");
		vo.setCallDt("20230519");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("05");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230510162000");
		vo.setChgIp("10.20.25.111");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbOutCallHistService.insertCbOutCallHist(vo);
		vo.setCustNm("수정");
		cbOutCallHistService.updateCbOutCallHist(vo);
		assertEquals("수정", cbOutCallHistService.selectCbOutCallHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbOutCallHistService.selectCbOutCallHistListTotCnt(searchVO);
		assertFalse(cbOutCallHistService.selectCbOutCallHistList(searchVO).isEmpty());
		cbOutCallHistService.deleteCbOutCallHist(vo);
		assertEquals(before - 1, cbOutCallHistService.selectCbOutCallHistListTotCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		CbOutCallTrgtVO vo = new CbOutCallTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("01");
		vo.setTrgtNo("TR00008244");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("1000000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20230623");
		vo.setProcResultCd("04");
		vo.setRetryCnt("131");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbOutCallTrgtService.insertCbOutCallTrgt(vo);
		vo.setTrgtNo("수정");
		cbOutCallTrgtService.updateCbOutCallTrgt(vo);
		assertEquals("수정", cbOutCallTrgtService.selectCbOutCallTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbOutCallTrgtService.selectCbOutCallTrgtListTotCnt(searchVO);
		assertFalse(cbOutCallTrgtService.selectCbOutCallTrgtList(searchVO).isEmpty());
		cbOutCallTrgtService.deleteCbOutCallTrgt(vo);
		assertEquals(before - 1, cbOutCallTrgtService.selectCbOutCallTrgtListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		CbOutCallDaySumVO vo = new CbOutCallDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00009385");
		vo.setResultCd("03");
		vo.setNewCnt("139");
		vo.setDoneCnt("5");
		vo.setCancelCnt("152");
		vo.setSumCnt("365");
		vo.setSumAmt("3000000");
		vo.setBefDayCnt("395");
		vo.setBefDayAmt("3000000");
		vo.setMonAccumCnt("283");
		vo.setMonAccumAmt("300000");
		vo.setJobRunNo("JO00005523");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbOutCallDaySumService.insertCbOutCallDaySum(vo);
		vo.setJobRunNo("수정");
		cbOutCallDaySumService.updateCbOutCallDaySum(vo);
		assertEquals("수정", cbOutCallDaySumService.selectCbOutCallDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbOutCallDaySumService.selectCbOutCallDaySumListTotCnt(searchVO);
		assertFalse(cbOutCallDaySumService.selectCbOutCallDaySumList(searchVO).isEmpty());
		cbOutCallDaySumService.deleteCbOutCallDaySum(vo);
		assertEquals(before - 1, cbOutCallDaySumService.selectCbOutCallDaySumListTotCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		CbOutCallErrVO vo = new CbOutCallErrVO();
		vo.setOutCallNo("COC00002024001");
		vo.setErrSeq("99");
		vo.setCustNm("박도윤");
		vo.setCallDt("20241123");
		vo.setErrCd("ER00007519");
		vo.setErrStepCd("03");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20241128141200");
		vo.setRetryCnt("154");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20241123");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbOutCallErrService.insertCbOutCallErr(vo);
		vo.setCustNm("수정");
		cbOutCallErrService.updateCbOutCallErr(vo);
		assertEquals("수정", cbOutCallErrService.selectCbOutCallErr(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbOutCallErrService.selectCbOutCallErrListTotCnt(searchVO);
		assertFalse(cbOutCallErrService.selectCbOutCallErrList(searchVO).isEmpty());
		cbOutCallErrService.deleteCbOutCallErr(vo);
		assertEquals(before - 1, cbOutCallErrService.selectCbOutCallErrListTotCnt(searchVO));
	}
}
