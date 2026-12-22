package kr.co.nurilife.cpt.py.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.batch.PyOnlinePayBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 온라인납입 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class PyOnlinePayDbTest extends DbTestBase {

	@Resource(name = "pyOnlinePayService")
	private PyOnlinePayService pyOnlinePayService;

	@Resource(name = "pyOnlinePayProcService")
	private PyOnlinePayProcService pyOnlinePayProcService;

	@Resource(name = "pyOnlinePayBatchJob")
	private PyOnlinePayBatchJob pyOnlinePayBatchJob;

	@Resource(name = "pyOnlinePayHistService")
	private PyOnlinePayHistService pyOnlinePayHistService;

	@Resource(name = "pyOnlinePayReconService")
	private PyOnlinePayReconService pyOnlinePayReconService;

	@Resource(name = "pyOnlinePayErrService")
	private PyOnlinePayErrService pyOnlinePayErrService;

	@Resource(name = "pyOnlinePayDaySumService")
	private PyOnlinePayDaySumService pyOnlinePayDaySumService;

	private static final String NO = "TPOP00002024001";

	private PyOnlinePayVO sample() {
		PyOnlinePayVO vo = new PyOnlinePayVO();
		vo.setContNo("CO00003712");
		vo.setMemberNm("이서연");
		vo.setPayDt("20221028");
		vo.setPayMethodCd("05");
		vo.setPayTimes("14");
		vo.setPremAmt("100000");
		vo.setDiscAmt("50000");
		vo.setPayAmt("50000");
		vo.setPgTranNo("PG00002055");
		vo.setCancelYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setOnlinePayNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		pyOnlinePayService.registPyOnlinePay(sample());
		pyOnlinePayProcService.verify(NO, user("user01"), "정상 처리");
		pyOnlinePayProcService.receive(NO, user("user01"), "정상 처리");
		pyOnlinePayProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", pyOnlinePayService.retrievePyOnlinePay(sample()).getStatCd());
		assertEquals(3, pyOnlinePayProcService.retrieveHistory(NO).size());
		try {
			pyOnlinePayProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		PyOnlinePayVO vo = sample();
		vo.setStatCd("04");
		pyOnlinePayService.registPyOnlinePay(vo);
		assertEquals("01", pyOnlinePayService.retrievePyOnlinePay(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		pyOnlinePayService.registPyOnlinePay(sample());
		pyOnlinePayService.modifyPyOnlinePay(sample());
		pyOnlinePayProcService.verify(NO, user("user01"), "정상 처리");
		try {
			pyOnlinePayService.modifyPyOnlinePay(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			pyOnlinePayService.removePyOnlinePay(sample());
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
		assertEquals(10, pyOnlinePayService.retrievePyOnlinePayList(searchVO).size());
		assertTrue(pyOnlinePayService.retrievePyOnlinePayListCnt(searchVO) >= 15);
		assertFalse(pyOnlinePayProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(pyOnlinePayProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		pyOnlinePayService.registPyOnlinePay(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = pyOnlinePayBatchJob.exportFile("20221028", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = pyOnlinePayBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		pyOnlinePayService.registPyOnlinePay(sample());
		int first = pyOnlinePayProcService.summarizeDaily("20221028", "T1");
		assertTrue(first >= 1);
		assertEquals(first, pyOnlinePayProcService.summarizeDaily("20221028", "T2"));
		assertTrue(pyOnlinePayBatchJob.summarize("20221028").getSuccessCnt() >= first);
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		pyOnlinePayService.registPyOnlinePay(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		pyOnlinePayBatchJob.exportFile("20221028", out);
		assertEquals(0, pyOnlinePayBatchJob.reconcileFile("20221028", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(pyOnlinePayProcService.reconcile("20221028", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		PyOnlinePayHistVO vo = new PyOnlinePayHistVO();
		vo.setOnlinePayNo("POP00002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("최지우");
		vo.setPremAmt("300000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("01");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230720132800");
		vo.setChgIp("10.20.13.82");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyOnlinePayHistService.registPyOnlinePayHist(vo);
		vo.setMemberNm("수정");
		pyOnlinePayHistService.modifyPyOnlinePayHist(vo);
		assertEquals("수정", pyOnlinePayHistService.retrievePyOnlinePayHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyOnlinePayHistService.retrievePyOnlinePayHistListCnt(searchVO);
		assertFalse(pyOnlinePayHistService.retrievePyOnlinePayHistList(searchVO).isEmpty());
		pyOnlinePayHistService.removePyOnlinePayHist(vo);
		assertEquals(before - 1, pyOnlinePayHistService.retrievePyOnlinePayHistListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		PyOnlinePayReconVO vo = new PyOnlinePayReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR6461");
		vo.setSrcCnt("494");
		vo.setSrcAmt("300000");
		vo.setTgtCnt("32");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("87");
		vo.setDiffAmt("1000000");
		vo.setReconStatCd("01");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyOnlinePayReconService.registPyOnlinePayRecon(vo);
		vo.setDiffReasonCn("수정");
		pyOnlinePayReconService.modifyPyOnlinePayRecon(vo);
		assertEquals("수정", pyOnlinePayReconService.retrievePyOnlinePayRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyOnlinePayReconService.retrievePyOnlinePayReconListCnt(searchVO);
		assertFalse(pyOnlinePayReconService.retrievePyOnlinePayReconList(searchVO).isEmpty());
		pyOnlinePayReconService.removePyOnlinePayRecon(vo);
		assertEquals(before - 1, pyOnlinePayReconService.retrievePyOnlinePayReconListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		PyOnlinePayErrVO vo = new PyOnlinePayErrVO();
		vo.setOnlinePayNo("POP00002024001");
		vo.setErrSeq("99");
		vo.setMemberNm("김민준");
		vo.setPremAmt("100000");
		vo.setErrCd("ER00004408");
		vo.setErrStepCd("02");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230924182200");
		vo.setRetryCnt("397");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230914");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyOnlinePayErrService.registPyOnlinePayErr(vo);
		vo.setMemberNm("수정");
		pyOnlinePayErrService.modifyPyOnlinePayErr(vo);
		assertEquals("수정", pyOnlinePayErrService.retrievePyOnlinePayErr(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyOnlinePayErrService.retrievePyOnlinePayErrListCnt(searchVO);
		assertFalse(pyOnlinePayErrService.retrievePyOnlinePayErrList(searchVO).isEmpty());
		pyOnlinePayErrService.removePyOnlinePayErr(vo);
		assertEquals(before - 1, pyOnlinePayErrService.retrievePyOnlinePayErrListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		PyOnlinePayDaySumVO vo = new PyOnlinePayDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00002127");
		vo.setPayMethodCd("01");
		vo.setNewCnt("374");
		vo.setDoneCnt("394");
		vo.setCancelCnt("269");
		vo.setSumCnt("142");
		vo.setSumAmt("1000000");
		vo.setBefDayCnt("108");
		vo.setBefDayAmt("1000000");
		vo.setMonAccumCnt("82");
		vo.setMonAccumAmt("300000");
		vo.setJobRunNo("JO00007561");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyOnlinePayDaySumService.registPyOnlinePayDaySum(vo);
		vo.setJobRunNo("수정");
		pyOnlinePayDaySumService.modifyPyOnlinePayDaySum(vo);
		assertEquals("수정", pyOnlinePayDaySumService.retrievePyOnlinePayDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyOnlinePayDaySumService.retrievePyOnlinePayDaySumListCnt(searchVO);
		assertFalse(pyOnlinePayDaySumService.retrievePyOnlinePayDaySumList(searchVO).isEmpty());
		pyOnlinePayDaySumService.removePyOnlinePayDaySum(vo);
		assertEquals(before - 1, pyOnlinePayDaySumService.retrievePyOnlinePayDaySumListCnt(searchVO));
	}
}
