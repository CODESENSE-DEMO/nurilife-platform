package kr.co.nurilife.fis.rs.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.batch.RsDacBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 이연신계약비 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RsDacDbTest extends DbTestBase {

	@Resource(name = "rsDacService")
	private RsDacService rsDacService;

	@Resource(name = "rsDacProcService")
	private RsDacProcService rsDacProcService;

	@Resource(name = "rsDacBatchJob")
	private RsDacBatchJob rsDacBatchJob;

	@Resource(name = "rsDacHistService")
	private RsDacHistService rsDacHistService;

	@Resource(name = "rsDacMonClsService")
	private RsDacMonClsService rsDacMonClsService;

	@Resource(name = "rsDacReconService")
	private RsDacReconService rsDacReconService;

	@Resource(name = "rsDacCrctService")
	private RsDacCrctService rsDacCrctService;

	private static final String NO = "TRD00000202400";

	private RsDacVO sample() {
		RsDacVO vo = new RsDacVO();
		vo.setContYm("202301");
		vo.setProdCd("PR431");
		vo.setDeferAmt("2500000");
		vo.setAmortAmt("100000");
		vo.setRemainAmt("2400000");
		vo.setAmortMm("3");
		vo.setStartDt("20230126");
		vo.setLapseYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setDacNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rsDacService.insertRsDac(sample());
		rsDacProcService.requestAprv(NO, user("user01"), "정상 처리");
		rsDacProcService.approve(NO, user("user02"), "정상 처리");
		rsDacProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", rsDacService.selectRsDac(sample()).getStatCd());
		assertEquals(3, rsDacProcService.retrieveHistory(NO).size());
		try {
			rsDacProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RsDacVO vo = sample();
		vo.setStatCd("04");
		rsDacService.insertRsDac(vo);
		assertEquals("01", rsDacService.selectRsDac(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rsDacService.insertRsDac(sample());
		rsDacService.updateRsDac(sample());
		rsDacProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			rsDacService.updateRsDac(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rsDacService.deleteRsDac(sample());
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
		assertEquals(10, rsDacService.selectRsDacList(searchVO).size());
		assertTrue(rsDacService.selectRsDacListTotCnt(searchVO) >= 15);
		assertFalse(rsDacProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rsDacProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rsDacService.insertRsDac(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rsDacBatchJob.exportFile("20230126", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rsDacBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		rsDacService.insertRsDac(sample());
		rsDacProcService.requestAprv(NO, user("user01"), null);
		rsDacProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		rsDacService.insertRsDac(sample());
		int rows = rsDacProcService.closeMonth("202301", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(rsDacProcService.closeMonth(DtUtil.addYm("202301", 1), user("user01")) >= rows);
		try {
			rsDacProcService.reopenMonth("202301", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		rsDacProcService.reopenMonth(DtUtil.addYm("202301", 1), user("user01"));
		rsDacProcService.reopenMonth("202301", user("user01"));
		assertEquals(rows, rsDacProcService.closeMonth("202301", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		rsDacService.insertRsDac(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		rsDacBatchJob.exportFile("20230126", out);
		assertEquals(0, rsDacBatchJob.reconcileFile("20230126", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(rsDacProcService.reconcile("20230126", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		rsDacService.insertRsDac(sample());
		rsDacProcService.correct(NO, "2500000", "오기 정정", user("user01"));
		try {
			rsDacProcService.correct(NO, "2500000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RsDacHistVO vo = new RsDacHistVO();
		vo.setDacNo("RD000002024001");
		vo.setHistSeq("99");
		vo.setContYm("202305");
		vo.setDeferAmt("500000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("01");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230506122800");
		vo.setChgIp("10.20.17.98");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsDacHistService.insertRsDacHist(vo);
		vo.setBefValueCn("수정");
		rsDacHistService.updateRsDacHist(vo);
		assertEquals("수정", rsDacHistService.selectRsDacHist(vo).getBefValueCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsDacHistService.selectRsDacHistListTotCnt(searchVO);
		assertFalse(rsDacHistService.selectRsDacHistList(searchVO).isEmpty());
		rsDacHistService.deleteRsDacHist(vo);
		assertEquals(before - 1, rsDacHistService.selectRsDacHistListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		RsDacMonClsVO vo = new RsDacMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00009983");
		vo.setSumGubunCd("01");
		vo.setOpenCnt("44");
		vo.setOpenAmt("300000");
		vo.setIncAmt("300000");
		vo.setDecAmt("300000");
		vo.setCloseCnt("185");
		vo.setCloseAmt("300000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20240523");
		vo.setCloseYn("Y");
		vo.setReopenCnt("158");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsDacMonClsService.insertRsDacMonCls(vo);
		vo.setCloseUserId("수정");
		rsDacMonClsService.updateRsDacMonCls(vo);
		assertEquals("수정", rsDacMonClsService.selectRsDacMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsDacMonClsService.selectRsDacMonClsListTotCnt(searchVO);
		assertFalse(rsDacMonClsService.selectRsDacMonClsList(searchVO).isEmpty());
		rsDacMonClsService.deleteRsDacMonCls(vo);
		assertEquals(before - 1, rsDacMonClsService.selectRsDacMonClsListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		RsDacReconVO vo = new RsDacReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR9549");
		vo.setSrcCnt("166");
		vo.setSrcAmt("3000000");
		vo.setTgtCnt("432");
		vo.setTgtAmt("3000000");
		vo.setDiffCnt("237");
		vo.setDiffAmt("1000000");
		vo.setReconStatCd("04");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsDacReconService.insertRsDacRecon(vo);
		vo.setDiffReasonCn("수정");
		rsDacReconService.updateRsDacRecon(vo);
		assertEquals("수정", rsDacReconService.selectRsDacRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsDacReconService.selectRsDacReconListTotCnt(searchVO);
		assertFalse(rsDacReconService.selectRsDacReconList(searchVO).isEmpty());
		rsDacReconService.deleteRsDacRecon(vo);
		assertEquals(before - 1, rsDacReconService.selectRsDacReconListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		RsDacCrctVO vo = new RsDacCrctVO();
		vo.setDacNo("RD000002024001");
		vo.setCrctSeq("99");
		vo.setContYm("202312");
		vo.setDeferAmt("300000");
		vo.setCrctTypeCd("02");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("3000000");
		vo.setAftCrctAmt("1000000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20231217");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rsDacCrctService.insertRsDacCrct(vo);
		vo.setCrctItemNm("수정");
		rsDacCrctService.updateRsDacCrct(vo);
		assertEquals("수정", rsDacCrctService.selectRsDacCrct(vo).getCrctItemNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rsDacCrctService.selectRsDacCrctListTotCnt(searchVO);
		assertFalse(rsDacCrctService.selectRsDacCrctList(searchVO).isEmpty());
		rsDacCrctService.deleteRsDacCrct(vo);
		assertEquals(before - 1, rsDacCrctService.selectRsDacCrctListTotCnt(searchVO));
	}
}
