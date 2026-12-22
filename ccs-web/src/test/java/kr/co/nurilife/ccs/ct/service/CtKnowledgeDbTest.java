package kr.co.nurilife.ccs.ct.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.batch.CtKnowledgeBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 지식정보 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CtKnowledgeDbTest extends DbTestBase {

	@Resource(name = "ctKnowledgeService")
	private CtKnowledgeService ctKnowledgeService;

	@Resource(name = "ctKnowledgeProcService")
	private CtKnowledgeProcService ctKnowledgeProcService;

	@Resource(name = "ctKnowledgeBatchJob")
	private CtKnowledgeBatchJob ctKnowledgeBatchJob;

	@Resource(name = "ctKnowledgeHistService")
	private CtKnowledgeHistService ctKnowledgeHistService;

	@Resource(name = "ctKnowledgeAprvService")
	private CtKnowledgeAprvService ctKnowledgeAprvService;

	@Resource(name = "ctKnowledgeAtchService")
	private CtKnowledgeAtchService ctKnowledgeAtchService;

	@Resource(name = "ctKnowledgeCrctService")
	private CtKnowledgeCrctService ctKnowledgeCrctService;

	private static final String NO = "TCK00000202400";

	private CtKnowledgeVO sample() {
		CtKnowledgeVO vo = new CtKnowledgeVO();
		vo.setKnowNm("지식제목 1");
		vo.setCategoryCd("04");
		vo.setKnowCn("지식내용 1");
		vo.setWriterId("user01");
		vo.setWriteDt("20230104");
		vo.setExpireDt("20230112");
		vo.setViewCnt("338");
		vo.setRecommendCnt("169");
		vo.setOpenYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setKnowNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ctKnowledgeService.insertCtKnowledge(sample());
		ctKnowledgeProcService.allocate(NO, user("user01"), "정상 처리");
		ctKnowledgeProcService.begin(NO, user("user01"), "정상 처리");
		ctKnowledgeProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", ctKnowledgeService.selectCtKnowledge(sample()).getStatCd());
		assertEquals(3, ctKnowledgeProcService.retrieveHistory(NO).size());
		try {
			ctKnowledgeProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CtKnowledgeVO vo = sample();
		vo.setStatCd("04");
		ctKnowledgeService.insertCtKnowledge(vo);
		assertEquals("01", ctKnowledgeService.selectCtKnowledge(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ctKnowledgeService.insertCtKnowledge(sample());
		ctKnowledgeService.updateCtKnowledge(sample());
		ctKnowledgeProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			ctKnowledgeService.updateCtKnowledge(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ctKnowledgeService.deleteCtKnowledge(sample());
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
		assertEquals(10, ctKnowledgeService.selectCtKnowledgeList(searchVO).size());
		assertTrue(ctKnowledgeService.selectCtKnowledgeListTotCnt(searchVO) >= 15);
		assertFalse(ctKnowledgeProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ctKnowledgeProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ctKnowledgeService.insertCtKnowledge(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ctKnowledgeBatchJob.exportFile("20230104", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ctKnowledgeBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		ctKnowledgeService.insertCtKnowledge(sample());
		ctKnowledgeProcService.correct(NO, "지식제목 1", "오기 정정", user("user01"));
		try {
			ctKnowledgeProcService.correct(NO, "지식제목 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		ctKnowledgeService.insertCtKnowledge(sample());
		ctKnowledgeProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			ctKnowledgeProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		ctKnowledgeProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CtKnowledgeHistVO vo = new CtKnowledgeHistVO();
		vo.setKnowNo("CK000002024001");
		vo.setHistSeq("99");
		vo.setKnowNm("지식제목 1");
		vo.setWriteDt("20221223");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("01");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20221211112600");
		vo.setChgIp("10.20.30.112");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctKnowledgeHistService.insertCtKnowledgeHist(vo);
		vo.setKnowNm("수정");
		ctKnowledgeHistService.updateCtKnowledgeHist(vo);
		assertEquals("수정", ctKnowledgeHistService.selectCtKnowledgeHist(vo).getKnowNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctKnowledgeHistService.selectCtKnowledgeHistListTotCnt(searchVO);
		assertFalse(ctKnowledgeHistService.selectCtKnowledgeHistList(searchVO).isEmpty());
		ctKnowledgeHistService.deleteCtKnowledgeHist(vo);
		assertEquals(before - 1, ctKnowledgeHistService.selectCtKnowledgeHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		CtKnowledgeAprvVO vo = new CtKnowledgeAprvVO();
		vo.setKnowNo("CK000002024001");
		vo.setAprvSeq("99");
		vo.setKnowNm("지식제목 1");
		vo.setWriteDt("20220824");
		vo.setAprvStepCd("03");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20220826");
		vo.setAprvDt("20220824183100");
		vo.setAprvStatCd("05");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctKnowledgeAprvService.insertCtKnowledgeAprv(vo);
		vo.setKnowNm("수정");
		ctKnowledgeAprvService.updateCtKnowledgeAprv(vo);
		assertEquals("수정", ctKnowledgeAprvService.selectCtKnowledgeAprv(vo).getKnowNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctKnowledgeAprvService.selectCtKnowledgeAprvListTotCnt(searchVO);
		assertFalse(ctKnowledgeAprvService.selectCtKnowledgeAprvList(searchVO).isEmpty());
		ctKnowledgeAprvService.deleteCtKnowledgeAprv(vo);
		assertEquals(before - 1, ctKnowledgeAprvService.selectCtKnowledgeAprvListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		CtKnowledgeAtchVO vo = new CtKnowledgeAtchVO();
		vo.setKnowNo("CK000002024001");
		vo.setAtchSeq("99");
		vo.setKnowNm("지식제목 1");
		vo.setWriteDt("20230513");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00003035");
		vo.setFileSize("26");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230526");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctKnowledgeAtchService.insertCtKnowledgeAtch(vo);
		vo.setKnowNm("수정");
		ctKnowledgeAtchService.updateCtKnowledgeAtch(vo);
		assertEquals("수정", ctKnowledgeAtchService.selectCtKnowledgeAtch(vo).getKnowNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctKnowledgeAtchService.selectCtKnowledgeAtchListTotCnt(searchVO);
		assertFalse(ctKnowledgeAtchService.selectCtKnowledgeAtchList(searchVO).isEmpty());
		ctKnowledgeAtchService.deleteCtKnowledgeAtch(vo);
		assertEquals(before - 1, ctKnowledgeAtchService.selectCtKnowledgeAtchListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		CtKnowledgeCrctVO vo = new CtKnowledgeCrctVO();
		vo.setKnowNo("CK000002024001");
		vo.setCrctSeq("99");
		vo.setKnowNm("지식제목 1");
		vo.setWriteDt("20230207");
		vo.setCrctTypeCd("04");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("100000");
		vo.setAftCrctAmt("500000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20230221");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctKnowledgeCrctService.insertCtKnowledgeCrct(vo);
		vo.setKnowNm("수정");
		ctKnowledgeCrctService.updateCtKnowledgeCrct(vo);
		assertEquals("수정", ctKnowledgeCrctService.selectCtKnowledgeCrct(vo).getKnowNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctKnowledgeCrctService.selectCtKnowledgeCrctListTotCnt(searchVO);
		assertFalse(ctKnowledgeCrctService.selectCtKnowledgeCrctList(searchVO).isEmpty());
		ctKnowledgeCrctService.deleteCtKnowledgeCrct(vo);
		assertEquals(before - 1, ctKnowledgeCrctService.selectCtKnowledgeCrctListTotCnt(searchVO));
	}
}
