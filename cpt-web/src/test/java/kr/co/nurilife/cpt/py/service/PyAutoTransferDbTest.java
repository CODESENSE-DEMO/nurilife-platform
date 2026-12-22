package kr.co.nurilife.cpt.py.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.batch.PyAutoTransferBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 자동이체신청 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class PyAutoTransferDbTest extends DbTestBase {

	@Resource(name = "pyAutoTransferService")
	private PyAutoTransferService pyAutoTransferService;

	@Resource(name = "pyAutoTransferProcService")
	private PyAutoTransferProcService pyAutoTransferProcService;

	@Resource(name = "pyAutoTransferBatchJob")
	private PyAutoTransferBatchJob pyAutoTransferBatchJob;

	@Resource(name = "pyAutoTransferHistService")
	private PyAutoTransferHistService pyAutoTransferHistService;

	@Resource(name = "pyAutoTransferNotiService")
	private PyAutoTransferNotiService pyAutoTransferNotiService;

	@Resource(name = "pyAutoTransferReconService")
	private PyAutoTransferReconService pyAutoTransferReconService;

	@Resource(name = "pyAutoTransferErrService")
	private PyAutoTransferErrService pyAutoTransferErrService;

	private static final String NO = "TPAT0000202400";

	private PyAutoTransferVO sample() {
		PyAutoTransferVO vo = new PyAutoTransferVO();
		vo.setContNo("CO00001911");
		vo.setDepositorNm("김민준");
		vo.setBankCd("263");
		vo.setAcctNo("AC00000553");
		vo.setTransferDay("9");
		vo.setReqDt("20240104");
		vo.setApplyDt("20240113");
		vo.setAgreeFileYn("Y");
		vo.setResultCd("03");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setAutoTransferNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		pyAutoTransferService.registPyAutoTransfer(sample());
		pyAutoTransferProcService.verify(NO, user("user01"), "정상 처리");
		pyAutoTransferProcService.receive(NO, user("user01"), "정상 처리");
		pyAutoTransferProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", pyAutoTransferService.retrievePyAutoTransfer(sample()).getStatCd());
		assertEquals(3, pyAutoTransferProcService.retrieveHistory(NO).size());
		try {
			pyAutoTransferProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		PyAutoTransferVO vo = sample();
		vo.setStatCd("04");
		pyAutoTransferService.registPyAutoTransfer(vo);
		assertEquals("01", pyAutoTransferService.retrievePyAutoTransfer(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		pyAutoTransferService.registPyAutoTransfer(sample());
		pyAutoTransferService.modifyPyAutoTransfer(sample());
		pyAutoTransferProcService.verify(NO, user("user01"), "정상 처리");
		try {
			pyAutoTransferService.modifyPyAutoTransfer(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			pyAutoTransferService.removePyAutoTransfer(sample());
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
		assertEquals(10, pyAutoTransferService.retrievePyAutoTransferList(searchVO).size());
		assertTrue(pyAutoTransferService.retrievePyAutoTransferListCnt(searchVO) >= 15);
		assertFalse(pyAutoTransferProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(pyAutoTransferProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		pyAutoTransferService.registPyAutoTransfer(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = pyAutoTransferBatchJob.exportFile("20240104", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = pyAutoTransferBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		pyAutoTransferService.registPyAutoTransfer(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		pyAutoTransferBatchJob.exportFile("20240104", out);
		assertEquals(0, pyAutoTransferBatchJob.reconcileFile("20240104", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(pyAutoTransferProcService.reconcile("20240104", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		PyAutoTransferHistVO vo = new PyAutoTransferHistVO();
		vo.setAutoTransferNo("PAT00002024001");
		vo.setHistSeq("99");
		vo.setDepositorNm("이서연");
		vo.setReqDt("20240517");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("05");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240512090100");
		vo.setChgIp("10.20.18.9");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyAutoTransferHistService.registPyAutoTransferHist(vo);
		vo.setDepositorNm("수정");
		pyAutoTransferHistService.modifyPyAutoTransferHist(vo);
		assertEquals("수정", pyAutoTransferHistService.retrievePyAutoTransferHist(vo).getDepositorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyAutoTransferHistService.retrievePyAutoTransferHistListCnt(searchVO);
		assertFalse(pyAutoTransferHistService.retrievePyAutoTransferHistList(searchVO).isEmpty());
		pyAutoTransferHistService.removePyAutoTransferHist(vo);
		assertEquals(before - 1, pyAutoTransferHistService.retrievePyAutoTransferHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		PyAutoTransferNotiVO vo = new PyAutoTransferNotiVO();
		vo.setAutoTransferNo("PAT00002024001");
		vo.setNotiSeq("99");
		vo.setDepositorNm("박도윤");
		vo.setReqDt("20221008");
		vo.setNotiChannelCd("03");
		vo.setNotiTypeCd("02");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20221017122500");
		vo.setReadYn("N");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyAutoTransferNotiService.registPyAutoTransferNoti(vo);
		vo.setDepositorNm("수정");
		pyAutoTransferNotiService.modifyPyAutoTransferNoti(vo);
		assertEquals("수정", pyAutoTransferNotiService.retrievePyAutoTransferNoti(vo).getDepositorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyAutoTransferNotiService.retrievePyAutoTransferNotiListCnt(searchVO);
		assertFalse(pyAutoTransferNotiService.retrievePyAutoTransferNotiList(searchVO).isEmpty());
		pyAutoTransferNotiService.removePyAutoTransferNoti(vo);
		assertEquals(before - 1, pyAutoTransferNotiService.retrievePyAutoTransferNotiListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		PyAutoTransferReconVO vo = new PyAutoTransferReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR3377");
		vo.setSrcCnt("367");
		vo.setSrcAmt("3000000");
		vo.setTgtCnt("93");
		vo.setTgtAmt("2500000");
		vo.setDiffCnt("394");
		vo.setDiffAmt("300000");
		vo.setReconStatCd("01");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyAutoTransferReconService.registPyAutoTransferRecon(vo);
		vo.setDiffReasonCn("수정");
		pyAutoTransferReconService.modifyPyAutoTransferRecon(vo);
		assertEquals("수정", pyAutoTransferReconService.retrievePyAutoTransferRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyAutoTransferReconService.retrievePyAutoTransferReconListCnt(searchVO);
		assertFalse(pyAutoTransferReconService.retrievePyAutoTransferReconList(searchVO).isEmpty());
		pyAutoTransferReconService.removePyAutoTransferRecon(vo);
		assertEquals(before - 1, pyAutoTransferReconService.retrievePyAutoTransferReconListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		PyAutoTransferErrVO vo = new PyAutoTransferErrVO();
		vo.setAutoTransferNo("PAT00002024001");
		vo.setErrSeq("99");
		vo.setDepositorNm("이서연");
		vo.setReqDt("20240122");
		vo.setErrCd("ER00000483");
		vo.setErrStepCd("01");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20240105162400");
		vo.setRetryCnt("166");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20240108");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pyAutoTransferErrService.registPyAutoTransferErr(vo);
		vo.setDepositorNm("수정");
		pyAutoTransferErrService.modifyPyAutoTransferErr(vo);
		assertEquals("수정", pyAutoTransferErrService.retrievePyAutoTransferErr(vo).getDepositorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pyAutoTransferErrService.retrievePyAutoTransferErrListCnt(searchVO);
		assertFalse(pyAutoTransferErrService.retrievePyAutoTransferErrList(searchVO).isEmpty());
		pyAutoTransferErrService.removePyAutoTransferErr(vo);
		assertEquals(before - 1, pyAutoTransferErrService.retrievePyAutoTransferErrListCnt(searchVO));
	}
}
