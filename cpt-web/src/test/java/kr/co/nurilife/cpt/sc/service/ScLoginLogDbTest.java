package kr.co.nurilife.cpt.sc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.batch.ScLoginLogBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 로그인기록 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class ScLoginLogDbTest extends DbTestBase {

	@Resource(name = "scLoginLogService")
	private ScLoginLogService scLoginLogService;

	@Resource(name = "scLoginLogProcService")
	private ScLoginLogProcService scLoginLogProcService;

	@Resource(name = "scLoginLogBatchJob")
	private ScLoginLogBatchJob scLoginLogBatchJob;

	@Resource(name = "scLoginLogHistService")
	private ScLoginLogHistService scLoginLogHistService;

	@Resource(name = "scLoginLogErrService")
	private ScLoginLogErrService scLoginLogErrService;

	@Resource(name = "scLoginLogTrgtService")
	private ScLoginLogTrgtService scLoginLogTrgtService;

	@Resource(name = "scLoginLogDaySumService")
	private ScLoginLogDaySumService scLoginLogDaySumService;

	private static final String NO = "TSLL00002024001";

	private ScLoginLogVO sample() {
		ScLoginLogVO vo = new ScLoginLogVO();
		vo.setMemberNo("MM000002024001");
		vo.setLoginId("user01");
		vo.setMemberNm("최지우");
		vo.setLoginDt("20220813");
		vo.setLoginTm("165420");
		vo.setLoginIp("10.20.21.228");
		vo.setAuthTypeCd("01");
		vo.setFailCnt("150");
		vo.setSuccessYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setLoginLogNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		scLoginLogService.registScLoginLog(sample());
		scLoginLogProcService.verify(NO, user("user01"), "정상 처리");
		scLoginLogProcService.receive(NO, user("user01"), "정상 처리");
		scLoginLogProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", scLoginLogService.retrieveScLoginLog(sample()).getStatCd());
		assertEquals(3, scLoginLogProcService.retrieveHistory(NO).size());
		try {
			scLoginLogProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		ScLoginLogVO vo = sample();
		vo.setStatCd("04");
		scLoginLogService.registScLoginLog(vo);
		assertEquals("01", scLoginLogService.retrieveScLoginLog(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		scLoginLogService.registScLoginLog(sample());
		scLoginLogService.modifyScLoginLog(sample());
		scLoginLogProcService.verify(NO, user("user01"), "정상 처리");
		try {
			scLoginLogService.modifyScLoginLog(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			scLoginLogService.removeScLoginLog(sample());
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
		assertEquals(10, scLoginLogService.retrieveScLoginLogList(searchVO).size());
		assertTrue(scLoginLogService.retrieveScLoginLogListCnt(searchVO) >= 15);
		assertFalse(scLoginLogProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(scLoginLogProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		scLoginLogService.registScLoginLog(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = scLoginLogBatchJob.exportFile("20220813", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = scLoginLogBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		scLoginLogService.registScLoginLog(sample());
		int first = scLoginLogProcService.summarizeDaily("20220813", "T1");
		assertTrue(first >= 1);
		assertEquals(first, scLoginLogProcService.summarizeDaily("20220813", "T2"));
		assertTrue(scLoginLogBatchJob.summarize("20220813").getSuccessCnt() >= first);
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		scLoginLogService.registScLoginLog(sample());
		BatchResult result = scLoginLogBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", scLoginLogService.retrieveScLoginLog(sample()).getStatCd());
		assertEquals(result.getFailCnt(), scLoginLogProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		ScLoginLogHistVO vo = new ScLoginLogHistVO();
		vo.setLoginLogNo("SLL00002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("이서연");
		vo.setLoginDt("20230123");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("02");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230109145800");
		vo.setChgIp("10.20.29.146");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scLoginLogHistService.registScLoginLogHist(vo);
		vo.setMemberNm("수정");
		scLoginLogHistService.modifyScLoginLogHist(vo);
		assertEquals("수정", scLoginLogHistService.retrieveScLoginLogHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scLoginLogHistService.retrieveScLoginLogHistListCnt(searchVO);
		assertFalse(scLoginLogHistService.retrieveScLoginLogHistList(searchVO).isEmpty());
		scLoginLogHistService.removeScLoginLogHist(vo);
		assertEquals(before - 1, scLoginLogHistService.retrieveScLoginLogHistListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		ScLoginLogErrVO vo = new ScLoginLogErrVO();
		vo.setLoginLogNo("SLL00002024001");
		vo.setErrSeq("99");
		vo.setMemberNm("박도윤");
		vo.setLoginDt("20230823");
		vo.setErrCd("ER00005958");
		vo.setErrStepCd("04");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230811174200");
		vo.setRetryCnt("485");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230825");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scLoginLogErrService.registScLoginLogErr(vo);
		vo.setMemberNm("수정");
		scLoginLogErrService.modifyScLoginLogErr(vo);
		assertEquals("수정", scLoginLogErrService.retrieveScLoginLogErr(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scLoginLogErrService.retrieveScLoginLogErrListCnt(searchVO);
		assertFalse(scLoginLogErrService.retrieveScLoginLogErrList(searchVO).isEmpty());
		scLoginLogErrService.removeScLoginLogErr(vo);
		assertEquals(before - 1, scLoginLogErrService.retrieveScLoginLogErrListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		ScLoginLogTrgtVO vo = new ScLoginLogTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("03");
		vo.setTrgtNo("TR00009001");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("2500000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20240123");
		vo.setProcResultCd("05");
		vo.setRetryCnt("316");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scLoginLogTrgtService.registScLoginLogTrgt(vo);
		vo.setTrgtNo("수정");
		scLoginLogTrgtService.modifyScLoginLogTrgt(vo);
		assertEquals("수정", scLoginLogTrgtService.retrieveScLoginLogTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scLoginLogTrgtService.retrieveScLoginLogTrgtListCnt(searchVO);
		assertFalse(scLoginLogTrgtService.retrieveScLoginLogTrgtList(searchVO).isEmpty());
		scLoginLogTrgtService.removeScLoginLogTrgt(vo);
		assertEquals(before - 1, scLoginLogTrgtService.retrieveScLoginLogTrgtListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		ScLoginLogDaySumVO vo = new ScLoginLogDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00000098");
		vo.setAuthTypeCd("04");
		vo.setNewCnt("363");
		vo.setDoneCnt("408");
		vo.setCancelCnt("343");
		vo.setSumCnt("160");
		vo.setSumAmt("500000");
		vo.setBefDayCnt("140");
		vo.setBefDayAmt("100000");
		vo.setMonAccumCnt("490");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00006258");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scLoginLogDaySumService.registScLoginLogDaySum(vo);
		vo.setJobRunNo("수정");
		scLoginLogDaySumService.modifyScLoginLogDaySum(vo);
		assertEquals("수정", scLoginLogDaySumService.retrieveScLoginLogDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scLoginLogDaySumService.retrieveScLoginLogDaySumListCnt(searchVO);
		assertFalse(scLoginLogDaySumService.retrieveScLoginLogDaySumList(searchVO).isEmpty());
		scLoginLogDaySumService.removeScLoginLogDaySum(vo);
		assertEquals(before - 1, scLoginLogDaySumService.retrieveScLoginLogDaySumListCnt(searchVO));
	}
}
