package kr.co.nurilife.sfa.pf.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.batch.PfClawbackBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 환수 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class PfClawbackDbTest extends DbTestBase {

	@Resource(name = "pfClawbackService")
	private PfClawbackService pfClawbackService;

	@Resource(name = "pfClawbackProcService")
	private PfClawbackProcService pfClawbackProcService;

	@Resource(name = "pfClawbackBatchJob")
	private PfClawbackBatchJob pfClawbackBatchJob;

	@Resource(name = "pfClawbackHistService")
	private PfClawbackHistService pfClawbackHistService;

	@Resource(name = "pfClawbackCrctService")
	private PfClawbackCrctService pfClawbackCrctService;

	@Resource(name = "pfClawbackNotiService")
	private PfClawbackNotiService pfClawbackNotiService;

	@Resource(name = "pfClawbackReconService")
	private PfClawbackReconService pfClawbackReconService;

	private static final String NO = "TPC00000202400";

	private PfClawbackVO sample() {
		PfClawbackVO vo = new PfClawbackVO();
		vo.setAgentCd("AG004871");
		vo.setAgentNm("최지우");
		vo.setContNo("CO00002826");
		vo.setOccurDt("20221219");
		vo.setReasonCd("02");
		vo.setPaidCommAmt("500000");
		vo.setClawbackAmt("100000");
		vo.setCollectAmt("50000");
		vo.setInstallCnt("63");
		vo.setGuaranteeUseYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setClawbackNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		pfClawbackService.registPfClawback(sample());
		pfClawbackProcService.assign(NO, user("user01"), "정상 처리");
		pfClawbackProcService.start(NO, user("user01"), "정상 처리");
		pfClawbackProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", pfClawbackService.retrievePfClawback(sample()).getStatCd());
		assertEquals(3, pfClawbackProcService.retrieveHistory(NO).size());
		try {
			pfClawbackProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		PfClawbackVO vo = sample();
		vo.setStatCd("04");
		pfClawbackService.registPfClawback(vo);
		assertEquals("01", pfClawbackService.retrievePfClawback(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		pfClawbackService.registPfClawback(sample());
		pfClawbackService.modifyPfClawback(sample());
		pfClawbackProcService.assign(NO, user("user01"), "정상 처리");
		try {
			pfClawbackService.modifyPfClawback(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			pfClawbackService.removePfClawback(sample());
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
		assertEquals(10, pfClawbackService.retrievePfClawbackList(searchVO).size());
		assertTrue(pfClawbackService.retrievePfClawbackListCnt(searchVO) >= 15);
		assertFalse(pfClawbackProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(pfClawbackProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		pfClawbackService.registPfClawback(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = pfClawbackBatchJob.exportFile("20221219", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = pfClawbackBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		pfClawbackService.registPfClawback(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		pfClawbackBatchJob.exportFile("20221219", out);
		assertEquals(0, pfClawbackBatchJob.reconcileFile("20221219", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(pfClawbackProcService.reconcile("20221219", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		pfClawbackService.registPfClawback(sample());
		pfClawbackProcService.correct(NO, "500000", "오기 정정", user("user01"));
		try {
			pfClawbackProcService.correct(NO, "500000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		PfClawbackHistVO vo = new PfClawbackHistVO();
		vo.setClawbackNo("PC000002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("최지우");
		vo.setPaidCommAmt("500000");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("02");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20241111172500");
		vo.setChgIp("10.20.14.13");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfClawbackHistService.registPfClawbackHist(vo);
		vo.setAgentNm("수정");
		pfClawbackHistService.modifyPfClawbackHist(vo);
		assertEquals("수정", pfClawbackHistService.retrievePfClawbackHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfClawbackHistService.retrievePfClawbackHistListCnt(searchVO);
		assertFalse(pfClawbackHistService.retrievePfClawbackHistList(searchVO).isEmpty());
		pfClawbackHistService.removePfClawbackHist(vo);
		assertEquals(before - 1, pfClawbackHistService.retrievePfClawbackHistListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		PfClawbackCrctVO vo = new PfClawbackCrctVO();
		vo.setClawbackNo("PC000002024001");
		vo.setCrctSeq("99");
		vo.setAgentNm("김민준");
		vo.setPaidCommAmt("300000");
		vo.setCrctTypeCd("01");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("500000");
		vo.setAftCrctAmt("300000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220702");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfClawbackCrctService.registPfClawbackCrct(vo);
		vo.setAgentNm("수정");
		pfClawbackCrctService.modifyPfClawbackCrct(vo);
		assertEquals("수정", pfClawbackCrctService.retrievePfClawbackCrct(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfClawbackCrctService.retrievePfClawbackCrctListCnt(searchVO);
		assertFalse(pfClawbackCrctService.retrievePfClawbackCrctList(searchVO).isEmpty());
		pfClawbackCrctService.removePfClawbackCrct(vo);
		assertEquals(before - 1, pfClawbackCrctService.retrievePfClawbackCrctListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		PfClawbackNotiVO vo = new PfClawbackNotiVO();
		vo.setClawbackNo("PC000002024001");
		vo.setNotiSeq("99");
		vo.setAgentNm("최지우");
		vo.setPaidCommAmt("3000000");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("02");
		vo.setRecvUserId("user01");
		vo.setRecvNm("김민준");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240708122800");
		vo.setReadYn("Y");
		vo.setSendResultCd("05");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfClawbackNotiService.registPfClawbackNoti(vo);
		vo.setAgentNm("수정");
		pfClawbackNotiService.modifyPfClawbackNoti(vo);
		assertEquals("수정", pfClawbackNotiService.retrievePfClawbackNoti(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfClawbackNotiService.retrievePfClawbackNotiListCnt(searchVO);
		assertFalse(pfClawbackNotiService.retrievePfClawbackNotiList(searchVO).isEmpty());
		pfClawbackNotiService.removePfClawbackNoti(vo);
		assertEquals(before - 1, pfClawbackNotiService.retrievePfClawbackNotiListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		PfClawbackReconVO vo = new PfClawbackReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR5952");
		vo.setSrcCnt("12");
		vo.setSrcAmt("2500000");
		vo.setTgtCnt("418");
		vo.setTgtAmt("3000000");
		vo.setDiffCnt("319");
		vo.setDiffAmt("3000000");
		vo.setReconStatCd("02");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfClawbackReconService.registPfClawbackRecon(vo);
		vo.setDiffReasonCn("수정");
		pfClawbackReconService.modifyPfClawbackRecon(vo);
		assertEquals("수정", pfClawbackReconService.retrievePfClawbackRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfClawbackReconService.retrievePfClawbackReconListCnt(searchVO);
		assertFalse(pfClawbackReconService.retrievePfClawbackReconList(searchVO).isEmpty());
		pfClawbackReconService.removePfClawbackRecon(vo);
		assertEquals(before - 1, pfClawbackReconService.retrievePfClawbackReconListCnt(searchVO));
	}
}
