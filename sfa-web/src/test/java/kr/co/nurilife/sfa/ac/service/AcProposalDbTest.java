package kr.co.nurilife.sfa.ac.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.batch.AcProposalBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 가입설계 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class AcProposalDbTest extends DbTestBase {

	@Resource(name = "acProposalService")
	private AcProposalService acProposalService;

	@Resource(name = "acProposalProcService")
	private AcProposalProcService acProposalProcService;

	@Resource(name = "acProposalBatchJob")
	private AcProposalBatchJob acProposalBatchJob;

	@Resource(name = "acProposalHistService")
	private AcProposalHistService acProposalHistService;

	@Resource(name = "acProposalDtlService")
	private AcProposalDtlService acProposalDtlService;

	@Resource(name = "acProposalAtchService")
	private AcProposalAtchService acProposalAtchService;

	@Resource(name = "acProposalAprvService")
	private AcProposalAprvService acProposalAprvService;

	private static final String NO = "TAP00000202400";

	private AcProposalVO sample() {
		AcProposalVO vo = new AcProposalVO();
		vo.setAgentCd("AG008856");
		vo.setCustNo("CU00007517");
		vo.setCustNm("이서연");
		vo.setProdCd("PR672");
		vo.setProposalDt("20221203");
		vo.setValidEndDt("20221215");
		vo.setSumAssuredAmt("2500000");
		vo.setPremiumAmt("500000");
		vo.setPayCycleCd("01");
		vo.setSignYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setProposalNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		acProposalService.registAcProposal(sample());
		acProposalProcService.assign(NO, user("user01"), "정상 처리");
		acProposalProcService.start(NO, user("user01"), "정상 처리");
		acProposalProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", acProposalService.retrieveAcProposal(sample()).getStatCd());
		assertEquals(3, acProposalProcService.retrieveHistory(NO).size());
		try {
			acProposalProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		AcProposalVO vo = sample();
		vo.setStatCd("04");
		acProposalService.registAcProposal(vo);
		assertEquals("01", acProposalService.retrieveAcProposal(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		acProposalService.registAcProposal(sample());
		acProposalService.modifyAcProposal(sample());
		acProposalProcService.assign(NO, user("user01"), "정상 처리");
		try {
			acProposalService.modifyAcProposal(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			acProposalService.removeAcProposal(sample());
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
		assertEquals(10, acProposalService.retrieveAcProposalList(searchVO).size());
		assertTrue(acProposalService.retrieveAcProposalListCnt(searchVO) >= 15);
		assertFalse(acProposalProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(acProposalProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		acProposalService.registAcProposal(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = acProposalBatchJob.exportFile("20221203", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = acProposalBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		acProposalService.registAcProposal(sample());
		acProposalProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			acProposalProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		acProposalProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		AcProposalHistVO vo = new AcProposalHistVO();
		vo.setProposalNo("AP000002024001");
		vo.setHistSeq("99");
		vo.setCustNm("박도윤");
		vo.setSumAssuredAmt("500000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("03");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20231011141700");
		vo.setChgIp("10.20.12.183");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acProposalHistService.registAcProposalHist(vo);
		vo.setCustNm("수정");
		acProposalHistService.modifyAcProposalHist(vo);
		assertEquals("수정", acProposalHistService.retrieveAcProposalHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acProposalHistService.retrieveAcProposalHistListCnt(searchVO);
		assertFalse(acProposalHistService.retrieveAcProposalHistList(searchVO).isEmpty());
		acProposalHistService.removeAcProposalHist(vo);
		assertEquals(before - 1, acProposalHistService.retrieveAcProposalHistListCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		AcProposalDtlVO vo = new AcProposalDtlVO();
		vo.setProposalNo("AP000002024001");
		vo.setDtlSeq("99");
		vo.setCustNm("최지우");
		vo.setSumAssuredAmt("300000");
		vo.setItemCd("IT00000954");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("02");
		vo.setItemQty("137");
		vo.setUnitAmt("1000000");
		vo.setDtlAmt("2500000");
		vo.setMgmtNo("MG00007357");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acProposalDtlService.registAcProposalDtl(vo);
		vo.setCustNm("수정");
		acProposalDtlService.modifyAcProposalDtl(vo);
		assertEquals("수정", acProposalDtlService.retrieveAcProposalDtl(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acProposalDtlService.retrieveAcProposalDtlListCnt(searchVO);
		assertFalse(acProposalDtlService.retrieveAcProposalDtlList(searchVO).isEmpty());
		acProposalDtlService.removeAcProposalDtl(vo);
		assertEquals(before - 1, acProposalDtlService.retrieveAcProposalDtlListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		AcProposalAtchVO vo = new AcProposalAtchVO();
		vo.setProposalNo("AP000002024001");
		vo.setAtchSeq("99");
		vo.setCustNm("이서연");
		vo.setSumAssuredAmt("100000");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00004537");
		vo.setFileSize("21");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20240515");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acProposalAtchService.registAcProposalAtch(vo);
		vo.setCustNm("수정");
		acProposalAtchService.modifyAcProposalAtch(vo);
		assertEquals("수정", acProposalAtchService.retrieveAcProposalAtch(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acProposalAtchService.retrieveAcProposalAtchListCnt(searchVO);
		assertFalse(acProposalAtchService.retrieveAcProposalAtchList(searchVO).isEmpty());
		acProposalAtchService.removeAcProposalAtch(vo);
		assertEquals(before - 1, acProposalAtchService.retrieveAcProposalAtchListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		AcProposalAprvVO vo = new AcProposalAprvVO();
		vo.setProposalNo("AP000002024001");
		vo.setAprvSeq("99");
		vo.setCustNm("박도윤");
		vo.setSumAssuredAmt("3000000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("이서연");
		vo.setReqUserId("user01");
		vo.setReqDt("20220509");
		vo.setAprvDt("20220523143000");
		vo.setAprvStatCd("04");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acProposalAprvService.registAcProposalAprv(vo);
		vo.setCustNm("수정");
		acProposalAprvService.modifyAcProposalAprv(vo);
		assertEquals("수정", acProposalAprvService.retrieveAcProposalAprv(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acProposalAprvService.retrieveAcProposalAprvListCnt(searchVO);
		assertFalse(acProposalAprvService.retrieveAcProposalAprvList(searchVO).isEmpty());
		acProposalAprvService.removeAcProposalAprv(vo);
		assertEquals(before - 1, acProposalAprvService.retrieveAcProposalAprvListCnt(searchVO));
	}
}
