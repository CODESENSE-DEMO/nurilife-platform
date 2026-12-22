package kr.co.nurilife.fis.ar.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.batch.ArReceivableBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 미수채권 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class ArReceivableDbTest extends DbTestBase {

	@Resource(name = "arReceivableService")
	private ArReceivableService arReceivableService;

	@Resource(name = "arReceivableProcService")
	private ArReceivableProcService arReceivableProcService;

	@Resource(name = "arReceivableBatchJob")
	private ArReceivableBatchJob arReceivableBatchJob;

	@Resource(name = "arReceivableHistService")
	private ArReceivableHistService arReceivableHistService;

	@Resource(name = "arReceivableCrctService")
	private ArReceivableCrctService arReceivableCrctService;

	@Resource(name = "arReceivableReconService")
	private ArReceivableReconService arReceivableReconService;

	@Resource(name = "arReceivableMonClsService")
	private ArReceivableMonClsService arReceivableMonClsService;

	private static final String NO = "TAR00000202400";

	private ArReceivableVO sample() {
		ArReceivableVO vo = new ArReceivableVO();
		vo.setOccurDt("20240602");
		vo.setDueDt("20240615");
		vo.setDebtorCd("DE00005091");
		vo.setDebtorNm("박도윤");
		vo.setRecvTypeCd("03");
		vo.setPrincipalAmt("300000");
		vo.setInterestAmt("1000000");
		vo.setCollectAmt("650000");
		vo.setBadDebtYn("Y");
		vo.setGuaranteeYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setRecvNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		arReceivableService.insertArReceivable(sample());
		arReceivableProcService.requestAprv(NO, user("user01"), "정상 처리");
		arReceivableProcService.approve(NO, user("user02"), "정상 처리");
		arReceivableProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", arReceivableService.selectArReceivable(sample()).getStatCd());
		assertEquals(3, arReceivableProcService.retrieveHistory(NO).size());
		try {
			arReceivableProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		ArReceivableVO vo = sample();
		vo.setStatCd("04");
		arReceivableService.insertArReceivable(vo);
		assertEquals("01", arReceivableService.selectArReceivable(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		arReceivableService.insertArReceivable(sample());
		arReceivableService.updateArReceivable(sample());
		arReceivableProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			arReceivableService.updateArReceivable(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			arReceivableService.deleteArReceivable(sample());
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
		assertEquals(10, arReceivableService.selectArReceivableList(searchVO).size());
		assertTrue(arReceivableService.selectArReceivableListTotCnt(searchVO) >= 15);
		assertFalse(arReceivableProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(arReceivableProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		arReceivableService.insertArReceivable(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = arReceivableBatchJob.exportFile("20240602", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = arReceivableBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		arReceivableService.insertArReceivable(sample());
		arReceivableProcService.requestAprv(NO, user("user01"), null);
		arReceivableProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		arReceivableService.insertArReceivable(sample());
		int rows = arReceivableProcService.closeMonth("202406", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(arReceivableProcService.closeMonth(DtUtil.addYm("202406", 1), user("user01")) >= rows);
		try {
			arReceivableProcService.reopenMonth("202406", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		arReceivableProcService.reopenMonth(DtUtil.addYm("202406", 1), user("user01"));
		arReceivableProcService.reopenMonth("202406", user("user01"));
		assertEquals(rows, arReceivableProcService.closeMonth("202406", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		arReceivableService.insertArReceivable(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		arReceivableBatchJob.exportFile("20240602", out);
		assertEquals(0, arReceivableBatchJob.reconcileFile("20240602", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(arReceivableProcService.reconcile("20240602", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		arReceivableService.insertArReceivable(sample());
		arReceivableProcService.correct(NO, "300000", "오기 정정", user("user01"));
		try {
			arReceivableProcService.correct(NO, "300000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		ArReceivableHistVO vo = new ArReceivableHistVO();
		vo.setRecvNo("AR000002024001");
		vo.setHistSeq("99");
		vo.setDebtorNm("박도윤");
		vo.setPrincipalAmt("100000");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("01");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220925185200");
		vo.setChgIp("10.20.18.244");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		arReceivableHistService.insertArReceivableHist(vo);
		vo.setDebtorNm("수정");
		arReceivableHistService.updateArReceivableHist(vo);
		assertEquals("수정", arReceivableHistService.selectArReceivableHist(vo).getDebtorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = arReceivableHistService.selectArReceivableHistListTotCnt(searchVO);
		assertFalse(arReceivableHistService.selectArReceivableHistList(searchVO).isEmpty());
		arReceivableHistService.deleteArReceivableHist(vo);
		assertEquals(before - 1, arReceivableHistService.selectArReceivableHistListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		ArReceivableCrctVO vo = new ArReceivableCrctVO();
		vo.setRecvNo("AR000002024001");
		vo.setCrctSeq("99");
		vo.setDebtorNm("박도윤");
		vo.setPrincipalAmt("500000");
		vo.setCrctTypeCd("02");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("500000");
		vo.setAftCrctAmt("1000000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20230511");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		arReceivableCrctService.insertArReceivableCrct(vo);
		vo.setDebtorNm("수정");
		arReceivableCrctService.updateArReceivableCrct(vo);
		assertEquals("수정", arReceivableCrctService.selectArReceivableCrct(vo).getDebtorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = arReceivableCrctService.selectArReceivableCrctListTotCnt(searchVO);
		assertFalse(arReceivableCrctService.selectArReceivableCrctList(searchVO).isEmpty());
		arReceivableCrctService.deleteArReceivableCrct(vo);
		assertEquals(before - 1, arReceivableCrctService.selectArReceivableCrctListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		ArReceivableReconVO vo = new ArReceivableReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR4673");
		vo.setSrcCnt("404");
		vo.setSrcAmt("300000");
		vo.setTgtCnt("366");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("84");
		vo.setDiffAmt("2500000");
		vo.setReconStatCd("05");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		arReceivableReconService.insertArReceivableRecon(vo);
		vo.setDiffReasonCn("수정");
		arReceivableReconService.updateArReceivableRecon(vo);
		assertEquals("수정", arReceivableReconService.selectArReceivableRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = arReceivableReconService.selectArReceivableReconListTotCnt(searchVO);
		assertFalse(arReceivableReconService.selectArReceivableReconList(searchVO).isEmpty());
		arReceivableReconService.deleteArReceivableRecon(vo);
		assertEquals(before - 1, arReceivableReconService.selectArReceivableReconListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		ArReceivableMonClsVO vo = new ArReceivableMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00007679");
		vo.setRecvTypeCd("01");
		vo.setOpenCnt("38");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("300000");
		vo.setDecAmt("3000000");
		vo.setCloseCnt("334");
		vo.setCloseAmt("2500000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20240414");
		vo.setCloseYn("Y");
		vo.setReopenCnt("85");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		arReceivableMonClsService.insertArReceivableMonCls(vo);
		vo.setCloseUserId("수정");
		arReceivableMonClsService.updateArReceivableMonCls(vo);
		assertEquals("수정", arReceivableMonClsService.selectArReceivableMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = arReceivableMonClsService.selectArReceivableMonClsListTotCnt(searchVO);
		assertFalse(arReceivableMonClsService.selectArReceivableMonClsList(searchVO).isEmpty());
		arReceivableMonClsService.deleteArReceivableMonCls(vo);
		assertEquals(before - 1, arReceivableMonClsService.selectArReceivableMonClsListTotCnt(searchVO));
	}
}
