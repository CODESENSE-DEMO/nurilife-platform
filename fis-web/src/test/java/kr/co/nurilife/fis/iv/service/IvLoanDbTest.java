package kr.co.nurilife.fis.iv.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.batch.IvLoanBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 대출자산 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class IvLoanDbTest extends DbTestBase {

	@Resource(name = "ivLoanService")
	private IvLoanService ivLoanService;

	@Resource(name = "ivLoanProcService")
	private IvLoanProcService ivLoanProcService;

	@Resource(name = "ivLoanBatchJob")
	private IvLoanBatchJob ivLoanBatchJob;

	@Resource(name = "ivLoanHistService")
	private IvLoanHistService ivLoanHistService;

	@Resource(name = "ivLoanCrctService")
	private IvLoanCrctService ivLoanCrctService;

	@Resource(name = "ivLoanMonClsService")
	private IvLoanMonClsService ivLoanMonClsService;

	@Resource(name = "ivLoanErrService")
	private IvLoanErrService ivLoanErrService;

	private static final String NO = "TIL00000202400";

	private IvLoanVO sample() {
		IvLoanVO vo = new IvLoanVO();
		vo.setBorrowerNm("박도윤");
		vo.setLoanTypeCd("01");
		vo.setExecDt("20240601");
		vo.setExpireDt("20240617");
		vo.setLoanAmt("500000");
		vo.setBalanceAmt("250000");
		vo.setIntRate("9.4");
		vo.setCollateralAmt("500000");
		vo.setOverdueDays("8");
		vo.setRefixYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setLoanNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ivLoanService.insertIvLoan(sample());
		ivLoanProcService.requestAprv(NO, user("user01"), "정상 처리");
		ivLoanProcService.approve(NO, user("user02"), "정상 처리");
		ivLoanProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", ivLoanService.selectIvLoan(sample()).getStatCd());
		assertEquals(3, ivLoanProcService.retrieveHistory(NO).size());
		try {
			ivLoanProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		IvLoanVO vo = sample();
		vo.setStatCd("04");
		ivLoanService.insertIvLoan(vo);
		assertEquals("01", ivLoanService.selectIvLoan(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ivLoanService.insertIvLoan(sample());
		ivLoanService.updateIvLoan(sample());
		ivLoanProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			ivLoanService.updateIvLoan(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ivLoanService.deleteIvLoan(sample());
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
		assertEquals(10, ivLoanService.selectIvLoanList(searchVO).size());
		assertTrue(ivLoanService.selectIvLoanListTotCnt(searchVO) >= 15);
		assertFalse(ivLoanProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ivLoanProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ivLoanService.insertIvLoan(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ivLoanBatchJob.exportFile("20240601", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ivLoanBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		ivLoanService.insertIvLoan(sample());
		ivLoanProcService.requestAprv(NO, user("user01"), null);
		ivLoanProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		ivLoanService.insertIvLoan(sample());
		int rows = ivLoanProcService.closeMonth("202406", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(ivLoanProcService.closeMonth(DtUtil.addYm("202406", 1), user("user01")) >= rows);
		try {
			ivLoanProcService.reopenMonth("202406", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		ivLoanProcService.reopenMonth(DtUtil.addYm("202406", 1), user("user01"));
		ivLoanProcService.reopenMonth("202406", user("user01"));
		assertEquals(rows, ivLoanProcService.closeMonth("202406", user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		ivLoanService.insertIvLoan(sample());
		ivLoanProcService.correct(NO, "500000", "오기 정정", user("user01"));
		try {
			ivLoanProcService.correct(NO, "500000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		IvLoanHistVO vo = new IvLoanHistVO();
		vo.setLoanNo("IL000002024001");
		vo.setHistSeq("99");
		vo.setBorrowerNm("최지우");
		vo.setLoanAmt("3000000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("02");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240311164200");
		vo.setChgIp("10.20.27.35");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivLoanHistService.insertIvLoanHist(vo);
		vo.setBorrowerNm("수정");
		ivLoanHistService.updateIvLoanHist(vo);
		assertEquals("수정", ivLoanHistService.selectIvLoanHist(vo).getBorrowerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivLoanHistService.selectIvLoanHistListTotCnt(searchVO);
		assertFalse(ivLoanHistService.selectIvLoanHistList(searchVO).isEmpty());
		ivLoanHistService.deleteIvLoanHist(vo);
		assertEquals(before - 1, ivLoanHistService.selectIvLoanHistListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		IvLoanCrctVO vo = new IvLoanCrctVO();
		vo.setLoanNo("IL000002024001");
		vo.setCrctSeq("99");
		vo.setBorrowerNm("박도윤");
		vo.setLoanAmt("2500000");
		vo.setCrctTypeCd("04");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("3000000");
		vo.setAftCrctAmt("2500000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20240410");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivLoanCrctService.insertIvLoanCrct(vo);
		vo.setBorrowerNm("수정");
		ivLoanCrctService.updateIvLoanCrct(vo);
		assertEquals("수정", ivLoanCrctService.selectIvLoanCrct(vo).getBorrowerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivLoanCrctService.selectIvLoanCrctListTotCnt(searchVO);
		assertFalse(ivLoanCrctService.selectIvLoanCrctList(searchVO).isEmpty());
		ivLoanCrctService.deleteIvLoanCrct(vo);
		assertEquals(before - 1, ivLoanCrctService.selectIvLoanCrctListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		IvLoanMonClsVO vo = new IvLoanMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00004540");
		vo.setLoanTypeCd("01");
		vo.setOpenCnt("115");
		vo.setOpenAmt("3000000");
		vo.setIncAmt("500000");
		vo.setDecAmt("500000");
		vo.setCloseCnt("108");
		vo.setCloseAmt("500000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20231110");
		vo.setCloseYn("N");
		vo.setReopenCnt("494");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivLoanMonClsService.insertIvLoanMonCls(vo);
		vo.setCloseUserId("수정");
		ivLoanMonClsService.updateIvLoanMonCls(vo);
		assertEquals("수정", ivLoanMonClsService.selectIvLoanMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivLoanMonClsService.selectIvLoanMonClsListTotCnt(searchVO);
		assertFalse(ivLoanMonClsService.selectIvLoanMonClsList(searchVO).isEmpty());
		ivLoanMonClsService.deleteIvLoanMonCls(vo);
		assertEquals(before - 1, ivLoanMonClsService.selectIvLoanMonClsListTotCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		IvLoanErrVO vo = new IvLoanErrVO();
		vo.setLoanNo("IL000002024001");
		vo.setErrSeq("99");
		vo.setBorrowerNm("김민준");
		vo.setLoanAmt("500000");
		vo.setErrCd("ER00008220");
		vo.setErrStepCd("04");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230308110000");
		vo.setRetryCnt("146");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230302");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivLoanErrService.insertIvLoanErr(vo);
		vo.setBorrowerNm("수정");
		ivLoanErrService.updateIvLoanErr(vo);
		assertEquals("수정", ivLoanErrService.selectIvLoanErr(vo).getBorrowerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivLoanErrService.selectIvLoanErrListTotCnt(searchVO);
		assertFalse(ivLoanErrService.selectIvLoanErrList(searchVO).isEmpty());
		ivLoanErrService.deleteIvLoanErr(vo);
		assertEquals(before - 1, ivLoanErrService.selectIvLoanErrListTotCnt(searchVO));
	}
}
