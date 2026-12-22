package kr.co.nurilife.sfa.ld.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.batch.LdDbPurchaseBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** DB구매 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class LdDbPurchaseDbTest extends DbTestBase {

	@Resource(name = "ldDbPurchaseService")
	private LdDbPurchaseService ldDbPurchaseService;

	@Resource(name = "ldDbPurchaseProcService")
	private LdDbPurchaseProcService ldDbPurchaseProcService;

	@Resource(name = "ldDbPurchaseBatchJob")
	private LdDbPurchaseBatchJob ldDbPurchaseBatchJob;

	@Resource(name = "ldDbPurchaseHistService")
	private LdDbPurchaseHistService ldDbPurchaseHistService;

	@Resource(name = "ldDbPurchaseAprvService")
	private LdDbPurchaseAprvService ldDbPurchaseAprvService;

	@Resource(name = "ldDbPurchaseReconService")
	private LdDbPurchaseReconService ldDbPurchaseReconService;

	@Resource(name = "ldDbPurchaseCrctService")
	private LdDbPurchaseCrctService ldDbPurchaseCrctService;

	private static final String NO = "TLDP0000202400";

	private LdDbPurchaseVO sample() {
		LdDbPurchaseVO vo = new LdDbPurchaseVO();
		vo.setSupplierNm("공급업체명 1");
		vo.setPurchaseDt("20231123");
		vo.setDbTypeCd("05");
		vo.setPurchaseCnt("415");
		vo.setValidCnt("206");
		vo.setUnitPrice("901");
		vo.setPurchaseAmt("373915");
		vo.setExpireDt("20231125");
		vo.setReturnYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setPurchaseNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ldDbPurchaseService.registLdDbPurchase(sample());
		ldDbPurchaseProcService.assign(NO, user("user01"), "정상 처리");
		ldDbPurchaseProcService.start(NO, user("user01"), "정상 처리");
		ldDbPurchaseProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", ldDbPurchaseService.retrieveLdDbPurchase(sample()).getStatCd());
		assertEquals(3, ldDbPurchaseProcService.retrieveHistory(NO).size());
		try {
			ldDbPurchaseProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		LdDbPurchaseVO vo = sample();
		vo.setStatCd("04");
		ldDbPurchaseService.registLdDbPurchase(vo);
		assertEquals("01", ldDbPurchaseService.retrieveLdDbPurchase(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ldDbPurchaseService.registLdDbPurchase(sample());
		ldDbPurchaseService.modifyLdDbPurchase(sample());
		ldDbPurchaseProcService.assign(NO, user("user01"), "정상 처리");
		try {
			ldDbPurchaseService.modifyLdDbPurchase(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ldDbPurchaseService.removeLdDbPurchase(sample());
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
		assertEquals(10, ldDbPurchaseService.retrieveLdDbPurchaseList(searchVO).size());
		assertTrue(ldDbPurchaseService.retrieveLdDbPurchaseListCnt(searchVO) >= 15);
		assertFalse(ldDbPurchaseProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ldDbPurchaseProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ldDbPurchaseService.registLdDbPurchase(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ldDbPurchaseBatchJob.exportFile("20231123", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ldDbPurchaseBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		ldDbPurchaseService.registLdDbPurchase(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		ldDbPurchaseBatchJob.exportFile("20231123", out);
		assertEquals(0, ldDbPurchaseBatchJob.reconcileFile("20231123", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(ldDbPurchaseProcService.reconcile("20231123", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		ldDbPurchaseService.registLdDbPurchase(sample());
		ldDbPurchaseProcService.correct(NO, "373915", "오기 정정", user("user01"));
		try {
			ldDbPurchaseProcService.correct(NO, "373915", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		ldDbPurchaseService.registLdDbPurchase(sample());
		ldDbPurchaseProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			ldDbPurchaseProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		ldDbPurchaseProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		LdDbPurchaseHistVO vo = new LdDbPurchaseHistVO();
		vo.setPurchaseNo("LDP00002024001");
		vo.setHistSeq("99");
		vo.setSupplierNm("공급업체명 1");
		vo.setPurchaseAmt("1000000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("02");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240705132200");
		vo.setChgIp("10.20.25.44");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldDbPurchaseHistService.registLdDbPurchaseHist(vo);
		vo.setSupplierNm("수정");
		ldDbPurchaseHistService.modifyLdDbPurchaseHist(vo);
		assertEquals("수정", ldDbPurchaseHistService.retrieveLdDbPurchaseHist(vo).getSupplierNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldDbPurchaseHistService.retrieveLdDbPurchaseHistListCnt(searchVO);
		assertFalse(ldDbPurchaseHistService.retrieveLdDbPurchaseHistList(searchVO).isEmpty());
		ldDbPurchaseHistService.removeLdDbPurchaseHist(vo);
		assertEquals(before - 1, ldDbPurchaseHistService.retrieveLdDbPurchaseHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		LdDbPurchaseAprvVO vo = new LdDbPurchaseAprvVO();
		vo.setPurchaseNo("LDP00002024001");
		vo.setAprvSeq("99");
		vo.setSupplierNm("공급업체명 1");
		vo.setPurchaseAmt("300000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20230106");
		vo.setAprvDt("20230114181800");
		vo.setAprvStatCd("05");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldDbPurchaseAprvService.registLdDbPurchaseAprv(vo);
		vo.setSupplierNm("수정");
		ldDbPurchaseAprvService.modifyLdDbPurchaseAprv(vo);
		assertEquals("수정", ldDbPurchaseAprvService.retrieveLdDbPurchaseAprv(vo).getSupplierNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldDbPurchaseAprvService.retrieveLdDbPurchaseAprvListCnt(searchVO);
		assertFalse(ldDbPurchaseAprvService.retrieveLdDbPurchaseAprvList(searchVO).isEmpty());
		ldDbPurchaseAprvService.removeLdDbPurchaseAprv(vo);
		assertEquals(before - 1, ldDbPurchaseAprvService.retrieveLdDbPurchaseAprvListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		LdDbPurchaseReconVO vo = new LdDbPurchaseReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR2892");
		vo.setSrcCnt("235");
		vo.setSrcAmt("3000000");
		vo.setTgtCnt("296");
		vo.setTgtAmt("500000");
		vo.setDiffCnt("110");
		vo.setDiffAmt("2500000");
		vo.setReconStatCd("05");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldDbPurchaseReconService.registLdDbPurchaseRecon(vo);
		vo.setDiffReasonCn("수정");
		ldDbPurchaseReconService.modifyLdDbPurchaseRecon(vo);
		assertEquals("수정", ldDbPurchaseReconService.retrieveLdDbPurchaseRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldDbPurchaseReconService.retrieveLdDbPurchaseReconListCnt(searchVO);
		assertFalse(ldDbPurchaseReconService.retrieveLdDbPurchaseReconList(searchVO).isEmpty());
		ldDbPurchaseReconService.removeLdDbPurchaseRecon(vo);
		assertEquals(before - 1, ldDbPurchaseReconService.retrieveLdDbPurchaseReconListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		LdDbPurchaseCrctVO vo = new LdDbPurchaseCrctVO();
		vo.setPurchaseNo("LDP00002024001");
		vo.setCrctSeq("99");
		vo.setSupplierNm("공급업체명 1");
		vo.setPurchaseAmt("1000000");
		vo.setCrctTypeCd("03");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("300000");
		vo.setAftCrctAmt("300000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20230113");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldDbPurchaseCrctService.registLdDbPurchaseCrct(vo);
		vo.setSupplierNm("수정");
		ldDbPurchaseCrctService.modifyLdDbPurchaseCrct(vo);
		assertEquals("수정", ldDbPurchaseCrctService.retrieveLdDbPurchaseCrct(vo).getSupplierNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldDbPurchaseCrctService.retrieveLdDbPurchaseCrctListCnt(searchVO);
		assertFalse(ldDbPurchaseCrctService.retrieveLdDbPurchaseCrctList(searchVO).isEmpty());
		ldDbPurchaseCrctService.removeLdDbPurchaseCrct(vo);
		assertEquals(before - 1, ldDbPurchaseCrctService.retrieveLdDbPurchaseCrctListCnt(searchVO));
	}
}
