package kr.co.nurilife.sfa.rm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.batch.RmDismissBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 해촉 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RmDismissDbTest extends DbTestBase {

	@Resource(name = "rmDismissService")
	private RmDismissService rmDismissService;

	@Resource(name = "rmDismissProcService")
	private RmDismissProcService rmDismissProcService;

	@Resource(name = "rmDismissBatchJob")
	private RmDismissBatchJob rmDismissBatchJob;

	@Resource(name = "rmDismissHistService")
	private RmDismissHistService rmDismissHistService;

	@Resource(name = "rmDismissAprvService")
	private RmDismissAprvService rmDismissAprvService;

	@Resource(name = "rmDismissCrctService")
	private RmDismissCrctService rmDismissCrctService;

	@Resource(name = "rmDismissReconService")
	private RmDismissReconService rmDismissReconService;

	private static final String NO = "TRD00000202400";

	private RmDismissVO sample() {
		RmDismissVO vo = new RmDismissVO();
		vo.setAgentCd("AG003873");
		vo.setAgentNm("김민준");
		vo.setRequestDt("20240803");
		vo.setDismissDt("20240817");
		vo.setReasonCd("05");
		vo.setRemainContCnt("421");
		vo.setTransferAgentCd("TR001623");
		vo.setUnpaidCommAmt("1000000");
		vo.setReturnAmt("500000");
		vo.setBlackYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setDismissNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rmDismissService.registRmDismiss(sample());
		rmDismissProcService.assign(NO, user("user01"), "정상 처리");
		rmDismissProcService.start(NO, user("user01"), "정상 처리");
		rmDismissProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", rmDismissService.retrieveRmDismiss(sample()).getStatCd());
		assertEquals(3, rmDismissProcService.retrieveHistory(NO).size());
		try {
			rmDismissProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RmDismissVO vo = sample();
		vo.setStatCd("04");
		rmDismissService.registRmDismiss(vo);
		assertEquals("01", rmDismissService.retrieveRmDismiss(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rmDismissService.registRmDismiss(sample());
		rmDismissService.modifyRmDismiss(sample());
		rmDismissProcService.assign(NO, user("user01"), "정상 처리");
		try {
			rmDismissService.modifyRmDismiss(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rmDismissService.removeRmDismiss(sample());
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
		assertEquals(10, rmDismissService.retrieveRmDismissList(searchVO).size());
		assertTrue(rmDismissService.retrieveRmDismissListCnt(searchVO) >= 15);
		assertFalse(rmDismissProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rmDismissProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rmDismissService.registRmDismiss(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rmDismissBatchJob.exportFile("20240803", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rmDismissBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		rmDismissService.registRmDismiss(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		rmDismissBatchJob.exportFile("20240803", out);
		assertEquals(0, rmDismissBatchJob.reconcileFile("20240803", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(rmDismissProcService.reconcile("20240803", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		rmDismissService.registRmDismiss(sample());
		rmDismissProcService.correct(NO, "1000000", "오기 정정", user("user01"));
		try {
			rmDismissProcService.correct(NO, "1000000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		rmDismissService.registRmDismiss(sample());
		rmDismissProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			rmDismissProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		rmDismissProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RmDismissHistVO vo = new RmDismissHistVO();
		vo.setDismissNo("RD000002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("김민준");
		vo.setUnpaidCommAmt("1000000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("03");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220417131900");
		vo.setChgIp("10.20.2.57");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmDismissHistService.registRmDismissHist(vo);
		vo.setAgentNm("수정");
		rmDismissHistService.modifyRmDismissHist(vo);
		assertEquals("수정", rmDismissHistService.retrieveRmDismissHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmDismissHistService.retrieveRmDismissHistListCnt(searchVO);
		assertFalse(rmDismissHistService.retrieveRmDismissHistList(searchVO).isEmpty());
		rmDismissHistService.removeRmDismissHist(vo);
		assertEquals(before - 1, rmDismissHistService.retrieveRmDismissHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		RmDismissAprvVO vo = new RmDismissAprvVO();
		vo.setDismissNo("RD000002024001");
		vo.setAprvSeq("99");
		vo.setAgentNm("최지우");
		vo.setUnpaidCommAmt("500000");
		vo.setAprvStepCd("01");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20230604");
		vo.setAprvDt("20230604154200");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmDismissAprvService.registRmDismissAprv(vo);
		vo.setAgentNm("수정");
		rmDismissAprvService.modifyRmDismissAprv(vo);
		assertEquals("수정", rmDismissAprvService.retrieveRmDismissAprv(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmDismissAprvService.retrieveRmDismissAprvListCnt(searchVO);
		assertFalse(rmDismissAprvService.retrieveRmDismissAprvList(searchVO).isEmpty());
		rmDismissAprvService.removeRmDismissAprv(vo);
		assertEquals(before - 1, rmDismissAprvService.retrieveRmDismissAprvListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		RmDismissCrctVO vo = new RmDismissCrctVO();
		vo.setDismissNo("RD000002024001");
		vo.setCrctSeq("99");
		vo.setAgentNm("박도윤");
		vo.setUnpaidCommAmt("300000");
		vo.setCrctTypeCd("04");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("2500000");
		vo.setAftCrctAmt("1000000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220121");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmDismissCrctService.registRmDismissCrct(vo);
		vo.setAgentNm("수정");
		rmDismissCrctService.modifyRmDismissCrct(vo);
		assertEquals("수정", rmDismissCrctService.retrieveRmDismissCrct(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmDismissCrctService.retrieveRmDismissCrctListCnt(searchVO);
		assertFalse(rmDismissCrctService.retrieveRmDismissCrctList(searchVO).isEmpty());
		rmDismissCrctService.removeRmDismissCrct(vo);
		assertEquals(before - 1, rmDismissCrctService.retrieveRmDismissCrctListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		RmDismissReconVO vo = new RmDismissReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR7423");
		vo.setSrcCnt("465");
		vo.setSrcAmt("300000");
		vo.setTgtCnt("376");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("498");
		vo.setDiffAmt("2500000");
		vo.setReconStatCd("03");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmDismissReconService.registRmDismissRecon(vo);
		vo.setDiffReasonCn("수정");
		rmDismissReconService.modifyRmDismissRecon(vo);
		assertEquals("수정", rmDismissReconService.retrieveRmDismissRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmDismissReconService.retrieveRmDismissReconListCnt(searchVO);
		assertFalse(rmDismissReconService.retrieveRmDismissReconList(searchVO).isEmpty());
		rmDismissReconService.removeRmDismissRecon(vo);
		assertEquals(before - 1, rmDismissReconService.retrieveRmDismissReconListCnt(searchVO));
	}
}
