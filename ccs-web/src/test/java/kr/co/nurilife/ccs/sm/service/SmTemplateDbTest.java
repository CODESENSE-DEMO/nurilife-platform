package kr.co.nurilife.ccs.sm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.batch.SmTemplateBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 메시지템플릿 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class SmTemplateDbTest extends DbTestBase {

	@Resource(name = "smTemplateService")
	private SmTemplateService smTemplateService;

	@Resource(name = "smTemplateProcService")
	private SmTemplateProcService smTemplateProcService;

	@Resource(name = "smTemplateBatchJob")
	private SmTemplateBatchJob smTemplateBatchJob;

	@Resource(name = "smTemplateHistService")
	private SmTemplateHistService smTemplateHistService;

	@Resource(name = "smTemplateAprvService")
	private SmTemplateAprvService smTemplateAprvService;

	@Resource(name = "smTemplateAtchService")
	private SmTemplateAtchService smTemplateAtchService;

	@Resource(name = "smTemplateCrctService")
	private SmTemplateCrctService smTemplateCrctService;

	private static final String NO = "TST00000202400";

	private SmTemplateVO sample() {
		SmTemplateVO vo = new SmTemplateVO();
		vo.setTemplateNm("템플릿명 1");
		vo.setChannelCd("02");
		vo.setTemplateCn("템플릿내용 1");
		vo.setVarCnt("338");
		vo.setApplyDt("20220305");
		vo.setKakaoKey("KA00004612");
		vo.setReplaceYn("Y");
		vo.setMaxByte("14");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setTemplateNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		smTemplateService.insertSmTemplate(sample());
		smTemplateProcService.allocate(NO, user("user01"), "정상 처리");
		smTemplateProcService.begin(NO, user("user01"), "정상 처리");
		smTemplateProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", smTemplateService.selectSmTemplate(sample()).getStatCd());
		assertEquals(3, smTemplateProcService.retrieveHistory(NO).size());
		try {
			smTemplateProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		SmTemplateVO vo = sample();
		vo.setStatCd("04");
		smTemplateService.insertSmTemplate(vo);
		assertEquals("01", smTemplateService.selectSmTemplate(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		smTemplateService.insertSmTemplate(sample());
		smTemplateService.updateSmTemplate(sample());
		smTemplateProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			smTemplateService.updateSmTemplate(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			smTemplateService.deleteSmTemplate(sample());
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
		assertEquals(10, smTemplateService.selectSmTemplateList(searchVO).size());
		assertTrue(smTemplateService.selectSmTemplateListTotCnt(searchVO) >= 15);
		assertFalse(smTemplateProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(smTemplateProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		smTemplateService.insertSmTemplate(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = smTemplateBatchJob.exportFile("20220305", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = smTemplateBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		smTemplateService.insertSmTemplate(sample());
		smTemplateProcService.correct(NO, "템플릿명 1", "오기 정정", user("user01"));
		try {
			smTemplateProcService.correct(NO, "템플릿명 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		smTemplateService.insertSmTemplate(sample());
		smTemplateProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			smTemplateProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		smTemplateProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		SmTemplateHistVO vo = new SmTemplateHistVO();
		vo.setTemplateNo("ST000002024001");
		vo.setHistSeq("99");
		vo.setTemplateNm("템플릿명 1");
		vo.setApplyDt("20230408");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("05");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230406132000");
		vo.setChgIp("10.20.18.192");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smTemplateHistService.insertSmTemplateHist(vo);
		vo.setTemplateNm("수정");
		smTemplateHistService.updateSmTemplateHist(vo);
		assertEquals("수정", smTemplateHistService.selectSmTemplateHist(vo).getTemplateNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smTemplateHistService.selectSmTemplateHistListTotCnt(searchVO);
		assertFalse(smTemplateHistService.selectSmTemplateHistList(searchVO).isEmpty());
		smTemplateHistService.deleteSmTemplateHist(vo);
		assertEquals(before - 1, smTemplateHistService.selectSmTemplateHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		SmTemplateAprvVO vo = new SmTemplateAprvVO();
		vo.setTemplateNo("ST000002024001");
		vo.setAprvSeq("99");
		vo.setTemplateNm("템플릿명 1");
		vo.setApplyDt("20230623");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20230618");
		vo.setAprvDt("20230601102700");
		vo.setAprvStatCd("04");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smTemplateAprvService.insertSmTemplateAprv(vo);
		vo.setTemplateNm("수정");
		smTemplateAprvService.updateSmTemplateAprv(vo);
		assertEquals("수정", smTemplateAprvService.selectSmTemplateAprv(vo).getTemplateNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smTemplateAprvService.selectSmTemplateAprvListTotCnt(searchVO);
		assertFalse(smTemplateAprvService.selectSmTemplateAprvList(searchVO).isEmpty());
		smTemplateAprvService.deleteSmTemplateAprv(vo);
		assertEquals(before - 1, smTemplateAprvService.selectSmTemplateAprvListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		SmTemplateAtchVO vo = new SmTemplateAtchVO();
		vo.setTemplateNo("ST000002024001");
		vo.setAtchSeq("99");
		vo.setTemplateNm("템플릿명 1");
		vo.setApplyDt("20241013");
		vo.setAtchTypeCd("04");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00002819");
		vo.setFileSize("22");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20241003");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smTemplateAtchService.insertSmTemplateAtch(vo);
		vo.setTemplateNm("수정");
		smTemplateAtchService.updateSmTemplateAtch(vo);
		assertEquals("수정", smTemplateAtchService.selectSmTemplateAtch(vo).getTemplateNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smTemplateAtchService.selectSmTemplateAtchListTotCnt(searchVO);
		assertFalse(smTemplateAtchService.selectSmTemplateAtchList(searchVO).isEmpty());
		smTemplateAtchService.deleteSmTemplateAtch(vo);
		assertEquals(before - 1, smTemplateAtchService.selectSmTemplateAtchListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		SmTemplateCrctVO vo = new SmTemplateCrctVO();
		vo.setTemplateNo("ST000002024001");
		vo.setCrctSeq("99");
		vo.setTemplateNm("템플릿명 1");
		vo.setApplyDt("20230228");
		vo.setCrctTypeCd("02");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("300000");
		vo.setAftCrctAmt("2500000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20230218");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smTemplateCrctService.insertSmTemplateCrct(vo);
		vo.setTemplateNm("수정");
		smTemplateCrctService.updateSmTemplateCrct(vo);
		assertEquals("수정", smTemplateCrctService.selectSmTemplateCrct(vo).getTemplateNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smTemplateCrctService.selectSmTemplateCrctListTotCnt(searchVO);
		assertFalse(smTemplateCrctService.selectSmTemplateCrctList(searchVO).isEmpty());
		smTemplateCrctService.deleteSmTemplateCrct(vo);
		assertEquals(before - 1, smTemplateCrctService.selectSmTemplateCrctListTotCnt(searchVO));
	}
}
