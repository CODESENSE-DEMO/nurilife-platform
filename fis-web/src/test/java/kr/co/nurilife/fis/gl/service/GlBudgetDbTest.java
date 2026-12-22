package kr.co.nurilife.fis.gl.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.batch.GlBudgetBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 예산 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class GlBudgetDbTest extends DbTestBase {

	@Resource(name = "glBudgetService")
	private GlBudgetService glBudgetService;

	@Resource(name = "glBudgetProcService")
	private GlBudgetProcService glBudgetProcService;

	@Resource(name = "glBudgetBatchJob")
	private GlBudgetBatchJob glBudgetBatchJob;

	@Resource(name = "glBudgetHistService")
	private GlBudgetHistService glBudgetHistService;

	@Resource(name = "glBudgetAprvService")
	private GlBudgetAprvService glBudgetAprvService;

	@Resource(name = "glBudgetMonClsService")
	private GlBudgetMonClsService glBudgetMonClsService;

	@Resource(name = "glBudgetCrctService")
	private GlBudgetCrctService glBudgetCrctService;

	private static final String NO = "TGB00000202400";

	private GlBudgetVO sample() {
		GlBudgetVO vo = new GlBudgetVO();
		vo.setBudgetYy("2023");
		vo.setDeptCd("DE00007799");
		vo.setAcctCd("GA000001");
		vo.setBudgetNm("예산명 1");
		vo.setOrgBudgetAmt("500000");
		vo.setAddBudgetAmt("3000000");
		vo.setUsedAmt("3000000");
		vo.setCtrlTypeCd("03");
		vo.setApplyDt("20230803");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setBudgetNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		glBudgetService.insertGlBudget(sample());
		glBudgetProcService.requestAprv(NO, user("user01"), "정상 처리");
		glBudgetProcService.approve(NO, user("user02"), "정상 처리");
		glBudgetProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", glBudgetService.selectGlBudget(sample()).getStatCd());
		assertEquals(3, glBudgetProcService.retrieveHistory(NO).size());
		try {
			glBudgetProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		GlBudgetVO vo = sample();
		vo.setStatCd("04");
		glBudgetService.insertGlBudget(vo);
		assertEquals("01", glBudgetService.selectGlBudget(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		glBudgetService.insertGlBudget(sample());
		glBudgetService.updateGlBudget(sample());
		glBudgetProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			glBudgetService.updateGlBudget(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			glBudgetService.deleteGlBudget(sample());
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
		assertEquals(10, glBudgetService.selectGlBudgetList(searchVO).size());
		assertTrue(glBudgetService.selectGlBudgetListTotCnt(searchVO) >= 15);
		assertFalse(glBudgetProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(glBudgetProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		glBudgetService.insertGlBudget(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = glBudgetBatchJob.exportFile("20230803", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = glBudgetBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		glBudgetService.insertGlBudget(sample());
		glBudgetProcService.requestAprv(NO, user("user01"), null);
		glBudgetProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		glBudgetService.insertGlBudget(sample());
		int rows = glBudgetProcService.closeMonth("202308", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(glBudgetProcService.closeMonth(DtUtil.addYm("202308", 1), user("user01")) >= rows);
		try {
			glBudgetProcService.reopenMonth("202308", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		glBudgetProcService.reopenMonth(DtUtil.addYm("202308", 1), user("user01"));
		glBudgetProcService.reopenMonth("202308", user("user01"));
		assertEquals(rows, glBudgetProcService.closeMonth("202308", user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		glBudgetService.insertGlBudget(sample());
		glBudgetProcService.correct(NO, "500000", "오기 정정", user("user01"));
		try {
			glBudgetProcService.correct(NO, "500000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		GlBudgetHistVO vo = new GlBudgetHistVO();
		vo.setBudgetNo("GB000002024001");
		vo.setHistSeq("99");
		vo.setBudgetNm("예산명 1");
		vo.setOrgBudgetAmt("2500000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("05");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230415145000");
		vo.setChgIp("10.20.18.112");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glBudgetHistService.insertGlBudgetHist(vo);
		vo.setBudgetNm("수정");
		glBudgetHistService.updateGlBudgetHist(vo);
		assertEquals("수정", glBudgetHistService.selectGlBudgetHist(vo).getBudgetNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glBudgetHistService.selectGlBudgetHistListTotCnt(searchVO);
		assertFalse(glBudgetHistService.selectGlBudgetHistList(searchVO).isEmpty());
		glBudgetHistService.deleteGlBudgetHist(vo);
		assertEquals(before - 1, glBudgetHistService.selectGlBudgetHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		GlBudgetAprvVO vo = new GlBudgetAprvVO();
		vo.setBudgetNo("GB000002024001");
		vo.setAprvSeq("99");
		vo.setBudgetNm("예산명 1");
		vo.setOrgBudgetAmt("1000000");
		vo.setAprvStepCd("01");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20220304");
		vo.setAprvDt("20220310105900");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glBudgetAprvService.insertGlBudgetAprv(vo);
		vo.setBudgetNm("수정");
		glBudgetAprvService.updateGlBudgetAprv(vo);
		assertEquals("수정", glBudgetAprvService.selectGlBudgetAprv(vo).getBudgetNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glBudgetAprvService.selectGlBudgetAprvListTotCnt(searchVO);
		assertFalse(glBudgetAprvService.selectGlBudgetAprvList(searchVO).isEmpty());
		glBudgetAprvService.deleteGlBudgetAprv(vo);
		assertEquals(before - 1, glBudgetAprvService.selectGlBudgetAprvListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		GlBudgetMonClsVO vo = new GlBudgetMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00007762");
		vo.setCtrlTypeCd("03");
		vo.setOpenCnt("481");
		vo.setOpenAmt("3000000");
		vo.setIncAmt("300000");
		vo.setDecAmt("100000");
		vo.setCloseCnt("44");
		vo.setCloseAmt("2500000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20240706");
		vo.setCloseYn("Y");
		vo.setReopenCnt("31");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glBudgetMonClsService.insertGlBudgetMonCls(vo);
		vo.setCloseUserId("수정");
		glBudgetMonClsService.updateGlBudgetMonCls(vo);
		assertEquals("수정", glBudgetMonClsService.selectGlBudgetMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glBudgetMonClsService.selectGlBudgetMonClsListTotCnt(searchVO);
		assertFalse(glBudgetMonClsService.selectGlBudgetMonClsList(searchVO).isEmpty());
		glBudgetMonClsService.deleteGlBudgetMonCls(vo);
		assertEquals(before - 1, glBudgetMonClsService.selectGlBudgetMonClsListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		GlBudgetCrctVO vo = new GlBudgetCrctVO();
		vo.setBudgetNo("GB000002024001");
		vo.setCrctSeq("99");
		vo.setBudgetNm("예산명 1");
		vo.setOrgBudgetAmt("2500000");
		vo.setCrctTypeCd("02");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("500000");
		vo.setAftCrctAmt("300000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220408");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glBudgetCrctService.insertGlBudgetCrct(vo);
		vo.setBudgetNm("수정");
		glBudgetCrctService.updateGlBudgetCrct(vo);
		assertEquals("수정", glBudgetCrctService.selectGlBudgetCrct(vo).getBudgetNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glBudgetCrctService.selectGlBudgetCrctListTotCnt(searchVO);
		assertFalse(glBudgetCrctService.selectGlBudgetCrctList(searchVO).isEmpty());
		glBudgetCrctService.deleteGlBudgetCrct(vo);
		assertEquals(before - 1, glBudgetCrctService.selectGlBudgetCrctListTotCnt(searchVO));
	}
}
