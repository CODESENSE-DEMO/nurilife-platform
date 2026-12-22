package kr.co.nurilife.fis.iv.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.batch.IvBondBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 채권투자 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class IvBondDbTest extends DbTestBase {

	@Resource(name = "ivBondService")
	private IvBondService ivBondService;

	@Resource(name = "ivBondProcService")
	private IvBondProcService ivBondProcService;

	@Resource(name = "ivBondBatchJob")
	private IvBondBatchJob ivBondBatchJob;

	@Resource(name = "ivBondHistService")
	private IvBondHistService ivBondHistService;

	@Resource(name = "ivBondReconService")
	private IvBondReconService ivBondReconService;

	@Resource(name = "ivBondMonClsService")
	private IvBondMonClsService ivBondMonClsService;

	@Resource(name = "ivBondDaySumService")
	private IvBondDaySumService ivBondDaySumService;

	private static final String NO = "TIB00000202400";

	private IvBondVO sample() {
		IvBondVO vo = new IvBondVO();
		vo.setBondNm("종목명 1");
		vo.setIssuerNm("발행기관명 1");
		vo.setIssueDt("20231108");
		vo.setMaturityDt("20231127");
		vo.setFaceAmt("300000");
		vo.setBuyAmt("2500000");
		vo.setCouponRate("20.3");
		vo.setYieldRate("2.5");
		vo.setCreditGradeCd("01");
		vo.setIntCycleMm("13");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setBondNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ivBondService.insertIvBond(sample());
		ivBondProcService.requestAprv(NO, user("user01"), "정상 처리");
		ivBondProcService.approve(NO, user("user02"), "정상 처리");
		ivBondProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", ivBondService.selectIvBond(sample()).getStatCd());
		assertEquals(3, ivBondProcService.retrieveHistory(NO).size());
		try {
			ivBondProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		IvBondVO vo = sample();
		vo.setStatCd("04");
		ivBondService.insertIvBond(vo);
		assertEquals("01", ivBondService.selectIvBond(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ivBondService.insertIvBond(sample());
		ivBondService.updateIvBond(sample());
		ivBondProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			ivBondService.updateIvBond(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ivBondService.deleteIvBond(sample());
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
		assertEquals(10, ivBondService.selectIvBondList(searchVO).size());
		assertTrue(ivBondService.selectIvBondListTotCnt(searchVO) >= 15);
		assertFalse(ivBondProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ivBondProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ivBondService.insertIvBond(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ivBondBatchJob.exportFile("20231108", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ivBondBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		ivBondService.insertIvBond(sample());
		ivBondProcService.requestAprv(NO, user("user01"), null);
		ivBondProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		ivBondService.insertIvBond(sample());
		int first = ivBondProcService.summarizeDaily("20231108", "T1");
		assertTrue(first >= 1);
		assertEquals(first, ivBondProcService.summarizeDaily("20231108", "T2"));
		assertTrue(ivBondBatchJob.summarize("20231108").getSuccessCnt() >= first);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		ivBondService.insertIvBond(sample());
		int rows = ivBondProcService.closeMonth("202311", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(ivBondProcService.closeMonth(DtUtil.addYm("202311", 1), user("user01")) >= rows);
		try {
			ivBondProcService.reopenMonth("202311", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		ivBondProcService.reopenMonth(DtUtil.addYm("202311", 1), user("user01"));
		ivBondProcService.reopenMonth("202311", user("user01"));
		assertEquals(rows, ivBondProcService.closeMonth("202311", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		ivBondService.insertIvBond(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		ivBondBatchJob.exportFile("20231108", out);
		assertEquals(0, ivBondBatchJob.reconcileFile("20231108", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(ivBondProcService.reconcile("20231108", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		IvBondHistVO vo = new IvBondHistVO();
		vo.setBondNo("IB000002024001");
		vo.setHistSeq("99");
		vo.setBondNm("종목명 1");
		vo.setFaceAmt("2500000");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("05");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230404180500");
		vo.setChgIp("10.20.17.137");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivBondHistService.insertIvBondHist(vo);
		vo.setBondNm("수정");
		ivBondHistService.updateIvBondHist(vo);
		assertEquals("수정", ivBondHistService.selectIvBondHist(vo).getBondNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivBondHistService.selectIvBondHistListTotCnt(searchVO);
		assertFalse(ivBondHistService.selectIvBondHistList(searchVO).isEmpty());
		ivBondHistService.deleteIvBondHist(vo);
		assertEquals(before - 1, ivBondHistService.selectIvBondHistListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		IvBondReconVO vo = new IvBondReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR0700");
		vo.setSrcCnt("476");
		vo.setSrcAmt("300000");
		vo.setTgtCnt("497");
		vo.setTgtAmt("100000");
		vo.setDiffCnt("337");
		vo.setDiffAmt("500000");
		vo.setReconStatCd("04");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivBondReconService.insertIvBondRecon(vo);
		vo.setDiffReasonCn("수정");
		ivBondReconService.updateIvBondRecon(vo);
		assertEquals("수정", ivBondReconService.selectIvBondRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivBondReconService.selectIvBondReconListTotCnt(searchVO);
		assertFalse(ivBondReconService.selectIvBondReconList(searchVO).isEmpty());
		ivBondReconService.deleteIvBondRecon(vo);
		assertEquals(before - 1, ivBondReconService.selectIvBondReconListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		IvBondMonClsVO vo = new IvBondMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00005740");
		vo.setCreditGradeCd("02");
		vo.setOpenCnt("318");
		vo.setOpenAmt("300000");
		vo.setIncAmt("2500000");
		vo.setDecAmt("500000");
		vo.setCloseCnt("496");
		vo.setCloseAmt("2500000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20220512");
		vo.setCloseYn("Y");
		vo.setReopenCnt("497");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivBondMonClsService.insertIvBondMonCls(vo);
		vo.setCloseUserId("수정");
		ivBondMonClsService.updateIvBondMonCls(vo);
		assertEquals("수정", ivBondMonClsService.selectIvBondMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivBondMonClsService.selectIvBondMonClsListTotCnt(searchVO);
		assertFalse(ivBondMonClsService.selectIvBondMonClsList(searchVO).isEmpty());
		ivBondMonClsService.deleteIvBondMonCls(vo);
		assertEquals(before - 1, ivBondMonClsService.selectIvBondMonClsListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		IvBondDaySumVO vo = new IvBondDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00009684");
		vo.setCreditGradeCd("05");
		vo.setNewCnt("62");
		vo.setDoneCnt("191");
		vo.setCancelCnt("67");
		vo.setSumCnt("80");
		vo.setSumAmt("3000000");
		vo.setBefDayCnt("216");
		vo.setBefDayAmt("300000");
		vo.setMonAccumCnt("252");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00007087");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ivBondDaySumService.insertIvBondDaySum(vo);
		vo.setJobRunNo("수정");
		ivBondDaySumService.updateIvBondDaySum(vo);
		assertEquals("수정", ivBondDaySumService.selectIvBondDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ivBondDaySumService.selectIvBondDaySumListTotCnt(searchVO);
		assertFalse(ivBondDaySumService.selectIvBondDaySumList(searchVO).isEmpty());
		ivBondDaySumService.deleteIvBondDaySum(vo);
		assertEquals(before - 1, ivBondDaySumService.selectIvBondDaySumListTotCnt(searchVO));
	}
}
