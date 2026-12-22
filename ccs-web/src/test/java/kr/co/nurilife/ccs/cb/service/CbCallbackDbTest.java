package kr.co.nurilife.ccs.cb.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.batch.CbCallbackBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 콜백 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CbCallbackDbTest extends DbTestBase {

	@Resource(name = "cbCallbackService")
	private CbCallbackService cbCallbackService;

	@Resource(name = "cbCallbackProcService")
	private CbCallbackProcService cbCallbackProcService;

	@Resource(name = "cbCallbackBatchJob")
	private CbCallbackBatchJob cbCallbackBatchJob;

	@Resource(name = "cbCallbackHistService")
	private CbCallbackHistService cbCallbackHistService;

	@Resource(name = "cbCallbackNotiService")
	private CbCallbackNotiService cbCallbackNotiService;

	@Resource(name = "cbCallbackTrgtService")
	private CbCallbackTrgtService cbCallbackTrgtService;

	@Resource(name = "cbCallbackDaySumService")
	private CbCallbackDaySumService cbCallbackDaySumService;

	private static final String NO = "TCC00000202400";

	private CbCallbackVO sample() {
		CbCallbackVO vo = new CbCallbackVO();
		vo.setReqDt("20230713");
		vo.setReqTm("1326");
		vo.setCustNm("박도윤");
		vo.setTelNo("010-8431-3001");
		vo.setHopeDt("20230718");
		vo.setHopeTm("0955");
		vo.setReasonCd("01");
		vo.setTryCnt("37");
		vo.setAgentId("user01");
		vo.setPriorityCd("4");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setCallbackNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		cbCallbackService.insertCbCallback(sample());
		cbCallbackProcService.allocate(NO, user("user01"), "정상 처리");
		cbCallbackProcService.begin(NO, user("user01"), "정상 처리");
		cbCallbackProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", cbCallbackService.selectCbCallback(sample()).getStatCd());
		assertEquals(3, cbCallbackProcService.retrieveHistory(NO).size());
		try {
			cbCallbackProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CbCallbackVO vo = sample();
		vo.setStatCd("04");
		cbCallbackService.insertCbCallback(vo);
		assertEquals("01", cbCallbackService.selectCbCallback(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		cbCallbackService.insertCbCallback(sample());
		cbCallbackService.updateCbCallback(sample());
		cbCallbackProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			cbCallbackService.updateCbCallback(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			cbCallbackService.deleteCbCallback(sample());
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
		assertEquals(10, cbCallbackService.selectCbCallbackList(searchVO).size());
		assertTrue(cbCallbackService.selectCbCallbackListTotCnt(searchVO) >= 15);
		assertFalse(cbCallbackProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(cbCallbackProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		cbCallbackService.insertCbCallback(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = cbCallbackBatchJob.exportFile("20230713", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = cbCallbackBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		cbCallbackService.insertCbCallback(sample());
		int first = cbCallbackProcService.summarizeDaily("20230713", "T1");
		assertTrue(first >= 1);
		assertEquals(first, cbCallbackProcService.summarizeDaily("20230713", "T2"));
		assertTrue(cbCallbackBatchJob.summarize("20230713").getSuccessCnt() >= first);
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		cbCallbackService.insertCbCallback(sample());
		BatchResult result = cbCallbackBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", cbCallbackService.selectCbCallback(sample()).getStatCd());
		assertEquals(result.getFailCnt(), cbCallbackProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CbCallbackHistVO vo = new CbCallbackHistVO();
		vo.setCallbackNo("CC000002024001");
		vo.setHistSeq("99");
		vo.setCustNm("이서연");
		vo.setReqDt("20241121");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("02");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20241105180700");
		vo.setChgIp("10.20.28.45");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbCallbackHistService.insertCbCallbackHist(vo);
		vo.setCustNm("수정");
		cbCallbackHistService.updateCbCallbackHist(vo);
		assertEquals("수정", cbCallbackHistService.selectCbCallbackHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbCallbackHistService.selectCbCallbackHistListTotCnt(searchVO);
		assertFalse(cbCallbackHistService.selectCbCallbackHistList(searchVO).isEmpty());
		cbCallbackHistService.deleteCbCallbackHist(vo);
		assertEquals(before - 1, cbCallbackHistService.selectCbCallbackHistListTotCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		CbCallbackNotiVO vo = new CbCallbackNotiVO();
		vo.setCallbackNo("CC000002024001");
		vo.setNotiSeq("99");
		vo.setCustNm("김민준");
		vo.setReqDt("20230504");
		vo.setNotiChannelCd("02");
		vo.setNotiTypeCd("02");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20230518135500");
		vo.setReadYn("Y");
		vo.setSendResultCd("05");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbCallbackNotiService.insertCbCallbackNoti(vo);
		vo.setCustNm("수정");
		cbCallbackNotiService.updateCbCallbackNoti(vo);
		assertEquals("수정", cbCallbackNotiService.selectCbCallbackNoti(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbCallbackNotiService.selectCbCallbackNotiListTotCnt(searchVO);
		assertFalse(cbCallbackNotiService.selectCbCallbackNotiList(searchVO).isEmpty());
		cbCallbackNotiService.deleteCbCallbackNoti(vo);
		assertEquals(before - 1, cbCallbackNotiService.selectCbCallbackNotiListTotCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		CbCallbackTrgtVO vo = new CbCallbackTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("01");
		vo.setTrgtNo("TR00000796");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("300000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20240424");
		vo.setProcResultCd("05");
		vo.setRetryCnt("246");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbCallbackTrgtService.insertCbCallbackTrgt(vo);
		vo.setTrgtNo("수정");
		cbCallbackTrgtService.updateCbCallbackTrgt(vo);
		assertEquals("수정", cbCallbackTrgtService.selectCbCallbackTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbCallbackTrgtService.selectCbCallbackTrgtListTotCnt(searchVO);
		assertFalse(cbCallbackTrgtService.selectCbCallbackTrgtList(searchVO).isEmpty());
		cbCallbackTrgtService.deleteCbCallbackTrgt(vo);
		assertEquals(before - 1, cbCallbackTrgtService.selectCbCallbackTrgtListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		CbCallbackDaySumVO vo = new CbCallbackDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00002124");
		vo.setReasonCd("03");
		vo.setNewCnt("472");
		vo.setDoneCnt("67");
		vo.setCancelCnt("398");
		vo.setSumCnt("497");
		vo.setSumAmt("300000");
		vo.setBefDayCnt("289");
		vo.setBefDayAmt("300000");
		vo.setMonAccumCnt("210");
		vo.setMonAccumAmt("300000");
		vo.setJobRunNo("JO00008330");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbCallbackDaySumService.insertCbCallbackDaySum(vo);
		vo.setJobRunNo("수정");
		cbCallbackDaySumService.updateCbCallbackDaySum(vo);
		assertEquals("수정", cbCallbackDaySumService.selectCbCallbackDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbCallbackDaySumService.selectCbCallbackDaySumListTotCnt(searchVO);
		assertFalse(cbCallbackDaySumService.selectCbCallbackDaySumList(searchVO).isEmpty());
		cbCallbackDaySumService.deleteCbCallbackDaySum(vo);
		assertEquals(before - 1, cbCallbackDaySumService.selectCbCallbackDaySumListTotCnt(searchVO));
	}
}
