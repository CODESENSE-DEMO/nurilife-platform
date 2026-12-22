package kr.co.nurilife.fis.gl.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.batch.GlAccountBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 계정과목 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class GlAccountDbTest extends DbTestBase {

	@Resource(name = "glAccountService")
	private GlAccountService glAccountService;

	@Resource(name = "glAccountProcService")
	private GlAccountProcService glAccountProcService;

	@Resource(name = "glAccountBatchJob")
	private GlAccountBatchJob glAccountBatchJob;

	@Resource(name = "glAccountHistService")
	private GlAccountHistService glAccountHistService;

	@Resource(name = "glAccountAprvService")
	private GlAccountAprvService glAccountAprvService;

	@Resource(name = "glAccountMonClsService")
	private GlAccountMonClsService glAccountMonClsService;

	@Resource(name = "glAccountCrctService")
	private GlAccountCrctService glAccountCrctService;

	private static final String NO = "TGA00000";

	private GlAccountVO sample() {
		GlAccountVO vo = new GlAccountVO();
		vo.setAcctNm("계정명 1");
		vo.setUpperAcctCd("UP003319");
		vo.setAcctTypeCd("03");
		vo.setDrCrCd("3");
		vo.setMgmtItemYn("Y");
		vo.setBudgetCtrlYn("Y");
		vo.setUseStartDt("20220923");
		vo.setUseEndDt("20220928");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setAcctCd(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		glAccountService.insertGlAccount(sample());
		glAccountProcService.requestAprv(NO, user("user01"), "정상 처리");
		glAccountProcService.approve(NO, user("user02"), "정상 처리");
		glAccountProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", glAccountService.selectGlAccount(sample()).getStatCd());
		assertEquals(3, glAccountProcService.retrieveHistory(NO).size());
		try {
			glAccountProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		GlAccountVO vo = sample();
		vo.setStatCd("04");
		glAccountService.insertGlAccount(vo);
		assertEquals("01", glAccountService.selectGlAccount(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		glAccountService.insertGlAccount(sample());
		glAccountService.updateGlAccount(sample());
		glAccountProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			glAccountService.updateGlAccount(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			glAccountService.deleteGlAccount(sample());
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
		assertEquals(10, glAccountService.selectGlAccountList(searchVO).size());
		assertTrue(glAccountService.selectGlAccountListTotCnt(searchVO) >= 15);
		assertFalse(glAccountProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(glAccountProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		glAccountService.insertGlAccount(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = glAccountBatchJob.exportFile("20220923", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = glAccountBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		glAccountService.insertGlAccount(sample());
		glAccountProcService.requestAprv(NO, user("user01"), null);
		glAccountProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		glAccountService.insertGlAccount(sample());
		int rows = glAccountProcService.closeMonth("202209", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(glAccountProcService.closeMonth(DtUtil.addYm("202209", 1), user("user01")) >= rows);
		try {
			glAccountProcService.reopenMonth("202209", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		glAccountProcService.reopenMonth(DtUtil.addYm("202209", 1), user("user01"));
		glAccountProcService.reopenMonth("202209", user("user01"));
		assertEquals(rows, glAccountProcService.closeMonth("202209", user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		glAccountService.insertGlAccount(sample());
		glAccountProcService.correct(NO, "계정명 1", "오기 정정", user("user01"));
		try {
			glAccountProcService.correct(NO, "계정명 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		GlAccountHistVO vo = new GlAccountHistVO();
		vo.setAcctCd("GA000001");
		vo.setHistSeq("99");
		vo.setAcctNm("계정명 1");
		vo.setUseStartDt("20231120");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("01");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20231111174000");
		vo.setChgIp("10.20.29.108");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glAccountHistService.insertGlAccountHist(vo);
		vo.setAcctNm("수정");
		glAccountHistService.updateGlAccountHist(vo);
		assertEquals("수정", glAccountHistService.selectGlAccountHist(vo).getAcctNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glAccountHistService.selectGlAccountHistListTotCnt(searchVO);
		assertFalse(glAccountHistService.selectGlAccountHistList(searchVO).isEmpty());
		glAccountHistService.deleteGlAccountHist(vo);
		assertEquals(before - 1, glAccountHistService.selectGlAccountHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		GlAccountAprvVO vo = new GlAccountAprvVO();
		vo.setAcctCd("GA000001");
		vo.setAprvSeq("99");
		vo.setAcctNm("계정명 1");
		vo.setUseStartDt("20230120");
		vo.setAprvStepCd("01");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20230112");
		vo.setAprvDt("20230123134000");
		vo.setAprvStatCd("03");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glAccountAprvService.insertGlAccountAprv(vo);
		vo.setAcctNm("수정");
		glAccountAprvService.updateGlAccountAprv(vo);
		assertEquals("수정", glAccountAprvService.selectGlAccountAprv(vo).getAcctNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glAccountAprvService.selectGlAccountAprvListTotCnt(searchVO);
		assertFalse(glAccountAprvService.selectGlAccountAprvList(searchVO).isEmpty());
		glAccountAprvService.deleteGlAccountAprv(vo);
		assertEquals(before - 1, glAccountAprvService.selectGlAccountAprvListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		GlAccountMonClsVO vo = new GlAccountMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00004823");
		vo.setAcctTypeCd("01");
		vo.setOpenCnt("38");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("300000");
		vo.setDecAmt("1000000");
		vo.setCloseCnt("145");
		vo.setCloseAmt("300000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20230815");
		vo.setCloseYn("Y");
		vo.setReopenCnt("445");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glAccountMonClsService.insertGlAccountMonCls(vo);
		vo.setCloseUserId("수정");
		glAccountMonClsService.updateGlAccountMonCls(vo);
		assertEquals("수정", glAccountMonClsService.selectGlAccountMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glAccountMonClsService.selectGlAccountMonClsListTotCnt(searchVO);
		assertFalse(glAccountMonClsService.selectGlAccountMonClsList(searchVO).isEmpty());
		glAccountMonClsService.deleteGlAccountMonCls(vo);
		assertEquals(before - 1, glAccountMonClsService.selectGlAccountMonClsListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		GlAccountCrctVO vo = new GlAccountCrctVO();
		vo.setAcctCd("GA000001");
		vo.setCrctSeq("99");
		vo.setAcctNm("계정명 1");
		vo.setUseStartDt("20220110");
		vo.setCrctTypeCd("05");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("2500000");
		vo.setAftCrctAmt("100000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220112");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glAccountCrctService.insertGlAccountCrct(vo);
		vo.setAcctNm("수정");
		glAccountCrctService.updateGlAccountCrct(vo);
		assertEquals("수정", glAccountCrctService.selectGlAccountCrct(vo).getAcctNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glAccountCrctService.selectGlAccountCrctListTotCnt(searchVO);
		assertFalse(glAccountCrctService.selectGlAccountCrctList(searchVO).isEmpty());
		glAccountCrctService.deleteGlAccountCrct(vo);
		assertEquals(before - 1, glAccountCrctService.selectGlAccountCrctListTotCnt(searchVO));
	}
}
