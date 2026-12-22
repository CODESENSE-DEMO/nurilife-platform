package kr.co.nurilife.dws.st.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.batch.StEtlJobBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 적재작업 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class StEtlJobDbTest extends DbTestBase {

	@Resource(name = "stEtlJobService")
	private StEtlJobService stEtlJobService;

	@Resource(name = "stEtlJobProcService")
	private StEtlJobProcService stEtlJobProcService;

	@Resource(name = "stEtlJobBatchJob")
	private StEtlJobBatchJob stEtlJobBatchJob;

	@Resource(name = "stEtlJobHistService")
	private StEtlJobHistService stEtlJobHistService;

	@Resource(name = "stEtlJobTrgtService")
	private StEtlJobTrgtService stEtlJobTrgtService;

	@Resource(name = "stEtlJobErrService")
	private StEtlJobErrService stEtlJobErrService;

	@Resource(name = "stEtlJobDaySumService")
	private StEtlJobDaySumService stEtlJobDaySumService;

	private static final String NO = "TSEJ0000202400";

	private StEtlJobVO sample() {
		StEtlJobVO vo = new StEtlJobVO();
		vo.setEtlJobNm("작업명 1");
		vo.setSrcSysCd("SR1694");
		vo.setSrcTableNm("원천테이블명 1");
		vo.setTgtTableNm("대상테이블명 1");
		vo.setCycleCd("01");
		vo.setBaseDt("20220505");
		vo.setReadCnt("45");
		vo.setWriteCnt("22");
		vo.setElapsedSec("21");
		vo.setParallelYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setEtlJobNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		stEtlJobService.registStEtlJob(sample());
		stEtlJobProcService.extract(NO, user("user01"), "정상 처리");
		stEtlJobProcService.cleanse(NO, user("user01"), "정상 처리");
		stEtlJobProcService.load(NO, user("user01"), "정상 처리");
		stEtlJobProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", stEtlJobService.retrieveStEtlJob(sample()).getStatCd());
		assertEquals(4, stEtlJobProcService.retrieveHistory(NO).size());
		try {
			stEtlJobProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		StEtlJobVO vo = sample();
		vo.setStatCd("05");
		stEtlJobService.registStEtlJob(vo);
		assertEquals("01", stEtlJobService.retrieveStEtlJob(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		stEtlJobService.registStEtlJob(sample());
		stEtlJobService.modifyStEtlJob(sample());
		stEtlJobProcService.extract(NO, user("user01"), "정상 처리");
		try {
			stEtlJobService.modifyStEtlJob(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			stEtlJobService.removeStEtlJob(sample());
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
		assertEquals(10, stEtlJobService.retrieveStEtlJobList(searchVO).size());
		assertTrue(stEtlJobService.retrieveStEtlJobListCnt(searchVO) >= 15);
		assertFalse(stEtlJobProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(stEtlJobProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		stEtlJobService.registStEtlJob(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = stEtlJobBatchJob.exportFile("20220505", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = stEtlJobBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		stEtlJobService.registStEtlJob(sample());
		int first = stEtlJobProcService.summarizeDaily("20220505", "T1");
		assertTrue(first >= 1);
		assertEquals(first, stEtlJobProcService.summarizeDaily("20220505", "T2"));
		assertTrue(stEtlJobBatchJob.summarize("20220505").getSuccessCnt() >= first);
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		stEtlJobService.registStEtlJob(sample());
		BatchResult result = stEtlJobBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", stEtlJobService.retrieveStEtlJob(sample()).getStatCd());
		assertEquals(result.getFailCnt(), stEtlJobProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		StEtlJobHistVO vo = new StEtlJobHistVO();
		vo.setEtlJobNo("SEJ00002024001");
		vo.setHistSeq("99");
		vo.setEtlJobNm("작업명 1");
		vo.setBaseDt("20240306");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("03");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240307130700");
		vo.setChgIp("10.20.19.107");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stEtlJobHistService.registStEtlJobHist(vo);
		vo.setEtlJobNm("수정");
		stEtlJobHistService.modifyStEtlJobHist(vo);
		assertEquals("수정", stEtlJobHistService.retrieveStEtlJobHist(vo).getEtlJobNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stEtlJobHistService.retrieveStEtlJobHistListCnt(searchVO);
		assertFalse(stEtlJobHistService.retrieveStEtlJobHistList(searchVO).isEmpty());
		stEtlJobHistService.removeStEtlJobHist(vo);
		assertEquals(before - 1, stEtlJobHistService.retrieveStEtlJobHistListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		StEtlJobTrgtVO vo = new StEtlJobTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("02");
		vo.setTrgtNo("TR00002928");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("300000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20240927");
		vo.setProcResultCd("03");
		vo.setRetryCnt("24");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stEtlJobTrgtService.registStEtlJobTrgt(vo);
		vo.setTrgtNo("수정");
		stEtlJobTrgtService.modifyStEtlJobTrgt(vo);
		assertEquals("수정", stEtlJobTrgtService.retrieveStEtlJobTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stEtlJobTrgtService.retrieveStEtlJobTrgtListCnt(searchVO);
		assertFalse(stEtlJobTrgtService.retrieveStEtlJobTrgtList(searchVO).isEmpty());
		stEtlJobTrgtService.removeStEtlJobTrgt(vo);
		assertEquals(before - 1, stEtlJobTrgtService.retrieveStEtlJobTrgtListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		StEtlJobErrVO vo = new StEtlJobErrVO();
		vo.setEtlJobNo("SEJ00002024001");
		vo.setErrSeq("99");
		vo.setEtlJobNm("작업명 1");
		vo.setBaseDt("20220226");
		vo.setErrCd("ER00004940");
		vo.setErrStepCd("05");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20220206151500");
		vo.setRetryCnt("147");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20220219");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stEtlJobErrService.registStEtlJobErr(vo);
		vo.setEtlJobNm("수정");
		stEtlJobErrService.modifyStEtlJobErr(vo);
		assertEquals("수정", stEtlJobErrService.retrieveStEtlJobErr(vo).getEtlJobNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stEtlJobErrService.retrieveStEtlJobErrListCnt(searchVO);
		assertFalse(stEtlJobErrService.retrieveStEtlJobErrList(searchVO).isEmpty());
		stEtlJobErrService.removeStEtlJobErr(vo);
		assertEquals(before - 1, stEtlJobErrService.retrieveStEtlJobErrListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		StEtlJobDaySumVO vo = new StEtlJobDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00007266");
		vo.setCycleCd("05");
		vo.setNewCnt("10");
		vo.setDoneCnt("260");
		vo.setCancelCnt("372");
		vo.setSumCnt("223");
		vo.setSumAmt("500000");
		vo.setBefDayCnt("314");
		vo.setBefDayAmt("100000");
		vo.setMonAccumCnt("370");
		vo.setMonAccumAmt("100000");
		vo.setJobRunNo("JO00006039");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stEtlJobDaySumService.registStEtlJobDaySum(vo);
		vo.setJobRunNo("수정");
		stEtlJobDaySumService.modifyStEtlJobDaySum(vo);
		assertEquals("수정", stEtlJobDaySumService.retrieveStEtlJobDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stEtlJobDaySumService.retrieveStEtlJobDaySumListCnt(searchVO);
		assertFalse(stEtlJobDaySumService.retrieveStEtlJobDaySumList(searchVO).isEmpty());
		stEtlJobDaySumService.removeStEtlJobDaySum(vo);
		assertEquals(before - 1, stEtlJobDaySumService.retrieveStEtlJobDaySumListCnt(searchVO));
	}
}
