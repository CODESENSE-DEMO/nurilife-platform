package kr.co.nurilife.ccs.qa.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.batch.QaEvaluationBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 상담품질평가 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class QaEvaluationDbTest extends DbTestBase {

	@Resource(name = "qaEvaluationService")
	private QaEvaluationService qaEvaluationService;

	@Resource(name = "qaEvaluationProcService")
	private QaEvaluationProcService qaEvaluationProcService;

	@Resource(name = "qaEvaluationBatchJob")
	private QaEvaluationBatchJob qaEvaluationBatchJob;

	@Resource(name = "qaEvaluationHistService")
	private QaEvaluationHistService qaEvaluationHistService;

	@Resource(name = "qaEvaluationAprvService")
	private QaEvaluationAprvService qaEvaluationAprvService;

	@Resource(name = "qaEvaluationDtlService")
	private QaEvaluationDtlService qaEvaluationDtlService;

	@Resource(name = "qaEvaluationMonClsService")
	private QaEvaluationMonClsService qaEvaluationMonClsService;

	private static final String NO = "TQE00000202400";

	private QaEvaluationVO sample() {
		QaEvaluationVO vo = new QaEvaluationVO();
		vo.setEvalYm("202306");
		vo.setAgentId("user01");
		vo.setAgentNm("김민준");
		vo.setCallNo("CIC00002024001");
		vo.setEvalDt("20230620");
		vo.setScoreTot("67");
		vo.setScoreScript("29");
		vo.setScoreKind("17");
		vo.setScoreSkill("21");
		vo.setEvaluatorId("user01");
		vo.setObjectionYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setEvalNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		qaEvaluationService.insertQaEvaluation(sample());
		qaEvaluationProcService.allocate(NO, user("user01"), "정상 처리");
		qaEvaluationProcService.begin(NO, user("user01"), "정상 처리");
		qaEvaluationProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", qaEvaluationService.selectQaEvaluation(sample()).getStatCd());
		assertEquals(3, qaEvaluationProcService.retrieveHistory(NO).size());
		try {
			qaEvaluationProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		QaEvaluationVO vo = sample();
		vo.setStatCd("04");
		qaEvaluationService.insertQaEvaluation(vo);
		assertEquals("01", qaEvaluationService.selectQaEvaluation(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		qaEvaluationService.insertQaEvaluation(sample());
		qaEvaluationService.updateQaEvaluation(sample());
		qaEvaluationProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			qaEvaluationService.updateQaEvaluation(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			qaEvaluationService.deleteQaEvaluation(sample());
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
		assertEquals(10, qaEvaluationService.selectQaEvaluationList(searchVO).size());
		assertTrue(qaEvaluationService.selectQaEvaluationListTotCnt(searchVO) >= 15);
		assertFalse(qaEvaluationProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(qaEvaluationProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		qaEvaluationService.insertQaEvaluation(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = qaEvaluationBatchJob.exportFile("20230620", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = qaEvaluationBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 월마감과_해제() throws Exception {
		qaEvaluationService.insertQaEvaluation(sample());
		int rows = qaEvaluationProcService.closeMonth("202306", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(qaEvaluationProcService.closeMonth(DtUtil.addYm("202306", 1), user("user01")) >= rows);
		try {
			qaEvaluationProcService.reopenMonth("202306", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		qaEvaluationProcService.reopenMonth(DtUtil.addYm("202306", 1), user("user01"));
		qaEvaluationProcService.reopenMonth("202306", user("user01"));
		assertEquals(rows, qaEvaluationProcService.closeMonth("202306", user("user01")));
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		qaEvaluationService.insertQaEvaluation(sample());
		qaEvaluationProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			qaEvaluationProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		qaEvaluationProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		QaEvaluationHistVO vo = new QaEvaluationHistVO();
		vo.setEvalNo("QE000002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("김민준");
		vo.setEvalDt("20220117");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("01");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220115182600");
		vo.setChgIp("10.20.8.246");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		qaEvaluationHistService.insertQaEvaluationHist(vo);
		vo.setAgentNm("수정");
		qaEvaluationHistService.updateQaEvaluationHist(vo);
		assertEquals("수정", qaEvaluationHistService.selectQaEvaluationHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = qaEvaluationHistService.selectQaEvaluationHistListTotCnt(searchVO);
		assertFalse(qaEvaluationHistService.selectQaEvaluationHistList(searchVO).isEmpty());
		qaEvaluationHistService.deleteQaEvaluationHist(vo);
		assertEquals(before - 1, qaEvaluationHistService.selectQaEvaluationHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		QaEvaluationAprvVO vo = new QaEvaluationAprvVO();
		vo.setEvalNo("QE000002024001");
		vo.setAprvSeq("99");
		vo.setAgentNm("이서연");
		vo.setEvalDt("20241222");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("이서연");
		vo.setReqUserId("user01");
		vo.setReqDt("20241207");
		vo.setAprvDt("20241202155400");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		qaEvaluationAprvService.insertQaEvaluationAprv(vo);
		vo.setAgentNm("수정");
		qaEvaluationAprvService.updateQaEvaluationAprv(vo);
		assertEquals("수정", qaEvaluationAprvService.selectQaEvaluationAprv(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = qaEvaluationAprvService.selectQaEvaluationAprvListTotCnt(searchVO);
		assertFalse(qaEvaluationAprvService.selectQaEvaluationAprvList(searchVO).isEmpty());
		qaEvaluationAprvService.deleteQaEvaluationAprv(vo);
		assertEquals(before - 1, qaEvaluationAprvService.selectQaEvaluationAprvListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		QaEvaluationDtlVO vo = new QaEvaluationDtlVO();
		vo.setEvalNo("QE000002024001");
		vo.setDtlSeq("99");
		vo.setAgentNm("최지우");
		vo.setEvalDt("20240726");
		vo.setItemCd("IT00003818");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("01");
		vo.setItemQty("12");
		vo.setUnitAmt("2500000");
		vo.setDtlAmt("2500000");
		vo.setMgmtNo("MG00005461");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		qaEvaluationDtlService.insertQaEvaluationDtl(vo);
		vo.setAgentNm("수정");
		qaEvaluationDtlService.updateQaEvaluationDtl(vo);
		assertEquals("수정", qaEvaluationDtlService.selectQaEvaluationDtl(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = qaEvaluationDtlService.selectQaEvaluationDtlListTotCnt(searchVO);
		assertFalse(qaEvaluationDtlService.selectQaEvaluationDtlList(searchVO).isEmpty());
		qaEvaluationDtlService.deleteQaEvaluationDtl(vo);
		assertEquals(before - 1, qaEvaluationDtlService.selectQaEvaluationDtlListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		QaEvaluationMonClsVO vo = new QaEvaluationMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00002203");
		vo.setSumGubunCd("01");
		vo.setOpenCnt("113");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("300000");
		vo.setDecAmt("100000");
		vo.setCloseCnt("390");
		vo.setCloseAmt("100000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20240421");
		vo.setCloseYn("N");
		vo.setReopenCnt("450");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		qaEvaluationMonClsService.insertQaEvaluationMonCls(vo);
		vo.setCloseUserId("수정");
		qaEvaluationMonClsService.updateQaEvaluationMonCls(vo);
		assertEquals("수정", qaEvaluationMonClsService.selectQaEvaluationMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = qaEvaluationMonClsService.selectQaEvaluationMonClsListTotCnt(searchVO);
		assertFalse(qaEvaluationMonClsService.selectQaEvaluationMonClsList(searchVO).isEmpty());
		qaEvaluationMonClsService.deleteQaEvaluationMonCls(vo);
		assertEquals(before - 1, qaEvaluationMonClsService.selectQaEvaluationMonClsListTotCnt(searchVO));
	}
}
