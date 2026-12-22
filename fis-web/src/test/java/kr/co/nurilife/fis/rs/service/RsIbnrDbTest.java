package kr.co.nurilife.fis.rs.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.batch.RsIbnrBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 미보고발생손해액 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RsIbnrDbTest extends DbTestBase {

	@Resource(name = "rsIbnrService")
	private RsIbnrService rsIbnrService;

	@Resource(name = "rsIbnrProcService")
	private RsIbnrProcService rsIbnrProcService;

	@Resource(name = "rsIbnrBatchJob")
	private RsIbnrBatchJob rsIbnrBatchJob;

	@Resource(name = "rsIbnrHistService")
	private RsIbnrHistService rsIbnrHistService;

	@Resource(name = "rsIbnrAprvService")
	private RsIbnrAprvService rsIbnrAprvService;

	@Resource(name = "rsIbnrReconService")
	private RsIbnrReconService rsIbnrReconService;

	@Resource(name = "rsIbnrCrctService")
	private RsIbnrCrctService rsIbnrCrctService;

	private static final String NO = "TRI00000202400";

	private RsIbnrVO sample() {
		RsIbnrVO vo = new RsIbnrVO();
		vo.setBaseDt("20230417");
		vo.setCoverTypeCd("01");
		vo.setAccidentYy("2023");
		vo.setPaidAmt("500000");
		vo.setCaseReserveAmt("500000");
		vo.setIbnrAmt("1000000");
		vo.setDevFactor("22.6");
		vo.setMethodCd("03");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setIbnrNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rsIbnrService.insertRsIbnr(sample());
		rsIbnrProcService.requestAprv(NO, user("user01"), "정상 처리");
		rsIbnrProcService.approve(NO, user("user02"), "정상 처리");
		rsIbnrProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", rsIbnrService.selectRsIbnr(sample()).getStatCd());
		assertEquals(3, rsIbnrProcService.retrieveHistory(NO).size());
		try {
			rsIbnrProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RsIbnrVO vo = sample();
		vo.setStatCd("04");
		rsIbnrService.insertRsIbnr(vo);
		assertEquals("01", rsIbnrService.selectRsIbnr(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rsIbnrService.insertRsIbnr(sample());
		rsIbnrService.updateRsIbnr(sample());
		rsIbnrProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			rsIbnrService.updateRsIbnr(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rsIbnrService.deleteRsIbnr(sample());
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
		assertEquals(10, rsIbnrService.selectRsIbnrList(searchVO).size());
		assertTrue(rsIbnrService.selectRsIbnrListTotCnt(searchVO) >= 15);
		assertFalse(rsIbnrProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rsIbnrProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rsIbnrService.insertRsIbnr(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rsIbnrBatchJob.exportFile("20230417", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rsIbnrBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		rsIbnrService.insertRsIbnr(sample());
		rsIbnrProcService.requestAprv(NO, user("user01"), null);
		rsIbnrProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		rsIbnrService.insertRsIbnr(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		rsIbnrBatchJob.exportFile("20230417", out);
		assertEquals(0, rsIbnrBatchJob.reconcileFile("20230417", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(rsIbnrProcService.reconcile("20230417", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		rsIbnrService.insertRsIbnr(sample());
		rsIbnrProcService.correct(NO, "500000", "오기 정정", user("user01"));
		try {
			rsIbnrProcService.correct(NO, "500000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RsIbnrHistVO vo = new RsIbnrHistVO();
		vo.setIbnrNo("RI000002024001");
		vo.setHistSeq("99");
		vo.setBaseDt("20230925");
		vo.setPaidAmt("500000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("04");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230926090400");
		vo.setChgIp("10.20.28.106");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsIbnrHistService.insertRsIbnrHist(vo);
		vo.setBefValueCn("수정");
		rsIbnrHistService.updateRsIbnrHist(vo);
		assertEquals("수정", rsIbnrHistService.selectRsIbnrHist(vo).getBefValueCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsIbnrHistService.selectRsIbnrHistListTotCnt(searchVO);
		assertFalse(rsIbnrHistService.selectRsIbnrHistList(searchVO).isEmpty());
		rsIbnrHistService.deleteRsIbnrHist(vo);
		assertEquals(before - 1, rsIbnrHistService.selectRsIbnrHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		RsIbnrAprvVO vo = new RsIbnrAprvVO();
		vo.setIbnrNo("RI000002024001");
		vo.setAprvSeq("99");
		vo.setBaseDt("20230602");
		vo.setPaidAmt("2500000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20230623");
		vo.setAprvDt("20230628111800");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsIbnrAprvService.insertRsIbnrAprv(vo);
		vo.setAprvUserId("수정");
		rsIbnrAprvService.updateRsIbnrAprv(vo);
		assertEquals("수정", rsIbnrAprvService.selectRsIbnrAprv(vo).getAprvUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsIbnrAprvService.selectRsIbnrAprvListTotCnt(searchVO);
		assertFalse(rsIbnrAprvService.selectRsIbnrAprvList(searchVO).isEmpty());
		rsIbnrAprvService.deleteRsIbnrAprv(vo);
		assertEquals(before - 1, rsIbnrAprvService.selectRsIbnrAprvListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		RsIbnrReconVO vo = new RsIbnrReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR6244");
		vo.setSrcCnt("349");
		vo.setSrcAmt("300000");
		vo.setTgtCnt("31");
		vo.setTgtAmt("3000000");
		vo.setDiffCnt("391");
		vo.setDiffAmt("100000");
		vo.setReconStatCd("02");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsIbnrReconService.insertRsIbnrRecon(vo);
		vo.setDiffReasonCn("수정");
		rsIbnrReconService.updateRsIbnrRecon(vo);
		assertEquals("수정", rsIbnrReconService.selectRsIbnrRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsIbnrReconService.selectRsIbnrReconListTotCnt(searchVO);
		assertFalse(rsIbnrReconService.selectRsIbnrReconList(searchVO).isEmpty());
		rsIbnrReconService.deleteRsIbnrRecon(vo);
		assertEquals(before - 1, rsIbnrReconService.selectRsIbnrReconListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		RsIbnrCrctVO vo = new RsIbnrCrctVO();
		vo.setIbnrNo("RI000002024001");
		vo.setCrctSeq("99");
		vo.setBaseDt("20240411");
		vo.setPaidAmt("3000000");
		vo.setCrctTypeCd("02");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("3000000");
		vo.setAftCrctAmt("500000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20240417");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsIbnrCrctService.insertRsIbnrCrct(vo);
		vo.setCrctItemNm("수정");
		rsIbnrCrctService.updateRsIbnrCrct(vo);
		assertEquals("수정", rsIbnrCrctService.selectRsIbnrCrct(vo).getCrctItemNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsIbnrCrctService.selectRsIbnrCrctListTotCnt(searchVO);
		assertFalse(rsIbnrCrctService.selectRsIbnrCrctList(searchVO).isEmpty());
		rsIbnrCrctService.deleteRsIbnrCrct(vo);
		assertEquals(before - 1, rsIbnrCrctService.selectRsIbnrCrctListTotCnt(searchVO));
	}
}
