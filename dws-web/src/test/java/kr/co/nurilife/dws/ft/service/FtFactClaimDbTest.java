package kr.co.nurilife.dws.ft.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.batch.FtFactClaimBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 보험금팩트 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class FtFactClaimDbTest extends DbTestBase {

	@Resource(name = "ftFactClaimService")
	private FtFactClaimService ftFactClaimService;

	@Resource(name = "ftFactClaimProcService")
	private FtFactClaimProcService ftFactClaimProcService;

	@Resource(name = "ftFactClaimBatchJob")
	private FtFactClaimBatchJob ftFactClaimBatchJob;

	@Resource(name = "ftFactClaimHistService")
	private FtFactClaimHistService ftFactClaimHistService;

	@Resource(name = "ftFactClaimDaySumService")
	private FtFactClaimDaySumService ftFactClaimDaySumService;

	@Resource(name = "ftFactClaimMonClsService")
	private FtFactClaimMonClsService ftFactClaimMonClsService;

	@Resource(name = "ftFactClaimReconService")
	private FtFactClaimReconService ftFactClaimReconService;

	private static final String NO = "TFFC00002024001";

	private FtFactClaimVO sample() {
		FtFactClaimVO vo = new FtFactClaimVO();
		vo.setBaseDt("20220121");
		vo.setClaimNo("CL00002386");
		vo.setProdKey("DDP00002024001");
		vo.setClaimNm("청구명 1");
		vo.setClaimCnt("198");
		vo.setClaimAmt("500000");
		vo.setPayAmt("500000");
		vo.setRejectAmt("0");
		vo.setProcDays("28");
		vo.setSurveyYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setFactClaimNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ftFactClaimService.registFtFactClaim(sample());
		ftFactClaimProcService.extract(NO, user("user01"), "정상 처리");
		ftFactClaimProcService.cleanse(NO, user("user01"), "정상 처리");
		ftFactClaimProcService.load(NO, user("user01"), "정상 처리");
		ftFactClaimProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", ftFactClaimService.retrieveFtFactClaim(sample()).getStatCd());
		assertEquals(4, ftFactClaimProcService.retrieveHistory(NO).size());
		try {
			ftFactClaimProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		FtFactClaimVO vo = sample();
		vo.setStatCd("05");
		ftFactClaimService.registFtFactClaim(vo);
		assertEquals("01", ftFactClaimService.retrieveFtFactClaim(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ftFactClaimService.registFtFactClaim(sample());
		ftFactClaimService.modifyFtFactClaim(sample());
		ftFactClaimProcService.extract(NO, user("user01"), "정상 처리");
		try {
			ftFactClaimService.modifyFtFactClaim(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ftFactClaimService.removeFtFactClaim(sample());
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
		assertEquals(10, ftFactClaimService.retrieveFtFactClaimList(searchVO).size());
		assertTrue(ftFactClaimService.retrieveFtFactClaimListCnt(searchVO) >= 15);
		assertFalse(ftFactClaimProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ftFactClaimProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ftFactClaimService.registFtFactClaim(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ftFactClaimBatchJob.exportFile("20220121", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ftFactClaimBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		ftFactClaimService.registFtFactClaim(sample());
		int first = ftFactClaimProcService.summarizeDaily("20220121", "T1");
		assertTrue(first >= 1);
		assertEquals(first, ftFactClaimProcService.summarizeDaily("20220121", "T2"));
		assertTrue(ftFactClaimBatchJob.summarize("20220121").getSuccessCnt() >= first);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		ftFactClaimService.registFtFactClaim(sample());
		int rows = ftFactClaimProcService.closeMonth("202201", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(ftFactClaimProcService.closeMonth(DtUtil.addYm("202201", 1), user("user01")) >= rows);
		try {
			ftFactClaimProcService.reopenMonth("202201", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		ftFactClaimProcService.reopenMonth(DtUtil.addYm("202201", 1), user("user01"));
		ftFactClaimProcService.reopenMonth("202201", user("user01"));
		assertEquals(rows, ftFactClaimProcService.closeMonth("202201", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		ftFactClaimService.registFtFactClaim(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		ftFactClaimBatchJob.exportFile("20220121", out);
		assertEquals(0, ftFactClaimBatchJob.reconcileFile("20220121", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(ftFactClaimProcService.reconcile("20220121", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		FtFactClaimHistVO vo = new FtFactClaimHistVO();
		vo.setFactClaimNo("FFC00002024001");
		vo.setHistSeq("99");
		vo.setClaimNm("청구명 1");
		vo.setClaimAmt("500000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("03");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240903135900");
		vo.setChgIp("10.20.2.158");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactClaimHistService.registFtFactClaimHist(vo);
		vo.setClaimNm("수정");
		ftFactClaimHistService.modifyFtFactClaimHist(vo);
		assertEquals("수정", ftFactClaimHistService.retrieveFtFactClaimHist(vo).getClaimNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactClaimHistService.retrieveFtFactClaimHistListCnt(searchVO);
		assertFalse(ftFactClaimHistService.retrieveFtFactClaimHistList(searchVO).isEmpty());
		ftFactClaimHistService.removeFtFactClaimHist(vo);
		assertEquals(before - 1, ftFactClaimHistService.retrieveFtFactClaimHistListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		FtFactClaimDaySumVO vo = new FtFactClaimDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00007321");
		vo.setSumGubunCd("05");
		vo.setNewCnt("191");
		vo.setDoneCnt("253");
		vo.setCancelCnt("304");
		vo.setSumCnt("37");
		vo.setSumAmt("300000");
		vo.setBefDayCnt("290");
		vo.setBefDayAmt("300000");
		vo.setMonAccumCnt("411");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00004543");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactClaimDaySumService.registFtFactClaimDaySum(vo);
		vo.setJobRunNo("수정");
		ftFactClaimDaySumService.modifyFtFactClaimDaySum(vo);
		assertEquals("수정", ftFactClaimDaySumService.retrieveFtFactClaimDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactClaimDaySumService.retrieveFtFactClaimDaySumListCnt(searchVO);
		assertFalse(ftFactClaimDaySumService.retrieveFtFactClaimDaySumList(searchVO).isEmpty());
		ftFactClaimDaySumService.removeFtFactClaimDaySum(vo);
		assertEquals(before - 1, ftFactClaimDaySumService.retrieveFtFactClaimDaySumListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		FtFactClaimMonClsVO vo = new FtFactClaimMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00008717");
		vo.setSumGubunCd("05");
		vo.setOpenCnt("168");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("500000");
		vo.setDecAmt("300000");
		vo.setCloseCnt("411");
		vo.setCloseAmt("3000000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20230417");
		vo.setCloseYn("Y");
		vo.setReopenCnt("293");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactClaimMonClsService.registFtFactClaimMonCls(vo);
		vo.setCloseUserId("수정");
		ftFactClaimMonClsService.modifyFtFactClaimMonCls(vo);
		assertEquals("수정", ftFactClaimMonClsService.retrieveFtFactClaimMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactClaimMonClsService.retrieveFtFactClaimMonClsListCnt(searchVO);
		assertFalse(ftFactClaimMonClsService.retrieveFtFactClaimMonClsList(searchVO).isEmpty());
		ftFactClaimMonClsService.removeFtFactClaimMonCls(vo);
		assertEquals(before - 1, ftFactClaimMonClsService.retrieveFtFactClaimMonClsListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		FtFactClaimReconVO vo = new FtFactClaimReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR4899");
		vo.setSrcCnt("13");
		vo.setSrcAmt("2500000");
		vo.setTgtCnt("363");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("107");
		vo.setDiffAmt("2500000");
		vo.setReconStatCd("03");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactClaimReconService.registFtFactClaimRecon(vo);
		vo.setDiffReasonCn("수정");
		ftFactClaimReconService.modifyFtFactClaimRecon(vo);
		assertEquals("수정", ftFactClaimReconService.retrieveFtFactClaimRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactClaimReconService.retrieveFtFactClaimReconListCnt(searchVO);
		assertFalse(ftFactClaimReconService.retrieveFtFactClaimReconList(searchVO).isEmpty());
		ftFactClaimReconService.removeFtFactClaimRecon(vo);
		assertEquals(before - 1, ftFactClaimReconService.retrieveFtFactClaimReconListCnt(searchVO));
	}
}
