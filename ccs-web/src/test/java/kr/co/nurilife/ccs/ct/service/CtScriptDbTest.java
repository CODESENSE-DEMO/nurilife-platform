package kr.co.nurilife.ccs.ct.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.batch.CtScriptBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 상담스크립트 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CtScriptDbTest extends DbTestBase {

	@Resource(name = "ctScriptService")
	private CtScriptService ctScriptService;

	@Resource(name = "ctScriptProcService")
	private CtScriptProcService ctScriptProcService;

	@Resource(name = "ctScriptBatchJob")
	private CtScriptBatchJob ctScriptBatchJob;

	@Resource(name = "ctScriptHistService")
	private CtScriptHistService ctScriptHistService;

	@Resource(name = "ctScriptAprvService")
	private CtScriptAprvService ctScriptAprvService;

	@Resource(name = "ctScriptAtchService")
	private CtScriptAtchService ctScriptAtchService;

	@Resource(name = "ctScriptCrctService")
	private CtScriptCrctService ctScriptCrctService;

	private static final String NO = "TCS00000202400";

	private CtScriptVO sample() {
		CtScriptVO vo = new CtScriptVO();
		vo.setScriptNm("스크립트명 1");
		vo.setCategoryCd("05");
		vo.setScriptCn("스크립트내용 1");
		vo.setApplyStartDt("20230121");
		vo.setApplyEndDt("20230125");
		vo.setUseCnt("113");
		vo.setVersionNo("VE00005951");
		vo.setMandatoryYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setScriptNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ctScriptService.insertCtScript(sample());
		ctScriptProcService.allocate(NO, user("user01"), "정상 처리");
		ctScriptProcService.begin(NO, user("user01"), "정상 처리");
		ctScriptProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", ctScriptService.selectCtScript(sample()).getStatCd());
		assertEquals(3, ctScriptProcService.retrieveHistory(NO).size());
		try {
			ctScriptProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CtScriptVO vo = sample();
		vo.setStatCd("04");
		ctScriptService.insertCtScript(vo);
		assertEquals("01", ctScriptService.selectCtScript(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ctScriptService.insertCtScript(sample());
		ctScriptService.updateCtScript(sample());
		ctScriptProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			ctScriptService.updateCtScript(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ctScriptService.deleteCtScript(sample());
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
		assertEquals(10, ctScriptService.selectCtScriptList(searchVO).size());
		assertTrue(ctScriptService.selectCtScriptListTotCnt(searchVO) >= 15);
		assertFalse(ctScriptProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ctScriptProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ctScriptService.insertCtScript(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ctScriptBatchJob.exportFile("20230121", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ctScriptBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		ctScriptService.insertCtScript(sample());
		ctScriptProcService.correct(NO, "스크립트명 1", "오기 정정", user("user01"));
		try {
			ctScriptProcService.correct(NO, "스크립트명 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		ctScriptService.insertCtScript(sample());
		ctScriptProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			ctScriptProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		ctScriptProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CtScriptHistVO vo = new CtScriptHistVO();
		vo.setScriptNo("CS000002024001");
		vo.setHistSeq("99");
		vo.setScriptNm("스크립트명 1");
		vo.setApplyStartDt("20230214");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("02");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230204124800");
		vo.setChgIp("10.20.18.147");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctScriptHistService.insertCtScriptHist(vo);
		vo.setScriptNm("수정");
		ctScriptHistService.updateCtScriptHist(vo);
		assertEquals("수정", ctScriptHistService.selectCtScriptHist(vo).getScriptNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctScriptHistService.selectCtScriptHistListTotCnt(searchVO);
		assertFalse(ctScriptHistService.selectCtScriptHistList(searchVO).isEmpty());
		ctScriptHistService.deleteCtScriptHist(vo);
		assertEquals(before - 1, ctScriptHistService.selectCtScriptHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		CtScriptAprvVO vo = new CtScriptAprvVO();
		vo.setScriptNo("CS000002024001");
		vo.setAprvSeq("99");
		vo.setScriptNm("스크립트명 1");
		vo.setApplyStartDt("20230216");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20230208");
		vo.setAprvDt("20230215130500");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctScriptAprvService.insertCtScriptAprv(vo);
		vo.setScriptNm("수정");
		ctScriptAprvService.updateCtScriptAprv(vo);
		assertEquals("수정", ctScriptAprvService.selectCtScriptAprv(vo).getScriptNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctScriptAprvService.selectCtScriptAprvListTotCnt(searchVO);
		assertFalse(ctScriptAprvService.selectCtScriptAprvList(searchVO).isEmpty());
		ctScriptAprvService.deleteCtScriptAprv(vo);
		assertEquals(before - 1, ctScriptAprvService.selectCtScriptAprvListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		CtScriptAtchVO vo = new CtScriptAtchVO();
		vo.setScriptNo("CS000002024001");
		vo.setAtchSeq("99");
		vo.setScriptNm("스크립트명 1");
		vo.setApplyStartDt("20230201");
		vo.setAtchTypeCd("03");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00006270");
		vo.setFileSize("20");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230228");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctScriptAtchService.insertCtScriptAtch(vo);
		vo.setScriptNm("수정");
		ctScriptAtchService.updateCtScriptAtch(vo);
		assertEquals("수정", ctScriptAtchService.selectCtScriptAtch(vo).getScriptNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctScriptAtchService.selectCtScriptAtchListTotCnt(searchVO);
		assertFalse(ctScriptAtchService.selectCtScriptAtchList(searchVO).isEmpty());
		ctScriptAtchService.deleteCtScriptAtch(vo);
		assertEquals(before - 1, ctScriptAtchService.selectCtScriptAtchListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		CtScriptCrctVO vo = new CtScriptCrctVO();
		vo.setScriptNo("CS000002024001");
		vo.setCrctSeq("99");
		vo.setScriptNm("스크립트명 1");
		vo.setApplyStartDt("20231108");
		vo.setCrctTypeCd("05");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("3000000");
		vo.setAftCrctAmt("300000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20231125");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctScriptCrctService.insertCtScriptCrct(vo);
		vo.setScriptNm("수정");
		ctScriptCrctService.updateCtScriptCrct(vo);
		assertEquals("수정", ctScriptCrctService.selectCtScriptCrct(vo).getScriptNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctScriptCrctService.selectCtScriptCrctListTotCnt(searchVO);
		assertFalse(ctScriptCrctService.selectCtScriptCrctList(searchVO).isEmpty());
		ctScriptCrctService.deleteCtScriptCrct(vo);
		assertEquals(before - 1, ctScriptCrctService.selectCtScriptCrctListTotCnt(searchVO));
	}
}
