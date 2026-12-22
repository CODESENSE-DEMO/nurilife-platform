package kr.co.nurilife.cpt.py.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.batch.PyRefundBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 환급금지급 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class PyRefundDbTest extends DbTestBase {

	@Resource(name = "pyRefundService")
	private PyRefundService pyRefundService;

	@Resource(name = "pyRefundProcService")
	private PyRefundProcService pyRefundProcService;

	@Resource(name = "pyRefundBatchJob")
	private PyRefundBatchJob pyRefundBatchJob;

	@Resource(name = "pyRefundHistService")
	private PyRefundHistService pyRefundHistService;

	@Resource(name = "pyRefundReconService")
	private PyRefundReconService pyRefundReconService;

	@Resource(name = "pyRefundNotiService")
	private PyRefundNotiService pyRefundNotiService;

	@Resource(name = "pyRefundErrService")
	private PyRefundErrService pyRefundErrService;

	private static final String NO = "TPR00000202400";

	private PyRefundVO sample() {
		PyRefundVO vo = new PyRefundVO();
		vo.setContNo("CO00007136");
		vo.setMemberNm("김민준");
		vo.setRefundTypeCd("04");
		vo.setOccurDt("20240506");
		vo.setPayDt("20240518");
		vo.setRefundAmt("100000");
		vo.setInterestAmt("300000");
		vo.setTaxAmt("200000");
		vo.setBankCd("022");
		vo.setAcctNo("AC00005141");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setRefundNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		pyRefundService.registPyRefund(sample());
		pyRefundProcService.verify(NO, user("user01"), "정상 처리");
		pyRefundProcService.receive(NO, user("user01"), "정상 처리");
		pyRefundProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", pyRefundService.retrievePyRefund(sample()).getStatCd());
		assertEquals(3, pyRefundProcService.retrieveHistory(NO).size());
		try {
			pyRefundProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		PyRefundVO vo = sample();
		vo.setStatCd("04");
		pyRefundService.registPyRefund(vo);
		assertEquals("01", pyRefundService.retrievePyRefund(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		pyRefundService.registPyRefund(sample());
		pyRefundService.modifyPyRefund(sample());
		pyRefundProcService.verify(NO, user("user01"), "정상 처리");
		try {
			pyRefundService.modifyPyRefund(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			pyRefundService.removePyRefund(sample());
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
		assertEquals(10, pyRefundService.retrievePyRefundList(searchVO).size());
		assertTrue(pyRefundService.retrievePyRefundListCnt(searchVO) >= 15);
		assertFalse(pyRefundProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(pyRefundProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		pyRefundService.registPyRefund(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = pyRefundBatchJob.exportFile("20240506", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = pyRefundBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		pyRefundService.registPyRefund(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		pyRefundBatchJob.exportFile("20240506", out);
		assertEquals(0, pyRefundBatchJob.reconcileFile("20240506", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(pyRefundProcService.reconcile("20240506", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		PyRefundHistVO vo = new PyRefundHistVO();
		vo.setRefundNo("PR000002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("이서연");
		vo.setRefundAmt("2500000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("02");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230902093300");
		vo.setChgIp("10.20.19.160");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyRefundHistService.registPyRefundHist(vo);
		vo.setMemberNm("수정");
		pyRefundHistService.modifyPyRefundHist(vo);
		assertEquals("수정", pyRefundHistService.retrievePyRefundHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyRefundHistService.retrievePyRefundHistListCnt(searchVO);
		assertFalse(pyRefundHistService.retrievePyRefundHistList(searchVO).isEmpty());
		pyRefundHistService.removePyRefundHist(vo);
		assertEquals(before - 1, pyRefundHistService.retrievePyRefundHistListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		PyRefundReconVO vo = new PyRefundReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR3894");
		vo.setSrcCnt("227");
		vo.setSrcAmt("3000000");
		vo.setTgtCnt("476");
		vo.setTgtAmt("3000000");
		vo.setDiffCnt("232");
		vo.setDiffAmt("300000");
		vo.setReconStatCd("01");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyRefundReconService.registPyRefundRecon(vo);
		vo.setDiffReasonCn("수정");
		pyRefundReconService.modifyPyRefundRecon(vo);
		assertEquals("수정", pyRefundReconService.retrievePyRefundRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyRefundReconService.retrievePyRefundReconListCnt(searchVO);
		assertFalse(pyRefundReconService.retrievePyRefundReconList(searchVO).isEmpty());
		pyRefundReconService.removePyRefundRecon(vo);
		assertEquals(before - 1, pyRefundReconService.retrievePyRefundReconListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		PyRefundNotiVO vo = new PyRefundNotiVO();
		vo.setRefundNo("PR000002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("이서연");
		vo.setRefundAmt("300000");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("01");
		vo.setRecvUserId("user01");
		vo.setRecvNm("김민준");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240915164600");
		vo.setReadYn("Y");
		vo.setSendResultCd("03");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyRefundNotiService.registPyRefundNoti(vo);
		vo.setMemberNm("수정");
		pyRefundNotiService.modifyPyRefundNoti(vo);
		assertEquals("수정", pyRefundNotiService.retrievePyRefundNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyRefundNotiService.retrievePyRefundNotiListCnt(searchVO);
		assertFalse(pyRefundNotiService.retrievePyRefundNotiList(searchVO).isEmpty());
		pyRefundNotiService.removePyRefundNoti(vo);
		assertEquals(before - 1, pyRefundNotiService.retrievePyRefundNotiListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		PyRefundErrVO vo = new PyRefundErrVO();
		vo.setRefundNo("PR000002024001");
		vo.setErrSeq("99");
		vo.setMemberNm("박도윤");
		vo.setRefundAmt("500000");
		vo.setErrCd("ER00009178");
		vo.setErrStepCd("01");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20220820133000");
		vo.setRetryCnt("292");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20220811");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyRefundErrService.registPyRefundErr(vo);
		vo.setMemberNm("수정");
		pyRefundErrService.modifyPyRefundErr(vo);
		assertEquals("수정", pyRefundErrService.retrievePyRefundErr(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyRefundErrService.retrievePyRefundErrListCnt(searchVO);
		assertFalse(pyRefundErrService.retrievePyRefundErrList(searchVO).isEmpty());
		pyRefundErrService.removePyRefundErr(vo);
		assertEquals(before - 1, pyRefundErrService.retrievePyRefundErrListCnt(searchVO));
	}
}
