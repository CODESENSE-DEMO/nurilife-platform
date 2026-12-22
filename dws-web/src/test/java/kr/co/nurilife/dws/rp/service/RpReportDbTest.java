package kr.co.nurilife.dws.rp.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.batch.RpReportBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 정형보고서 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RpReportDbTest extends DbTestBase {

	@Resource(name = "rpReportService")
	private RpReportService rpReportService;

	@Resource(name = "rpReportProcService")
	private RpReportProcService rpReportProcService;

	@Resource(name = "rpReportBatchJob")
	private RpReportBatchJob rpReportBatchJob;

	@Resource(name = "rpReportHistService")
	private RpReportHistService rpReportHistService;

	@Resource(name = "rpReportAprvService")
	private RpReportAprvService rpReportAprvService;

	@Resource(name = "rpReportDtlService")
	private RpReportDtlService rpReportDtlService;

	@Resource(name = "rpReportAtchService")
	private RpReportAtchService rpReportAtchService;

	private static final String NO = "TRR00000202400";

	private RpReportVO sample() {
		RpReportVO vo = new RpReportVO();
		vo.setReportNm("보고서명 1");
		vo.setReportTypeCd("04");
		vo.setOwnerDeptCd("OW00009526");
		vo.setCycleCd("04");
		vo.setPublishDt("20221208");
		vo.setPageCnt("25");
		vo.setViewCnt("391");
		vo.setTemplatePathNm("서식경로명 1");
		vo.setSecurityYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setReportNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rpReportService.registRpReport(sample());
		rpReportProcService.extract(NO, user("user01"), "정상 처리");
		rpReportProcService.cleanse(NO, user("user01"), "정상 처리");
		rpReportProcService.load(NO, user("user01"), "정상 처리");
		rpReportProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", rpReportService.retrieveRpReport(sample()).getStatCd());
		assertEquals(4, rpReportProcService.retrieveHistory(NO).size());
		try {
			rpReportProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RpReportVO vo = sample();
		vo.setStatCd("05");
		rpReportService.registRpReport(vo);
		assertEquals("01", rpReportService.retrieveRpReport(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rpReportService.registRpReport(sample());
		rpReportService.modifyRpReport(sample());
		rpReportProcService.extract(NO, user("user01"), "정상 처리");
		try {
			rpReportService.modifyRpReport(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rpReportService.removeRpReport(sample());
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
		assertEquals(10, rpReportService.retrieveRpReportList(searchVO).size());
		assertTrue(rpReportService.retrieveRpReportListCnt(searchVO) >= 15);
		assertFalse(rpReportProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rpReportProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rpReportService.registRpReport(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rpReportBatchJob.exportFile("20221208", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rpReportBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		rpReportService.registRpReport(sample());
		rpReportProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			rpReportProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		rpReportProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RpReportHistVO vo = new RpReportHistVO();
		vo.setReportNo("RR000002024001");
		vo.setHistSeq("99");
		vo.setReportNm("보고서명 1");
		vo.setPublishDt("20230521");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("04");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230502112200");
		vo.setChgIp("10.20.10.171");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpReportHistService.registRpReportHist(vo);
		vo.setReportNm("수정");
		rpReportHistService.modifyRpReportHist(vo);
		assertEquals("수정", rpReportHistService.retrieveRpReportHist(vo).getReportNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpReportHistService.retrieveRpReportHistListCnt(searchVO);
		assertFalse(rpReportHistService.retrieveRpReportHistList(searchVO).isEmpty());
		rpReportHistService.removeRpReportHist(vo);
		assertEquals(before - 1, rpReportHistService.retrieveRpReportHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		RpReportAprvVO vo = new RpReportAprvVO();
		vo.setReportNo("RR000002024001");
		vo.setAprvSeq("99");
		vo.setReportNm("보고서명 1");
		vo.setPublishDt("20221108");
		vo.setAprvStepCd("05");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20221114");
		vo.setAprvDt("20221108183300");
		vo.setAprvStatCd("05");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpReportAprvService.registRpReportAprv(vo);
		vo.setReportNm("수정");
		rpReportAprvService.modifyRpReportAprv(vo);
		assertEquals("수정", rpReportAprvService.retrieveRpReportAprv(vo).getReportNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpReportAprvService.retrieveRpReportAprvListCnt(searchVO);
		assertFalse(rpReportAprvService.retrieveRpReportAprvList(searchVO).isEmpty());
		rpReportAprvService.removeRpReportAprv(vo);
		assertEquals(before - 1, rpReportAprvService.retrieveRpReportAprvListCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		RpReportDtlVO vo = new RpReportDtlVO();
		vo.setReportNo("RR000002024001");
		vo.setDtlSeq("99");
		vo.setReportNm("보고서명 1");
		vo.setPublishDt("20220215");
		vo.setItemCd("IT00009754");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("02");
		vo.setItemQty("413");
		vo.setUnitAmt("300000");
		vo.setDtlAmt("500000");
		vo.setMgmtNo("MG00009508");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpReportDtlService.registRpReportDtl(vo);
		vo.setReportNm("수정");
		rpReportDtlService.modifyRpReportDtl(vo);
		assertEquals("수정", rpReportDtlService.retrieveRpReportDtl(vo).getReportNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpReportDtlService.retrieveRpReportDtlListCnt(searchVO);
		assertFalse(rpReportDtlService.retrieveRpReportDtlList(searchVO).isEmpty());
		rpReportDtlService.removeRpReportDtl(vo);
		assertEquals(before - 1, rpReportDtlService.retrieveRpReportDtlListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		RpReportAtchVO vo = new RpReportAtchVO();
		vo.setReportNo("RR000002024001");
		vo.setAtchSeq("99");
		vo.setReportNm("보고서명 1");
		vo.setPublishDt("20220427");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00007094");
		vo.setFileSize("1");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220420");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpReportAtchService.registRpReportAtch(vo);
		vo.setReportNm("수정");
		rpReportAtchService.modifyRpReportAtch(vo);
		assertEquals("수정", rpReportAtchService.retrieveRpReportAtch(vo).getReportNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpReportAtchService.retrieveRpReportAtchListCnt(searchVO);
		assertFalse(rpReportAtchService.retrieveRpReportAtchList(searchVO).isEmpty());
		rpReportAtchService.removeRpReportAtch(vo);
		assertEquals(before - 1, rpReportAtchService.retrieveRpReportAtchListCnt(searchVO));
	}
}
