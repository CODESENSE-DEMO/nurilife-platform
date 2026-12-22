package kr.co.nurilife.dws.ft.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.batch.FtFactPremiumBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 수입보험료팩트 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class FtFactPremiumDbTest extends DbTestBase {

	@Resource(name = "ftFactPremiumService")
	private FtFactPremiumService ftFactPremiumService;

	@Resource(name = "ftFactPremiumProcService")
	private FtFactPremiumProcService ftFactPremiumProcService;

	@Resource(name = "ftFactPremiumBatchJob")
	private FtFactPremiumBatchJob ftFactPremiumBatchJob;

	@Resource(name = "ftFactPremiumHistService")
	private FtFactPremiumHistService ftFactPremiumHistService;

	@Resource(name = "ftFactPremiumDaySumService")
	private FtFactPremiumDaySumService ftFactPremiumDaySumService;

	@Resource(name = "ftFactPremiumMonClsService")
	private FtFactPremiumMonClsService ftFactPremiumMonClsService;

	@Resource(name = "ftFactPremiumReconService")
	private FtFactPremiumReconService ftFactPremiumReconService;

	private static final String NO = "TFFP00002024001";

	private FtFactPremiumVO sample() {
		FtFactPremiumVO vo = new FtFactPremiumVO();
		vo.setBaseDt("20230914");
		vo.setProdKey("DDP00002024001");
		vo.setChannelCd("03");
		vo.setPremNm("보험료구분명 1");
		vo.setFirstPremAmt("3000000");
		vo.setContPremAmt("500000");
		vo.setUnpaidAmt("2500000");
		vo.setPayCnt("279");
		vo.setAdjustYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setFactPremNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ftFactPremiumService.registFtFactPremium(sample());
		ftFactPremiumProcService.extract(NO, user("user01"), "정상 처리");
		ftFactPremiumProcService.cleanse(NO, user("user01"), "정상 처리");
		ftFactPremiumProcService.load(NO, user("user01"), "정상 처리");
		ftFactPremiumProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", ftFactPremiumService.retrieveFtFactPremium(sample()).getStatCd());
		assertEquals(4, ftFactPremiumProcService.retrieveHistory(NO).size());
		try {
			ftFactPremiumProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		FtFactPremiumVO vo = sample();
		vo.setStatCd("05");
		ftFactPremiumService.registFtFactPremium(vo);
		assertEquals("01", ftFactPremiumService.retrieveFtFactPremium(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ftFactPremiumService.registFtFactPremium(sample());
		ftFactPremiumService.modifyFtFactPremium(sample());
		ftFactPremiumProcService.extract(NO, user("user01"), "정상 처리");
		try {
			ftFactPremiumService.modifyFtFactPremium(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ftFactPremiumService.removeFtFactPremium(sample());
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
		assertEquals(10, ftFactPremiumService.retrieveFtFactPremiumList(searchVO).size());
		assertTrue(ftFactPremiumService.retrieveFtFactPremiumListCnt(searchVO) >= 15);
		assertFalse(ftFactPremiumProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ftFactPremiumProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ftFactPremiumService.registFtFactPremium(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ftFactPremiumBatchJob.exportFile("20230914", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ftFactPremiumBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		ftFactPremiumService.registFtFactPremium(sample());
		int first = ftFactPremiumProcService.summarizeDaily("20230914", "T1");
		assertTrue(first >= 1);
		assertEquals(first, ftFactPremiumProcService.summarizeDaily("20230914", "T2"));
		assertTrue(ftFactPremiumBatchJob.summarize("20230914").getSuccessCnt() >= first);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		ftFactPremiumService.registFtFactPremium(sample());
		int rows = ftFactPremiumProcService.closeMonth("202309", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(ftFactPremiumProcService.closeMonth(DtUtil.addYm("202309", 1), user("user01")) >= rows);
		try {
			ftFactPremiumProcService.reopenMonth("202309", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		ftFactPremiumProcService.reopenMonth(DtUtil.addYm("202309", 1), user("user01"));
		ftFactPremiumProcService.reopenMonth("202309", user("user01"));
		assertEquals(rows, ftFactPremiumProcService.closeMonth("202309", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		ftFactPremiumService.registFtFactPremium(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		ftFactPremiumBatchJob.exportFile("20230914", out);
		assertEquals(0, ftFactPremiumBatchJob.reconcileFile("20230914", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(ftFactPremiumProcService.reconcile("20230914", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		FtFactPremiumHistVO vo = new FtFactPremiumHistVO();
		vo.setFactPremNo("FFP00002024001");
		vo.setHistSeq("99");
		vo.setPremNm("보험료구분명 1");
		vo.setFirstPremAmt("100000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("01");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220214091800");
		vo.setChgIp("10.20.14.136");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactPremiumHistService.registFtFactPremiumHist(vo);
		vo.setPremNm("수정");
		ftFactPremiumHistService.modifyFtFactPremiumHist(vo);
		assertEquals("수정", ftFactPremiumHistService.retrieveFtFactPremiumHist(vo).getPremNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactPremiumHistService.retrieveFtFactPremiumHistListCnt(searchVO);
		assertFalse(ftFactPremiumHistService.retrieveFtFactPremiumHistList(searchVO).isEmpty());
		ftFactPremiumHistService.removeFtFactPremiumHist(vo);
		assertEquals(before - 1, ftFactPremiumHistService.retrieveFtFactPremiumHistListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		FtFactPremiumDaySumVO vo = new FtFactPremiumDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00001219");
		vo.setChannelCd("01");
		vo.setNewCnt("397");
		vo.setDoneCnt("474");
		vo.setCancelCnt("153");
		vo.setSumCnt("471");
		vo.setSumAmt("100000");
		vo.setBefDayCnt("160");
		vo.setBefDayAmt("2500000");
		vo.setMonAccumCnt("357");
		vo.setMonAccumAmt("100000");
		vo.setJobRunNo("JO00008239");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactPremiumDaySumService.registFtFactPremiumDaySum(vo);
		vo.setJobRunNo("수정");
		ftFactPremiumDaySumService.modifyFtFactPremiumDaySum(vo);
		assertEquals("수정", ftFactPremiumDaySumService.retrieveFtFactPremiumDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactPremiumDaySumService.retrieveFtFactPremiumDaySumListCnt(searchVO);
		assertFalse(ftFactPremiumDaySumService.retrieveFtFactPremiumDaySumList(searchVO).isEmpty());
		ftFactPremiumDaySumService.removeFtFactPremiumDaySum(vo);
		assertEquals(before - 1, ftFactPremiumDaySumService.retrieveFtFactPremiumDaySumListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		FtFactPremiumMonClsVO vo = new FtFactPremiumMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00000776");
		vo.setChannelCd("05");
		vo.setOpenCnt("309");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("2500000");
		vo.setDecAmt("100000");
		vo.setCloseCnt("279");
		vo.setCloseAmt("500000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20220701");
		vo.setCloseYn("Y");
		vo.setReopenCnt("314");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactPremiumMonClsService.registFtFactPremiumMonCls(vo);
		vo.setCloseUserId("수정");
		ftFactPremiumMonClsService.modifyFtFactPremiumMonCls(vo);
		assertEquals("수정", ftFactPremiumMonClsService.retrieveFtFactPremiumMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactPremiumMonClsService.retrieveFtFactPremiumMonClsListCnt(searchVO);
		assertFalse(ftFactPremiumMonClsService.retrieveFtFactPremiumMonClsList(searchVO).isEmpty());
		ftFactPremiumMonClsService.removeFtFactPremiumMonCls(vo);
		assertEquals(before - 1, ftFactPremiumMonClsService.retrieveFtFactPremiumMonClsListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		FtFactPremiumReconVO vo = new FtFactPremiumReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR9887");
		vo.setSrcCnt("60");
		vo.setSrcAmt("300000");
		vo.setTgtCnt("68");
		vo.setTgtAmt("2500000");
		vo.setDiffCnt("346");
		vo.setDiffAmt("1000000");
		vo.setReconStatCd("05");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactPremiumReconService.registFtFactPremiumRecon(vo);
		vo.setDiffReasonCn("수정");
		ftFactPremiumReconService.modifyFtFactPremiumRecon(vo);
		assertEquals("수정", ftFactPremiumReconService.retrieveFtFactPremiumRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactPremiumReconService.retrieveFtFactPremiumReconListCnt(searchVO);
		assertFalse(ftFactPremiumReconService.retrieveFtFactPremiumReconList(searchVO).isEmpty());
		ftFactPremiumReconService.removeFtFactPremiumRecon(vo);
		assertEquals(before - 1, ftFactPremiumReconService.retrieveFtFactPremiumReconListCnt(searchVO));
	}
}
