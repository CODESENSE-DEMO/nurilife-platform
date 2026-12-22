package kr.co.nurilife.dws.st.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.batch.StChangeLogBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 변경분수집 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class StChangeLogDbTest extends DbTestBase {

	@Resource(name = "stChangeLogService")
	private StChangeLogService stChangeLogService;

	@Resource(name = "stChangeLogProcService")
	private StChangeLogProcService stChangeLogProcService;

	@Resource(name = "stChangeLogBatchJob")
	private StChangeLogBatchJob stChangeLogBatchJob;

	@Resource(name = "stChangeLogHistService")
	private StChangeLogHistService stChangeLogHistService;

	@Resource(name = "stChangeLogTrgtService")
	private StChangeLogTrgtService stChangeLogTrgtService;

	@Resource(name = "stChangeLogReconService")
	private StChangeLogReconService stChangeLogReconService;

	@Resource(name = "stChangeLogErrService")
	private StChangeLogErrService stChangeLogErrService;

	private static final String NO = "TSCL00002024001";

	private StChangeLogVO sample() {
		StChangeLogVO vo = new StChangeLogVO();
		vo.setSrcTableNm("원천테이블명 1");
		vo.setCaptureDt("20230407");
		vo.setInsertCnt("408");
		vo.setUpdateCnt("37");
		vo.setDeleteCnt("163");
		vo.setLastScnNo("LA00007198");
		vo.setDelaySec("17");
		vo.setFullLoadYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setChangeLogNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		stChangeLogService.registStChangeLog(sample());
		stChangeLogProcService.extract(NO, user("user01"), "정상 처리");
		stChangeLogProcService.cleanse(NO, user("user01"), "정상 처리");
		stChangeLogProcService.load(NO, user("user01"), "정상 처리");
		stChangeLogProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", stChangeLogService.retrieveStChangeLog(sample()).getStatCd());
		assertEquals(4, stChangeLogProcService.retrieveHistory(NO).size());
		try {
			stChangeLogProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		StChangeLogVO vo = sample();
		vo.setStatCd("05");
		stChangeLogService.registStChangeLog(vo);
		assertEquals("01", stChangeLogService.retrieveStChangeLog(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		stChangeLogService.registStChangeLog(sample());
		stChangeLogService.modifyStChangeLog(sample());
		stChangeLogProcService.extract(NO, user("user01"), "정상 처리");
		try {
			stChangeLogService.modifyStChangeLog(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			stChangeLogService.removeStChangeLog(sample());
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
		assertEquals(10, stChangeLogService.retrieveStChangeLogList(searchVO).size());
		assertTrue(stChangeLogService.retrieveStChangeLogListCnt(searchVO) >= 15);
		assertFalse(stChangeLogProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(stChangeLogProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		stChangeLogService.registStChangeLog(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = stChangeLogBatchJob.exportFile("20230407", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = stChangeLogBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		stChangeLogService.registStChangeLog(sample());
		BatchResult result = stChangeLogBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", stChangeLogService.retrieveStChangeLog(sample()).getStatCd());
		assertEquals(result.getFailCnt(), stChangeLogProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		stChangeLogService.registStChangeLog(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		stChangeLogBatchJob.exportFile("20230407", out);
		assertEquals(0, stChangeLogBatchJob.reconcileFile("20230407", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(stChangeLogProcService.reconcile("20230407", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		StChangeLogHistVO vo = new StChangeLogHistVO();
		vo.setChangeLogNo("SCL00002024001");
		vo.setHistSeq("99");
		vo.setSrcTableNm("원천테이블명 1");
		vo.setCaptureDt("20220806");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("05");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220802111300");
		vo.setChgIp("10.20.12.58");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stChangeLogHistService.registStChangeLogHist(vo);
		vo.setSrcTableNm("수정");
		stChangeLogHistService.modifyStChangeLogHist(vo);
		assertEquals("수정", stChangeLogHistService.retrieveStChangeLogHist(vo).getSrcTableNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stChangeLogHistService.retrieveStChangeLogHistListCnt(searchVO);
		assertFalse(stChangeLogHistService.retrieveStChangeLogHistList(searchVO).isEmpty());
		stChangeLogHistService.removeStChangeLogHist(vo);
		assertEquals(before - 1, stChangeLogHistService.retrieveStChangeLogHistListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		StChangeLogTrgtVO vo = new StChangeLogTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("02");
		vo.setTrgtNo("TR00000826");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("2500000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20220522");
		vo.setProcResultCd("02");
		vo.setRetryCnt("194");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stChangeLogTrgtService.registStChangeLogTrgt(vo);
		vo.setTrgtNo("수정");
		stChangeLogTrgtService.modifyStChangeLogTrgt(vo);
		assertEquals("수정", stChangeLogTrgtService.retrieveStChangeLogTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stChangeLogTrgtService.retrieveStChangeLogTrgtListCnt(searchVO);
		assertFalse(stChangeLogTrgtService.retrieveStChangeLogTrgtList(searchVO).isEmpty());
		stChangeLogTrgtService.removeStChangeLogTrgt(vo);
		assertEquals(before - 1, stChangeLogTrgtService.retrieveStChangeLogTrgtListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		StChangeLogReconVO vo = new StChangeLogReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR3376");
		vo.setSrcCnt("427");
		vo.setSrcAmt("100000");
		vo.setTgtCnt("429");
		vo.setTgtAmt("100000");
		vo.setDiffCnt("73");
		vo.setDiffAmt("100000");
		vo.setReconStatCd("04");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stChangeLogReconService.registStChangeLogRecon(vo);
		vo.setDiffReasonCn("수정");
		stChangeLogReconService.modifyStChangeLogRecon(vo);
		assertEquals("수정", stChangeLogReconService.retrieveStChangeLogRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stChangeLogReconService.retrieveStChangeLogReconListCnt(searchVO);
		assertFalse(stChangeLogReconService.retrieveStChangeLogReconList(searchVO).isEmpty());
		stChangeLogReconService.removeStChangeLogRecon(vo);
		assertEquals(before - 1, stChangeLogReconService.retrieveStChangeLogReconListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		StChangeLogErrVO vo = new StChangeLogErrVO();
		vo.setChangeLogNo("SCL00002024001");
		vo.setErrSeq("99");
		vo.setSrcTableNm("원천테이블명 1");
		vo.setCaptureDt("20240523");
		vo.setErrCd("ER00000896");
		vo.setErrStepCd("05");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20240512160000");
		vo.setRetryCnt("345");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20240521");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stChangeLogErrService.registStChangeLogErr(vo);
		vo.setSrcTableNm("수정");
		stChangeLogErrService.modifyStChangeLogErr(vo);
		assertEquals("수정", stChangeLogErrService.retrieveStChangeLogErr(vo).getSrcTableNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stChangeLogErrService.retrieveStChangeLogErrListCnt(searchVO);
		assertFalse(stChangeLogErrService.retrieveStChangeLogErrList(searchVO).isEmpty());
		stChangeLogErrService.removeStChangeLogErr(vo);
		assertEquals(before - 1, stChangeLogErrService.retrieveStChangeLogErrListCnt(searchVO));
	}
}
