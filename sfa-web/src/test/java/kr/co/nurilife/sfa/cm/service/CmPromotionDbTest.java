package kr.co.nurilife.sfa.cm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.batch.CmPromotionBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 시책 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CmPromotionDbTest extends DbTestBase {

	@Resource(name = "cmPromotionService")
	private CmPromotionService cmPromotionService;

	@Resource(name = "cmPromotionProcService")
	private CmPromotionProcService cmPromotionProcService;

	@Resource(name = "cmPromotionBatchJob")
	private CmPromotionBatchJob cmPromotionBatchJob;

	@Resource(name = "cmPromotionHistService")
	private CmPromotionHistService cmPromotionHistService;

	@Resource(name = "cmPromotionAprvService")
	private CmPromotionAprvService cmPromotionAprvService;

	@Resource(name = "cmPromotionDtlService")
	private CmPromotionDtlService cmPromotionDtlService;

	@Resource(name = "cmPromotionMonClsService")
	private CmPromotionMonClsService cmPromotionMonClsService;

	private static final String NO = "TCP00000202400";

	private CmPromotionVO sample() {
		CmPromotionVO vo = new CmPromotionVO();
		vo.setPromoNm("시책명 1");
		vo.setApplyStartDt("20240502");
		vo.setApplyEndDt("20240511");
		vo.setProdCatCd("02");
		vo.setMinContCnt("162");
		vo.setMinPremAmt("300000");
		vo.setRewardAmt("100000");
		vo.setRewardLimitAmt("500000");
		vo.setDupYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setPromoNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		cmPromotionService.registCmPromotion(sample());
		cmPromotionProcService.assign(NO, user("user01"), "정상 처리");
		cmPromotionProcService.start(NO, user("user01"), "정상 처리");
		cmPromotionProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", cmPromotionService.retrieveCmPromotion(sample()).getStatCd());
		assertEquals(3, cmPromotionProcService.retrieveHistory(NO).size());
		try {
			cmPromotionProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CmPromotionVO vo = sample();
		vo.setStatCd("04");
		cmPromotionService.registCmPromotion(vo);
		assertEquals("01", cmPromotionService.retrieveCmPromotion(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		cmPromotionService.registCmPromotion(sample());
		cmPromotionService.modifyCmPromotion(sample());
		cmPromotionProcService.assign(NO, user("user01"), "정상 처리");
		try {
			cmPromotionService.modifyCmPromotion(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			cmPromotionService.removeCmPromotion(sample());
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
		assertEquals(10, cmPromotionService.retrieveCmPromotionList(searchVO).size());
		assertTrue(cmPromotionService.retrieveCmPromotionListCnt(searchVO) >= 15);
		assertFalse(cmPromotionProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(cmPromotionProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		cmPromotionService.registCmPromotion(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = cmPromotionBatchJob.exportFile("20240502", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = cmPromotionBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 월마감과_해제() throws Exception {
		cmPromotionService.registCmPromotion(sample());
		int rows = cmPromotionProcService.closeMonth("202405", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(cmPromotionProcService.closeMonth(DtUtil.addYm("202405", 1), user("user01")) >= rows);
		try {
			cmPromotionProcService.reopenMonth("202405", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		cmPromotionProcService.reopenMonth(DtUtil.addYm("202405", 1), user("user01"));
		cmPromotionProcService.reopenMonth("202405", user("user01"));
		assertEquals(rows, cmPromotionProcService.closeMonth("202405", user("user01")));
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		cmPromotionService.registCmPromotion(sample());
		cmPromotionProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			cmPromotionProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		cmPromotionProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CmPromotionHistVO vo = new CmPromotionHistVO();
		vo.setPromoNo("CP000002024001");
		vo.setHistSeq("99");
		vo.setPromoNm("시책명 1");
		vo.setMinPremAmt("500000");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("02");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230108152600");
		vo.setChgIp("10.20.26.106");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmPromotionHistService.registCmPromotionHist(vo);
		vo.setPromoNm("수정");
		cmPromotionHistService.modifyCmPromotionHist(vo);
		assertEquals("수정", cmPromotionHistService.retrieveCmPromotionHist(vo).getPromoNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmPromotionHistService.retrieveCmPromotionHistListCnt(searchVO);
		assertFalse(cmPromotionHistService.retrieveCmPromotionHistList(searchVO).isEmpty());
		cmPromotionHistService.removeCmPromotionHist(vo);
		assertEquals(before - 1, cmPromotionHistService.retrieveCmPromotionHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		CmPromotionAprvVO vo = new CmPromotionAprvVO();
		vo.setPromoNo("CP000002024001");
		vo.setAprvSeq("99");
		vo.setPromoNm("시책명 1");
		vo.setMinPremAmt("500000");
		vo.setAprvStepCd("03");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("이서연");
		vo.setReqUserId("user01");
		vo.setReqDt("20241128");
		vo.setAprvDt("20241116121400");
		vo.setAprvStatCd("03");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmPromotionAprvService.registCmPromotionAprv(vo);
		vo.setPromoNm("수정");
		cmPromotionAprvService.modifyCmPromotionAprv(vo);
		assertEquals("수정", cmPromotionAprvService.retrieveCmPromotionAprv(vo).getPromoNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmPromotionAprvService.retrieveCmPromotionAprvListCnt(searchVO);
		assertFalse(cmPromotionAprvService.retrieveCmPromotionAprvList(searchVO).isEmpty());
		cmPromotionAprvService.removeCmPromotionAprv(vo);
		assertEquals(before - 1, cmPromotionAprvService.retrieveCmPromotionAprvListCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		CmPromotionDtlVO vo = new CmPromotionDtlVO();
		vo.setPromoNo("CP000002024001");
		vo.setDtlSeq("99");
		vo.setPromoNm("시책명 1");
		vo.setMinPremAmt("100000");
		vo.setItemCd("IT00001511");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("01");
		vo.setItemQty("191");
		vo.setUnitAmt("3000000");
		vo.setDtlAmt("500000");
		vo.setMgmtNo("MG00007222");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmPromotionDtlService.registCmPromotionDtl(vo);
		vo.setPromoNm("수정");
		cmPromotionDtlService.modifyCmPromotionDtl(vo);
		assertEquals("수정", cmPromotionDtlService.retrieveCmPromotionDtl(vo).getPromoNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmPromotionDtlService.retrieveCmPromotionDtlListCnt(searchVO);
		assertFalse(cmPromotionDtlService.retrieveCmPromotionDtlList(searchVO).isEmpty());
		cmPromotionDtlService.removeCmPromotionDtl(vo);
		assertEquals(before - 1, cmPromotionDtlService.retrieveCmPromotionDtlListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		CmPromotionMonClsVO vo = new CmPromotionMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00004286");
		vo.setProdCatCd("05");
		vo.setOpenCnt("322");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("2500000");
		vo.setDecAmt("3000000");
		vo.setCloseCnt("259");
		vo.setCloseAmt("3000000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20230908");
		vo.setCloseYn("Y");
		vo.setReopenCnt("368");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmPromotionMonClsService.registCmPromotionMonCls(vo);
		vo.setCloseUserId("수정");
		cmPromotionMonClsService.modifyCmPromotionMonCls(vo);
		assertEquals("수정", cmPromotionMonClsService.retrieveCmPromotionMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmPromotionMonClsService.retrieveCmPromotionMonClsListCnt(searchVO);
		assertFalse(cmPromotionMonClsService.retrieveCmPromotionMonClsList(searchVO).isEmpty());
		cmPromotionMonClsService.removeCmPromotionMonCls(vo);
		assertEquals(before - 1, cmPromotionMonClsService.retrieveCmPromotionMonClsListCnt(searchVO));
	}
}
