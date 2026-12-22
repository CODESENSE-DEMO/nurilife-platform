package kr.co.nurilife.fis.gl.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.batch.GlSlipBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 회계전표 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class GlSlipDbTest extends DbTestBase {

	@Resource(name = "glSlipService")
	private GlSlipService glSlipService;

	@Resource(name = "glSlipProcService")
	private GlSlipProcService glSlipProcService;

	@Resource(name = "glSlipBatchJob")
	private GlSlipBatchJob glSlipBatchJob;

	@Resource(name = "glSlipHistService")
	private GlSlipHistService glSlipHistService;

	@Resource(name = "glSlipAprvService")
	private GlSlipAprvService glSlipAprvService;

	@Resource(name = "glSlipDtlService")
	private GlSlipDtlService glSlipDtlService;

	@Resource(name = "glSlipDaySumService")
	private GlSlipDaySumService glSlipDaySumService;

	private static final String NO = "TGS00000202400";

	private GlSlipVO sample() {
		GlSlipVO vo = new GlSlipVO();
		vo.setSlipDt("20230818");
		vo.setSlipTypeCd("02");
		vo.setAcctUnitCd("AC9268");
		vo.setDeptCd("DE00000502");
		vo.setSlipNm("전표제목 1");
		vo.setDebitAmt("500000");
		vo.setCreditAmt("500000");
		vo.setCurrCd("EUR");
		vo.setExchRate("26.9");
		vo.setRevSlipYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setSlipNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		glSlipService.insertGlSlip(sample());
		glSlipProcService.requestAprv(NO, user("user01"), "정상 처리");
		glSlipProcService.approve(NO, user("user02"), "정상 처리");
		glSlipProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", glSlipService.selectGlSlip(sample()).getStatCd());
		assertEquals(3, glSlipProcService.retrieveHistory(NO).size());
		try {
			glSlipProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		GlSlipVO vo = sample();
		vo.setStatCd("04");
		glSlipService.insertGlSlip(vo);
		assertEquals("01", glSlipService.selectGlSlip(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		glSlipService.insertGlSlip(sample());
		glSlipService.updateGlSlip(sample());
		glSlipProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			glSlipService.updateGlSlip(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			glSlipService.deleteGlSlip(sample());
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
		assertEquals(10, glSlipService.selectGlSlipList(searchVO).size());
		assertTrue(glSlipService.selectGlSlipListTotCnt(searchVO) >= 15);
		assertFalse(glSlipProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(glSlipProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		glSlipService.insertGlSlip(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = glSlipBatchJob.exportFile("20230818", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = glSlipBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		glSlipService.insertGlSlip(sample());
		glSlipProcService.requestAprv(NO, user("user01"), null);
		glSlipProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		glSlipService.insertGlSlip(sample());
		int first = glSlipProcService.summarizeDaily("20230818", "T1");
		assertTrue(first >= 1);
		assertEquals(first, glSlipProcService.summarizeDaily("20230818", "T2"));
		assertTrue(glSlipBatchJob.summarize("20230818").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		GlSlipHistVO vo = new GlSlipHistVO();
		vo.setSlipNo("GS000002024001");
		vo.setHistSeq("99");
		vo.setSlipNm("전표제목 1");
		vo.setDebitAmt("3000000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("01");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20241217184600");
		vo.setChgIp("10.20.21.190");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glSlipHistService.insertGlSlipHist(vo);
		vo.setSlipNm("수정");
		glSlipHistService.updateGlSlipHist(vo);
		assertEquals("수정", glSlipHistService.selectGlSlipHist(vo).getSlipNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glSlipHistService.selectGlSlipHistListTotCnt(searchVO);
		assertFalse(glSlipHistService.selectGlSlipHistList(searchVO).isEmpty());
		glSlipHistService.deleteGlSlipHist(vo);
		assertEquals(before - 1, glSlipHistService.selectGlSlipHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		GlSlipAprvVO vo = new GlSlipAprvVO();
		vo.setSlipNo("GS000002024001");
		vo.setAprvSeq("99");
		vo.setSlipNm("전표제목 1");
		vo.setDebitAmt("3000000");
		vo.setAprvStepCd("03");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20230604");
		vo.setAprvDt("20230612090300");
		vo.setAprvStatCd("04");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glSlipAprvService.insertGlSlipAprv(vo);
		vo.setSlipNm("수정");
		glSlipAprvService.updateGlSlipAprv(vo);
		assertEquals("수정", glSlipAprvService.selectGlSlipAprv(vo).getSlipNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glSlipAprvService.selectGlSlipAprvListTotCnt(searchVO);
		assertFalse(glSlipAprvService.selectGlSlipAprvList(searchVO).isEmpty());
		glSlipAprvService.deleteGlSlipAprv(vo);
		assertEquals(before - 1, glSlipAprvService.selectGlSlipAprvListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		GlSlipDtlVO vo = new GlSlipDtlVO();
		vo.setSlipNo("GS000002024001");
		vo.setDtlSeq("99");
		vo.setSlipNm("전표제목 1");
		vo.setDebitAmt("100000");
		vo.setItemCd("IT00007013");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("02");
		vo.setItemQty("246");
		vo.setUnitAmt("300000");
		vo.setDtlAmt("1000000");
		vo.setMgmtNo("MG00002426");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glSlipDtlService.insertGlSlipDtl(vo);
		vo.setSlipNm("수정");
		glSlipDtlService.updateGlSlipDtl(vo);
		assertEquals("수정", glSlipDtlService.selectGlSlipDtl(vo).getSlipNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glSlipDtlService.selectGlSlipDtlListTotCnt(searchVO);
		assertFalse(glSlipDtlService.selectGlSlipDtlList(searchVO).isEmpty());
		glSlipDtlService.deleteGlSlipDtl(vo);
		assertEquals(before - 1, glSlipDtlService.selectGlSlipDtlListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		GlSlipDaySumVO vo = new GlSlipDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00009066");
		vo.setSlipTypeCd("02");
		vo.setNewCnt("496");
		vo.setDoneCnt("497");
		vo.setCancelCnt("44");
		vo.setSumCnt("214");
		vo.setSumAmt("2500000");
		vo.setBefDayCnt("465");
		vo.setBefDayAmt("1000000");
		vo.setMonAccumCnt("315");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00005667");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		glSlipDaySumService.insertGlSlipDaySum(vo);
		vo.setJobRunNo("수정");
		glSlipDaySumService.updateGlSlipDaySum(vo);
		assertEquals("수정", glSlipDaySumService.selectGlSlipDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = glSlipDaySumService.selectGlSlipDaySumListTotCnt(searchVO);
		assertFalse(glSlipDaySumService.selectGlSlipDaySumList(searchVO).isEmpty());
		glSlipDaySumService.deleteGlSlipDaySum(vo);
		assertEquals(before - 1, glSlipDaySumService.selectGlSlipDaySumListTotCnt(searchVO));
	}
}
