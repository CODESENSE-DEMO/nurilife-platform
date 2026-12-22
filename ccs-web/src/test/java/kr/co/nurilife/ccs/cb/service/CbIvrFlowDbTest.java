package kr.co.nurilife.ccs.cb.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.batch.CbIvrFlowBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** ARS시나리오 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CbIvrFlowDbTest extends DbTestBase {

	@Resource(name = "cbIvrFlowService")
	private CbIvrFlowService cbIvrFlowService;

	@Resource(name = "cbIvrFlowProcService")
	private CbIvrFlowProcService cbIvrFlowProcService;

	@Resource(name = "cbIvrFlowBatchJob")
	private CbIvrFlowBatchJob cbIvrFlowBatchJob;

	@Resource(name = "cbIvrFlowHistService")
	private CbIvrFlowHistService cbIvrFlowHistService;

	@Resource(name = "cbIvrFlowAprvService")
	private CbIvrFlowAprvService cbIvrFlowAprvService;

	@Resource(name = "cbIvrFlowDtlService")
	private CbIvrFlowDtlService cbIvrFlowDtlService;

	@Resource(name = "cbIvrFlowAtchService")
	private CbIvrFlowAtchService cbIvrFlowAtchService;

	private static final String NO = "TCIF0000202400";

	private CbIvrFlowVO sample() {
		CbIvrFlowVO vo = new CbIvrFlowVO();
		vo.setIvrFlowNm("시나리오명 1");
		vo.setVersionNo("VE00002357");
		vo.setApplyStartDt("20220504");
		vo.setApplyEndDt("20220524");
		vo.setNodeCnt("367");
		vo.setTimeoutSec("8");
		vo.setMaxRetryCnt("55");
		vo.setHolidayYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setIvrFlowNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		cbIvrFlowService.insertCbIvrFlow(sample());
		cbIvrFlowProcService.allocate(NO, user("user01"), "정상 처리");
		cbIvrFlowProcService.begin(NO, user("user01"), "정상 처리");
		cbIvrFlowProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", cbIvrFlowService.selectCbIvrFlow(sample()).getStatCd());
		assertEquals(3, cbIvrFlowProcService.retrieveHistory(NO).size());
		try {
			cbIvrFlowProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CbIvrFlowVO vo = sample();
		vo.setStatCd("04");
		cbIvrFlowService.insertCbIvrFlow(vo);
		assertEquals("01", cbIvrFlowService.selectCbIvrFlow(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		cbIvrFlowService.insertCbIvrFlow(sample());
		cbIvrFlowService.updateCbIvrFlow(sample());
		cbIvrFlowProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			cbIvrFlowService.updateCbIvrFlow(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			cbIvrFlowService.deleteCbIvrFlow(sample());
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
		assertEquals(10, cbIvrFlowService.selectCbIvrFlowList(searchVO).size());
		assertTrue(cbIvrFlowService.selectCbIvrFlowListTotCnt(searchVO) >= 15);
		assertFalse(cbIvrFlowProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(cbIvrFlowProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		cbIvrFlowService.insertCbIvrFlow(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = cbIvrFlowBatchJob.exportFile("20220504", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = cbIvrFlowBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		cbIvrFlowService.insertCbIvrFlow(sample());
		cbIvrFlowProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			cbIvrFlowProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		cbIvrFlowProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CbIvrFlowHistVO vo = new CbIvrFlowHistVO();
		vo.setIvrFlowNo("CIF00002024001");
		vo.setHistSeq("99");
		vo.setIvrFlowNm("시나리오명 1");
		vo.setApplyStartDt("20220410");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("02");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220426132600");
		vo.setChgIp("10.20.6.163");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbIvrFlowHistService.insertCbIvrFlowHist(vo);
		vo.setIvrFlowNm("수정");
		cbIvrFlowHistService.updateCbIvrFlowHist(vo);
		assertEquals("수정", cbIvrFlowHistService.selectCbIvrFlowHist(vo).getIvrFlowNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbIvrFlowHistService.selectCbIvrFlowHistListTotCnt(searchVO);
		assertFalse(cbIvrFlowHistService.selectCbIvrFlowHistList(searchVO).isEmpty());
		cbIvrFlowHistService.deleteCbIvrFlowHist(vo);
		assertEquals(before - 1, cbIvrFlowHistService.selectCbIvrFlowHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		CbIvrFlowAprvVO vo = new CbIvrFlowAprvVO();
		vo.setIvrFlowNo("CIF00002024001");
		vo.setAprvSeq("99");
		vo.setIvrFlowNm("시나리오명 1");
		vo.setApplyStartDt("20230428");
		vo.setAprvStepCd("05");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20230408");
		vo.setAprvDt("20230404105800");
		vo.setAprvStatCd("03");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbIvrFlowAprvService.insertCbIvrFlowAprv(vo);
		vo.setIvrFlowNm("수정");
		cbIvrFlowAprvService.updateCbIvrFlowAprv(vo);
		assertEquals("수정", cbIvrFlowAprvService.selectCbIvrFlowAprv(vo).getIvrFlowNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbIvrFlowAprvService.selectCbIvrFlowAprvListTotCnt(searchVO);
		assertFalse(cbIvrFlowAprvService.selectCbIvrFlowAprvList(searchVO).isEmpty());
		cbIvrFlowAprvService.deleteCbIvrFlowAprv(vo);
		assertEquals(before - 1, cbIvrFlowAprvService.selectCbIvrFlowAprvListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		CbIvrFlowDtlVO vo = new CbIvrFlowDtlVO();
		vo.setIvrFlowNo("CIF00002024001");
		vo.setDtlSeq("99");
		vo.setIvrFlowNm("시나리오명 1");
		vo.setApplyStartDt("20231124");
		vo.setItemCd("IT00009894");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("03");
		vo.setItemQty("193");
		vo.setUnitAmt("1000000");
		vo.setDtlAmt("3000000");
		vo.setMgmtNo("MG00005760");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbIvrFlowDtlService.insertCbIvrFlowDtl(vo);
		vo.setIvrFlowNm("수정");
		cbIvrFlowDtlService.updateCbIvrFlowDtl(vo);
		assertEquals("수정", cbIvrFlowDtlService.selectCbIvrFlowDtl(vo).getIvrFlowNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbIvrFlowDtlService.selectCbIvrFlowDtlListTotCnt(searchVO);
		assertFalse(cbIvrFlowDtlService.selectCbIvrFlowDtlList(searchVO).isEmpty());
		cbIvrFlowDtlService.deleteCbIvrFlowDtl(vo);
		assertEquals(before - 1, cbIvrFlowDtlService.selectCbIvrFlowDtlListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		CbIvrFlowAtchVO vo = new CbIvrFlowAtchVO();
		vo.setIvrFlowNo("CIF00002024001");
		vo.setAtchSeq("99");
		vo.setIvrFlowNm("시나리오명 1");
		vo.setApplyStartDt("20220921");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00008880");
		vo.setFileSize("23");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220909");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cbIvrFlowAtchService.insertCbIvrFlowAtch(vo);
		vo.setIvrFlowNm("수정");
		cbIvrFlowAtchService.updateCbIvrFlowAtch(vo);
		assertEquals("수정", cbIvrFlowAtchService.selectCbIvrFlowAtch(vo).getIvrFlowNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cbIvrFlowAtchService.selectCbIvrFlowAtchListTotCnt(searchVO);
		assertFalse(cbIvrFlowAtchService.selectCbIvrFlowAtchList(searchVO).isEmpty());
		cbIvrFlowAtchService.deleteCbIvrFlowAtch(vo);
		assertEquals(before - 1, cbIvrFlowAtchService.selectCbIvrFlowAtchListTotCnt(searchVO));
	}
}
