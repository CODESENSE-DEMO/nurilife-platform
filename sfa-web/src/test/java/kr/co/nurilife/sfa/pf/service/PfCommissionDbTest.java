package kr.co.nurilife.sfa.pf.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.batch.PfCommissionBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 모집수수료 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class PfCommissionDbTest extends DbTestBase {

	@Resource(name = "pfCommissionService")
	private PfCommissionService pfCommissionService;

	@Resource(name = "pfCommissionProcService")
	private PfCommissionProcService pfCommissionProcService;

	@Resource(name = "pfCommissionBatchJob")
	private PfCommissionBatchJob pfCommissionBatchJob;

	@Resource(name = "pfCommissionHistService")
	private PfCommissionHistService pfCommissionHistService;

	@Resource(name = "pfCommissionDtlService")
	private PfCommissionDtlService pfCommissionDtlService;

	@Resource(name = "pfCommissionReconService")
	private PfCommissionReconService pfCommissionReconService;

	@Resource(name = "pfCommissionMonClsService")
	private PfCommissionMonClsService pfCommissionMonClsService;

	private static final String NO = "TPC00000202400";

	private PfCommissionVO sample() {
		PfCommissionVO vo = new PfCommissionVO();
		vo.setCommYm("202410");
		vo.setAgentCd("AG009296");
		vo.setAgentNm("최지우");
		vo.setContNo("CO00003356");
		vo.setCommTypeCd("05");
		vo.setBasePremAmt("2500000");
		vo.setCommRate("3.7");
		vo.setCommAmt("92500");
		vo.setPayDt("20241021");
		vo.setClawbackYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setCommNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		pfCommissionService.registPfCommission(sample());
		pfCommissionProcService.assign(NO, user("user01"), "정상 처리");
		pfCommissionProcService.start(NO, user("user01"), "정상 처리");
		pfCommissionProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", pfCommissionService.retrievePfCommission(sample()).getStatCd());
		assertEquals(3, pfCommissionProcService.retrieveHistory(NO).size());
		try {
			pfCommissionProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		PfCommissionVO vo = sample();
		vo.setStatCd("04");
		pfCommissionService.registPfCommission(vo);
		assertEquals("01", pfCommissionService.retrievePfCommission(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		pfCommissionService.registPfCommission(sample());
		pfCommissionService.modifyPfCommission(sample());
		pfCommissionProcService.assign(NO, user("user01"), "정상 처리");
		try {
			pfCommissionService.modifyPfCommission(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			pfCommissionService.removePfCommission(sample());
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
		assertEquals(10, pfCommissionService.retrievePfCommissionList(searchVO).size());
		assertTrue(pfCommissionService.retrievePfCommissionListCnt(searchVO) >= 15);
		assertFalse(pfCommissionProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(pfCommissionProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		pfCommissionService.registPfCommission(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = pfCommissionBatchJob.exportFile("20241021", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = pfCommissionBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 월마감과_해제() throws Exception {
		pfCommissionService.registPfCommission(sample());
		int rows = pfCommissionProcService.closeMonth("202410", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(pfCommissionProcService.closeMonth(DtUtil.addYm("202410", 1), user("user01")) >= rows);
		try {
			pfCommissionProcService.reopenMonth("202410", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		pfCommissionProcService.reopenMonth(DtUtil.addYm("202410", 1), user("user01"));
		pfCommissionProcService.reopenMonth("202410", user("user01"));
		assertEquals(rows, pfCommissionProcService.closeMonth("202410", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		pfCommissionService.registPfCommission(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		pfCommissionBatchJob.exportFile("20241021", out);
		assertEquals(0, pfCommissionBatchJob.reconcileFile("20241021", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(pfCommissionProcService.reconcile("20241021", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		PfCommissionHistVO vo = new PfCommissionHistVO();
		vo.setCommNo("PC000002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("김민준");
		vo.setBasePremAmt("500000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("01");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220424165100");
		vo.setChgIp("10.20.8.32");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfCommissionHistService.registPfCommissionHist(vo);
		vo.setAgentNm("수정");
		pfCommissionHistService.modifyPfCommissionHist(vo);
		assertEquals("수정", pfCommissionHistService.retrievePfCommissionHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfCommissionHistService.retrievePfCommissionHistListCnt(searchVO);
		assertFalse(pfCommissionHistService.retrievePfCommissionHistList(searchVO).isEmpty());
		pfCommissionHistService.removePfCommissionHist(vo);
		assertEquals(before - 1, pfCommissionHistService.retrievePfCommissionHistListCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		PfCommissionDtlVO vo = new PfCommissionDtlVO();
		vo.setCommNo("PC000002024001");
		vo.setDtlSeq("99");
		vo.setAgentNm("이서연");
		vo.setBasePremAmt("2500000");
		vo.setItemCd("IT00003389");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("05");
		vo.setItemQty("259");
		vo.setUnitAmt("3000000");
		vo.setDtlAmt("3000000");
		vo.setMgmtNo("MG00002619");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfCommissionDtlService.registPfCommissionDtl(vo);
		vo.setAgentNm("수정");
		pfCommissionDtlService.modifyPfCommissionDtl(vo);
		assertEquals("수정", pfCommissionDtlService.retrievePfCommissionDtl(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfCommissionDtlService.retrievePfCommissionDtlListCnt(searchVO);
		assertFalse(pfCommissionDtlService.retrievePfCommissionDtlList(searchVO).isEmpty());
		pfCommissionDtlService.removePfCommissionDtl(vo);
		assertEquals(before - 1, pfCommissionDtlService.retrievePfCommissionDtlListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		PfCommissionReconVO vo = new PfCommissionReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR1706");
		vo.setSrcCnt("425");
		vo.setSrcAmt("1000000");
		vo.setTgtCnt("235");
		vo.setTgtAmt("1000000");
		vo.setDiffCnt("32");
		vo.setDiffAmt("100000");
		vo.setReconStatCd("04");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfCommissionReconService.registPfCommissionRecon(vo);
		vo.setDiffReasonCn("수정");
		pfCommissionReconService.modifyPfCommissionRecon(vo);
		assertEquals("수정", pfCommissionReconService.retrievePfCommissionRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfCommissionReconService.retrievePfCommissionReconListCnt(searchVO);
		assertFalse(pfCommissionReconService.retrievePfCommissionReconList(searchVO).isEmpty());
		pfCommissionReconService.removePfCommissionRecon(vo);
		assertEquals(before - 1, pfCommissionReconService.retrievePfCommissionReconListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		PfCommissionMonClsVO vo = new PfCommissionMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00002558");
		vo.setCommTypeCd("05");
		vo.setOpenCnt("92");
		vo.setOpenAmt("500000");
		vo.setIncAmt("100000");
		vo.setDecAmt("500000");
		vo.setCloseCnt("330");
		vo.setCloseAmt("500000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20231113");
		vo.setCloseYn("Y");
		vo.setReopenCnt("163");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfCommissionMonClsService.registPfCommissionMonCls(vo);
		vo.setCloseUserId("수정");
		pfCommissionMonClsService.modifyPfCommissionMonCls(vo);
		assertEquals("수정", pfCommissionMonClsService.retrievePfCommissionMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfCommissionMonClsService.retrievePfCommissionMonClsListCnt(searchVO);
		assertFalse(pfCommissionMonClsService.retrievePfCommissionMonClsList(searchVO).isEmpty());
		pfCommissionMonClsService.removePfCommissionMonCls(vo);
		assertEquals(before - 1, pfCommissionMonClsService.retrievePfCommissionMonClsListCnt(searchVO));
	}
}
