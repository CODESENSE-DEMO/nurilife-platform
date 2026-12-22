package kr.co.nurilife.fis.rs.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.batch.RsReserveBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 책임준비금 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RsReserveDbTest extends DbTestBase {

	@Resource(name = "rsReserveService")
	private RsReserveService rsReserveService;

	@Resource(name = "rsReserveProcService")
	private RsReserveProcService rsReserveProcService;

	@Resource(name = "rsReserveBatchJob")
	private RsReserveBatchJob rsReserveBatchJob;

	@Resource(name = "rsReserveHistService")
	private RsReserveHistService rsReserveHistService;

	@Resource(name = "rsReserveAprvService")
	private RsReserveAprvService rsReserveAprvService;

	@Resource(name = "rsReserveReconService")
	private RsReserveReconService rsReserveReconService;

	@Resource(name = "rsReserveMonClsService")
	private RsReserveMonClsService rsReserveMonClsService;

	private static final String NO = "TRR00000202400";

	private RsReserveVO sample() {
		RsReserveVO vo = new RsReserveVO();
		vo.setBaseDt("20220728");
		vo.setProdCatCd("03");
		vo.setReserveTypeCd("03");
		vo.setContCnt("73");
		vo.setNetPremAmt("300000");
		vo.setReserveAmt("1000000");
		vo.setBefReserveAmt("1000000");
		vo.setIntRate("15.3");
		vo.setVerifyYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setReserveNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rsReserveService.insertRsReserve(sample());
		rsReserveProcService.requestAprv(NO, user("user01"), "정상 처리");
		rsReserveProcService.approve(NO, user("user02"), "정상 처리");
		rsReserveProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", rsReserveService.selectRsReserve(sample()).getStatCd());
		assertEquals(3, rsReserveProcService.retrieveHistory(NO).size());
		try {
			rsReserveProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RsReserveVO vo = sample();
		vo.setStatCd("04");
		rsReserveService.insertRsReserve(vo);
		assertEquals("01", rsReserveService.selectRsReserve(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rsReserveService.insertRsReserve(sample());
		rsReserveService.updateRsReserve(sample());
		rsReserveProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			rsReserveService.updateRsReserve(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rsReserveService.deleteRsReserve(sample());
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
		assertEquals(10, rsReserveService.selectRsReserveList(searchVO).size());
		assertTrue(rsReserveService.selectRsReserveListTotCnt(searchVO) >= 15);
		assertFalse(rsReserveProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rsReserveProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rsReserveService.insertRsReserve(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rsReserveBatchJob.exportFile("20220728", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rsReserveBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		rsReserveService.insertRsReserve(sample());
		rsReserveProcService.requestAprv(NO, user("user01"), null);
		rsReserveProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		rsReserveService.insertRsReserve(sample());
		int rows = rsReserveProcService.closeMonth("202207", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(rsReserveProcService.closeMonth(DtUtil.addYm("202207", 1), user("user01")) >= rows);
		try {
			rsReserveProcService.reopenMonth("202207", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		rsReserveProcService.reopenMonth(DtUtil.addYm("202207", 1), user("user01"));
		rsReserveProcService.reopenMonth("202207", user("user01"));
		assertEquals(rows, rsReserveProcService.closeMonth("202207", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		rsReserveService.insertRsReserve(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		rsReserveBatchJob.exportFile("20220728", out);
		assertEquals(0, rsReserveBatchJob.reconcileFile("20220728", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(rsReserveProcService.reconcile("20220728", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RsReserveHistVO vo = new RsReserveHistVO();
		vo.setReserveNo("RR000002024001");
		vo.setHistSeq("99");
		vo.setBaseDt("20221122");
		vo.setNetPremAmt("500000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("02");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20221122182000");
		vo.setChgIp("10.20.2.248");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsReserveHistService.insertRsReserveHist(vo);
		vo.setBefValueCn("수정");
		rsReserveHistService.updateRsReserveHist(vo);
		assertEquals("수정", rsReserveHistService.selectRsReserveHist(vo).getBefValueCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsReserveHistService.selectRsReserveHistListTotCnt(searchVO);
		assertFalse(rsReserveHistService.selectRsReserveHistList(searchVO).isEmpty());
		rsReserveHistService.deleteRsReserveHist(vo);
		assertEquals(before - 1, rsReserveHistService.selectRsReserveHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		RsReserveAprvVO vo = new RsReserveAprvVO();
		vo.setReserveNo("RR000002024001");
		vo.setAprvSeq("99");
		vo.setBaseDt("20220222");
		vo.setNetPremAmt("2500000");
		vo.setAprvStepCd("01");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20220215");
		vo.setAprvDt("20220212114500");
		vo.setAprvStatCd("05");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsReserveAprvService.insertRsReserveAprv(vo);
		vo.setAprvUserId("수정");
		rsReserveAprvService.updateRsReserveAprv(vo);
		assertEquals("수정", rsReserveAprvService.selectRsReserveAprv(vo).getAprvUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsReserveAprvService.selectRsReserveAprvListTotCnt(searchVO);
		assertFalse(rsReserveAprvService.selectRsReserveAprvList(searchVO).isEmpty());
		rsReserveAprvService.deleteRsReserveAprv(vo);
		assertEquals(before - 1, rsReserveAprvService.selectRsReserveAprvListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		RsReserveReconVO vo = new RsReserveReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR6401");
		vo.setSrcCnt("476");
		vo.setSrcAmt("300000");
		vo.setTgtCnt("435");
		vo.setTgtAmt("100000");
		vo.setDiffCnt("200");
		vo.setDiffAmt("300000");
		vo.setReconStatCd("03");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsReserveReconService.insertRsReserveRecon(vo);
		vo.setDiffReasonCn("수정");
		rsReserveReconService.updateRsReserveRecon(vo);
		assertEquals("수정", rsReserveReconService.selectRsReserveRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsReserveReconService.selectRsReserveReconListTotCnt(searchVO);
		assertFalse(rsReserveReconService.selectRsReserveReconList(searchVO).isEmpty());
		rsReserveReconService.deleteRsReserveRecon(vo);
		assertEquals(before - 1, rsReserveReconService.selectRsReserveReconListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		RsReserveMonClsVO vo = new RsReserveMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00007646");
		vo.setProdCatCd("05");
		vo.setOpenCnt("263");
		vo.setOpenAmt("300000");
		vo.setIncAmt("300000");
		vo.setDecAmt("1000000");
		vo.setCloseCnt("261");
		vo.setCloseAmt("1000000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20240923");
		vo.setCloseYn("N");
		vo.setReopenCnt("246");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsReserveMonClsService.insertRsReserveMonCls(vo);
		vo.setCloseUserId("수정");
		rsReserveMonClsService.updateRsReserveMonCls(vo);
		assertEquals("수정", rsReserveMonClsService.selectRsReserveMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsReserveMonClsService.selectRsReserveMonClsListTotCnt(searchVO);
		assertFalse(rsReserveMonClsService.selectRsReserveMonClsList(searchVO).isEmpty());
		rsReserveMonClsService.deleteRsReserveMonCls(vo);
		assertEquals(before - 1, rsReserveMonClsService.selectRsReserveMonClsListTotCnt(searchVO));
	}
}
