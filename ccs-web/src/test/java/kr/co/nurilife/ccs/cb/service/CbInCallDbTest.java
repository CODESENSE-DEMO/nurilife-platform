package kr.co.nurilife.ccs.cb.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.batch.CbInCallBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 인바운드콜 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CbInCallDbTest extends DbTestBase {

	@Resource(name = "cbInCallService")
	private CbInCallService cbInCallService;

	@Resource(name = "cbInCallProcService")
	private CbInCallProcService cbInCallProcService;

	@Resource(name = "cbInCallBatchJob")
	private CbInCallBatchJob cbInCallBatchJob;

	@Resource(name = "cbInCallHistService")
	private CbInCallHistService cbInCallHistService;

	@Resource(name = "cbInCallDtlService")
	private CbInCallDtlService cbInCallDtlService;

	@Resource(name = "cbInCallDaySumService")
	private CbInCallDaySumService cbInCallDaySumService;

	@Resource(name = "cbInCallErrService")
	private CbInCallErrService cbInCallErrService;

	private static final String NO = "TCIC00002024001";

	private CbInCallVO sample() {
		CbInCallVO vo = new CbInCallVO();
		vo.setCallDt("20230720");
		vo.setCallTm("100753");
		vo.setCallerTelNo("010-9980-8487");
		vo.setCustNo("CU00007449");
		vo.setCustNm("이서연");
		vo.setIvrMenuCd("04");
		vo.setWaitSec("25");
		vo.setTalkSec("17");
		vo.setAgentId("user01");
		vo.setAbandonYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setCallNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		cbInCallService.insertCbInCall(sample());
		cbInCallProcService.allocate(NO, user("user01"), "정상 처리");
		cbInCallProcService.begin(NO, user("user01"), "정상 처리");
		cbInCallProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", cbInCallService.selectCbInCall(sample()).getStatCd());
		assertEquals(3, cbInCallProcService.retrieveHistory(NO).size());
		try {
			cbInCallProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CbInCallVO vo = sample();
		vo.setStatCd("04");
		cbInCallService.insertCbInCall(vo);
		assertEquals("01", cbInCallService.selectCbInCall(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		cbInCallService.insertCbInCall(sample());
		cbInCallService.updateCbInCall(sample());
		cbInCallProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			cbInCallService.updateCbInCall(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			cbInCallService.deleteCbInCall(sample());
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
		assertEquals(10, cbInCallService.selectCbInCallList(searchVO).size());
		assertTrue(cbInCallService.selectCbInCallListTotCnt(searchVO) >= 15);
		assertFalse(cbInCallProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(cbInCallProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		cbInCallService.insertCbInCall(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = cbInCallBatchJob.exportFile("20230720", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = cbInCallBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		cbInCallService.insertCbInCall(sample());
		int first = cbInCallProcService.summarizeDaily("20230720", "T1");
		assertTrue(first >= 1);
		assertEquals(first, cbInCallProcService.summarizeDaily("20230720", "T2"));
		assertTrue(cbInCallBatchJob.summarize("20230720").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CbInCallHistVO vo = new CbInCallHistVO();
		vo.setCallNo("CIC00002024001");
		vo.setHistSeq("99");
		vo.setCustNm("이서연");
		vo.setCallDt("20230213");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("01");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230214145000");
		vo.setChgIp("10.20.5.244");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbInCallHistService.insertCbInCallHist(vo);
		vo.setCustNm("수정");
		cbInCallHistService.updateCbInCallHist(vo);
		assertEquals("수정", cbInCallHistService.selectCbInCallHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbInCallHistService.selectCbInCallHistListTotCnt(searchVO);
		assertFalse(cbInCallHistService.selectCbInCallHistList(searchVO).isEmpty());
		cbInCallHistService.deleteCbInCallHist(vo);
		assertEquals(before - 1, cbInCallHistService.selectCbInCallHistListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		CbInCallDtlVO vo = new CbInCallDtlVO();
		vo.setCallNo("CIC00002024001");
		vo.setDtlSeq("99");
		vo.setCustNm("최지우");
		vo.setCallDt("20230506");
		vo.setItemCd("IT00004776");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("02");
		vo.setItemQty("441");
		vo.setUnitAmt("300000");
		vo.setDtlAmt("100000");
		vo.setMgmtNo("MG00009960");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbInCallDtlService.insertCbInCallDtl(vo);
		vo.setCustNm("수정");
		cbInCallDtlService.updateCbInCallDtl(vo);
		assertEquals("수정", cbInCallDtlService.selectCbInCallDtl(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbInCallDtlService.selectCbInCallDtlListTotCnt(searchVO);
		assertFalse(cbInCallDtlService.selectCbInCallDtlList(searchVO).isEmpty());
		cbInCallDtlService.deleteCbInCallDtl(vo);
		assertEquals(before - 1, cbInCallDtlService.selectCbInCallDtlListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		CbInCallDaySumVO vo = new CbInCallDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00006820");
		vo.setIvrMenuCd("05");
		vo.setNewCnt("493");
		vo.setDoneCnt("228");
		vo.setCancelCnt("348");
		vo.setSumCnt("390");
		vo.setSumAmt("2500000");
		vo.setBefDayCnt("316");
		vo.setBefDayAmt("3000000");
		vo.setMonAccumCnt("18");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00007469");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbInCallDaySumService.insertCbInCallDaySum(vo);
		vo.setJobRunNo("수정");
		cbInCallDaySumService.updateCbInCallDaySum(vo);
		assertEquals("수정", cbInCallDaySumService.selectCbInCallDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbInCallDaySumService.selectCbInCallDaySumListTotCnt(searchVO);
		assertFalse(cbInCallDaySumService.selectCbInCallDaySumList(searchVO).isEmpty());
		cbInCallDaySumService.deleteCbInCallDaySum(vo);
		assertEquals(before - 1, cbInCallDaySumService.selectCbInCallDaySumListTotCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		CbInCallErrVO vo = new CbInCallErrVO();
		vo.setCallNo("CIC00002024001");
		vo.setErrSeq("99");
		vo.setCustNm("최지우");
		vo.setCallDt("20221005");
		vo.setErrCd("ER00007226");
		vo.setErrStepCd("03");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20221010141200");
		vo.setRetryCnt("255");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20221019");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbInCallErrService.insertCbInCallErr(vo);
		vo.setCustNm("수정");
		cbInCallErrService.updateCbInCallErr(vo);
		assertEquals("수정", cbInCallErrService.selectCbInCallErr(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbInCallErrService.selectCbInCallErrListTotCnt(searchVO);
		assertFalse(cbInCallErrService.selectCbInCallErrList(searchVO).isEmpty());
		cbInCallErrService.deleteCbInCallErr(vo);
		assertEquals(before - 1, cbInCallErrService.selectCbInCallErrListTotCnt(searchVO));
	}
}
