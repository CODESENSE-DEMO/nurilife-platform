package kr.co.nurilife.fis.gl.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.batch.GlClosingBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 결산작업 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class GlClosingDbTest extends DbTestBase {

	@Resource(name = "glClosingService")
	private GlClosingService glClosingService;

	@Resource(name = "glClosingProcService")
	private GlClosingProcService glClosingProcService;

	@Resource(name = "glClosingBatchJob")
	private GlClosingBatchJob glClosingBatchJob;

	@Resource(name = "glClosingHistService")
	private GlClosingHistService glClosingHistService;

	@Resource(name = "glClosingAprvService")
	private GlClosingAprvService glClosingAprvService;

	@Resource(name = "glClosingErrService")
	private GlClosingErrService glClosingErrService;

	@Resource(name = "glClosingReconService")
	private GlClosingReconService glClosingReconService;

	private static final String NO = "TGC00000202400";

	private GlClosingVO sample() {
		GlClosingVO vo = new GlClosingVO();
		vo.setClosingYm("202202");
		vo.setClosingTypeCd("02");
		vo.setClosingNm("결산작업명 1");
		vo.setWorkOrdr("15");
		vo.setPlanDt("20220207");
		vo.setFinishDt("20220217");
		vo.setTargetCnt("4");
		vo.setProfitAmt("1000000");
		vo.setForceYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setClosingNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		glClosingService.insertGlClosing(sample());
		glClosingProcService.requestAprv(NO, user("user01"), "정상 처리");
		glClosingProcService.approve(NO, user("user02"), "정상 처리");
		glClosingProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", glClosingService.selectGlClosing(sample()).getStatCd());
		assertEquals(3, glClosingProcService.retrieveHistory(NO).size());
		try {
			glClosingProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		GlClosingVO vo = sample();
		vo.setStatCd("04");
		glClosingService.insertGlClosing(vo);
		assertEquals("01", glClosingService.selectGlClosing(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		glClosingService.insertGlClosing(sample());
		glClosingService.updateGlClosing(sample());
		glClosingProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			glClosingService.updateGlClosing(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			glClosingService.deleteGlClosing(sample());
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
		assertEquals(10, glClosingService.selectGlClosingList(searchVO).size());
		assertTrue(glClosingService.selectGlClosingListTotCnt(searchVO) >= 15);
		assertFalse(glClosingProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(glClosingProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		glClosingService.insertGlClosing(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = glClosingBatchJob.exportFile("20220207", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = glClosingBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		glClosingService.insertGlClosing(sample());
		glClosingProcService.requestAprv(NO, user("user01"), null);
		glClosingProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		glClosingService.insertGlClosing(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		glClosingBatchJob.exportFile("20220207", out);
		assertEquals(0, glClosingBatchJob.reconcileFile("20220207", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(glClosingProcService.reconcile("20220207", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		GlClosingHistVO vo = new GlClosingHistVO();
		vo.setClosingNo("GC000002024001");
		vo.setHistSeq("99");
		vo.setClosingNm("결산작업명 1");
		vo.setProfitAmt("300000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("05");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230713165300");
		vo.setChgIp("10.20.17.130");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glClosingHistService.insertGlClosingHist(vo);
		vo.setClosingNm("수정");
		glClosingHistService.updateGlClosingHist(vo);
		assertEquals("수정", glClosingHistService.selectGlClosingHist(vo).getClosingNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glClosingHistService.selectGlClosingHistListTotCnt(searchVO);
		assertFalse(glClosingHistService.selectGlClosingHistList(searchVO).isEmpty());
		glClosingHistService.deleteGlClosingHist(vo);
		assertEquals(before - 1, glClosingHistService.selectGlClosingHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		GlClosingAprvVO vo = new GlClosingAprvVO();
		vo.setClosingNo("GC000002024001");
		vo.setAprvSeq("99");
		vo.setClosingNm("결산작업명 1");
		vo.setProfitAmt("500000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20231019");
		vo.setAprvDt("20231025175600");
		vo.setAprvStatCd("04");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glClosingAprvService.insertGlClosingAprv(vo);
		vo.setClosingNm("수정");
		glClosingAprvService.updateGlClosingAprv(vo);
		assertEquals("수정", glClosingAprvService.selectGlClosingAprv(vo).getClosingNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glClosingAprvService.selectGlClosingAprvListTotCnt(searchVO);
		assertFalse(glClosingAprvService.selectGlClosingAprvList(searchVO).isEmpty());
		glClosingAprvService.deleteGlClosingAprv(vo);
		assertEquals(before - 1, glClosingAprvService.selectGlClosingAprvListTotCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		GlClosingErrVO vo = new GlClosingErrVO();
		vo.setClosingNo("GC000002024001");
		vo.setErrSeq("99");
		vo.setClosingNm("결산작업명 1");
		vo.setProfitAmt("2500000");
		vo.setErrCd("ER00006607");
		vo.setErrStepCd("04");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20220320151900");
		vo.setRetryCnt("48");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20220303");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glClosingErrService.insertGlClosingErr(vo);
		vo.setClosingNm("수정");
		glClosingErrService.updateGlClosingErr(vo);
		assertEquals("수정", glClosingErrService.selectGlClosingErr(vo).getClosingNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glClosingErrService.selectGlClosingErrListTotCnt(searchVO);
		assertFalse(glClosingErrService.selectGlClosingErrList(searchVO).isEmpty());
		glClosingErrService.deleteGlClosingErr(vo);
		assertEquals(before - 1, glClosingErrService.selectGlClosingErrListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		GlClosingReconVO vo = new GlClosingReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR1590");
		vo.setSrcCnt("273");
		vo.setSrcAmt("1000000");
		vo.setTgtCnt("49");
		vo.setTgtAmt("1000000");
		vo.setDiffCnt("8");
		vo.setDiffAmt("300000");
		vo.setReconStatCd("05");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glClosingReconService.insertGlClosingRecon(vo);
		vo.setDiffReasonCn("수정");
		glClosingReconService.updateGlClosingRecon(vo);
		assertEquals("수정", glClosingReconService.selectGlClosingRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glClosingReconService.selectGlClosingReconListTotCnt(searchVO);
		assertFalse(glClosingReconService.selectGlClosingReconList(searchVO).isEmpty());
		glClosingReconService.deleteGlClosingRecon(vo);
		assertEquals(before - 1, glClosingReconService.selectGlClosingReconListTotCnt(searchVO));
	}
}
