package kr.co.nurilife.dws.ft.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.batch.FtFactContractBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 계약팩트 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class FtFactContractDbTest extends DbTestBase {

	@Resource(name = "ftFactContractService")
	private FtFactContractService ftFactContractService;

	@Resource(name = "ftFactContractProcService")
	private FtFactContractProcService ftFactContractProcService;

	@Resource(name = "ftFactContractBatchJob")
	private FtFactContractBatchJob ftFactContractBatchJob;

	@Resource(name = "ftFactContractHistService")
	private FtFactContractHistService ftFactContractHistService;

	@Resource(name = "ftFactContractDaySumService")
	private FtFactContractDaySumService ftFactContractDaySumService;

	@Resource(name = "ftFactContractMonClsService")
	private FtFactContractMonClsService ftFactContractMonClsService;

	@Resource(name = "ftFactContractReconService")
	private FtFactContractReconService ftFactContractReconService;

	private static final String NO = "TFFC00002024001";

	private FtFactContractVO sample() {
		FtFactContractVO vo = new FtFactContractVO();
		vo.setBaseDt("20220606");
		vo.setContNo("CO00008645");
		vo.setProdKey("DDP00002024001");
		vo.setOrgKey("DDO00002024001");
		vo.setContCnt("185");
		vo.setPremAmt("300000");
		vo.setSumAssuredAmt("3000000");
		vo.setPersistMm("11");
		vo.setLapseYn("Y");
		vo.setContNm("계약명 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setFactContNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ftFactContractService.registFtFactContract(sample());
		ftFactContractProcService.extract(NO, user("user01"), "정상 처리");
		ftFactContractProcService.cleanse(NO, user("user01"), "정상 처리");
		ftFactContractProcService.load(NO, user("user01"), "정상 처리");
		ftFactContractProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", ftFactContractService.retrieveFtFactContract(sample()).getStatCd());
		assertEquals(4, ftFactContractProcService.retrieveHistory(NO).size());
		try {
			ftFactContractProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		FtFactContractVO vo = sample();
		vo.setStatCd("05");
		ftFactContractService.registFtFactContract(vo);
		assertEquals("01", ftFactContractService.retrieveFtFactContract(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ftFactContractService.registFtFactContract(sample());
		ftFactContractService.modifyFtFactContract(sample());
		ftFactContractProcService.extract(NO, user("user01"), "정상 처리");
		try {
			ftFactContractService.modifyFtFactContract(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ftFactContractService.removeFtFactContract(sample());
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
		assertEquals(10, ftFactContractService.retrieveFtFactContractList(searchVO).size());
		assertTrue(ftFactContractService.retrieveFtFactContractListCnt(searchVO) >= 15);
		assertFalse(ftFactContractProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ftFactContractProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ftFactContractService.registFtFactContract(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ftFactContractBatchJob.exportFile("20220606", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ftFactContractBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		ftFactContractService.registFtFactContract(sample());
		int first = ftFactContractProcService.summarizeDaily("20220606", "T1");
		assertTrue(first >= 1);
		assertEquals(first, ftFactContractProcService.summarizeDaily("20220606", "T2"));
		assertTrue(ftFactContractBatchJob.summarize("20220606").getSuccessCnt() >= first);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		ftFactContractService.registFtFactContract(sample());
		int rows = ftFactContractProcService.closeMonth("202206", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(ftFactContractProcService.closeMonth(DtUtil.addYm("202206", 1), user("user01")) >= rows);
		try {
			ftFactContractProcService.reopenMonth("202206", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		ftFactContractProcService.reopenMonth(DtUtil.addYm("202206", 1), user("user01"));
		ftFactContractProcService.reopenMonth("202206", user("user01"));
		assertEquals(rows, ftFactContractProcService.closeMonth("202206", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		ftFactContractService.registFtFactContract(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		ftFactContractBatchJob.exportFile("20220606", out);
		assertEquals(0, ftFactContractBatchJob.reconcileFile("20220606", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(ftFactContractProcService.reconcile("20220606", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		FtFactContractHistVO vo = new FtFactContractHistVO();
		vo.setFactContNo("FFC00002024001");
		vo.setHistSeq("99");
		vo.setContNm("계약명 1");
		vo.setPremAmt("1000000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("03");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220305102000");
		vo.setChgIp("10.20.20.16");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactContractHistService.registFtFactContractHist(vo);
		vo.setContNm("수정");
		ftFactContractHistService.modifyFtFactContractHist(vo);
		assertEquals("수정", ftFactContractHistService.retrieveFtFactContractHist(vo).getContNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactContractHistService.retrieveFtFactContractHistListCnt(searchVO);
		assertFalse(ftFactContractHistService.retrieveFtFactContractHistList(searchVO).isEmpty());
		ftFactContractHistService.removeFtFactContractHist(vo);
		assertEquals(before - 1, ftFactContractHistService.retrieveFtFactContractHistListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		FtFactContractDaySumVO vo = new FtFactContractDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00005584");
		vo.setSumGubunCd("01");
		vo.setNewCnt("378");
		vo.setDoneCnt("488");
		vo.setCancelCnt("23");
		vo.setSumCnt("117");
		vo.setSumAmt("500000");
		vo.setBefDayCnt("469");
		vo.setBefDayAmt("500000");
		vo.setMonAccumCnt("208");
		vo.setMonAccumAmt("1000000");
		vo.setJobRunNo("JO00008385");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactContractDaySumService.registFtFactContractDaySum(vo);
		vo.setJobRunNo("수정");
		ftFactContractDaySumService.modifyFtFactContractDaySum(vo);
		assertEquals("수정", ftFactContractDaySumService.retrieveFtFactContractDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactContractDaySumService.retrieveFtFactContractDaySumListCnt(searchVO);
		assertFalse(ftFactContractDaySumService.retrieveFtFactContractDaySumList(searchVO).isEmpty());
		ftFactContractDaySumService.removeFtFactContractDaySum(vo);
		assertEquals(before - 1, ftFactContractDaySumService.retrieveFtFactContractDaySumListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		FtFactContractMonClsVO vo = new FtFactContractMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00001992");
		vo.setSumGubunCd("05");
		vo.setOpenCnt("313");
		vo.setOpenAmt("3000000");
		vo.setIncAmt("100000");
		vo.setDecAmt("2500000");
		vo.setCloseCnt("61");
		vo.setCloseAmt("300000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20230426");
		vo.setCloseYn("N");
		vo.setReopenCnt("3");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactContractMonClsService.registFtFactContractMonCls(vo);
		vo.setCloseUserId("수정");
		ftFactContractMonClsService.modifyFtFactContractMonCls(vo);
		assertEquals("수정", ftFactContractMonClsService.retrieveFtFactContractMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactContractMonClsService.retrieveFtFactContractMonClsListCnt(searchVO);
		assertFalse(ftFactContractMonClsService.retrieveFtFactContractMonClsList(searchVO).isEmpty());
		ftFactContractMonClsService.removeFtFactContractMonCls(vo);
		assertEquals(before - 1, ftFactContractMonClsService.retrieveFtFactContractMonClsListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		FtFactContractReconVO vo = new FtFactContractReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR2534");
		vo.setSrcCnt("472");
		vo.setSrcAmt("3000000");
		vo.setTgtCnt("393");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("384");
		vo.setDiffAmt("500000");
		vo.setReconStatCd("03");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactContractReconService.registFtFactContractRecon(vo);
		vo.setDiffReasonCn("수정");
		ftFactContractReconService.modifyFtFactContractRecon(vo);
		assertEquals("수정", ftFactContractReconService.retrieveFtFactContractRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactContractReconService.retrieveFtFactContractReconListCnt(searchVO);
		assertFalse(ftFactContractReconService.retrieveFtFactContractReconList(searchVO).isEmpty());
		ftFactContractReconService.removeFtFactContractRecon(vo);
		assertEquals(before - 1, ftFactContractReconService.retrieveFtFactContractReconListCnt(searchVO));
	}
}
