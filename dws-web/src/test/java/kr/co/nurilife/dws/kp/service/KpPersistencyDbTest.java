package kr.co.nurilife.dws.kp.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.batch.KpPersistencyBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 유지율지표 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class KpPersistencyDbTest extends DbTestBase {

	@Resource(name = "kpPersistencyService")
	private KpPersistencyService kpPersistencyService;

	@Resource(name = "kpPersistencyProcService")
	private KpPersistencyProcService kpPersistencyProcService;

	@Resource(name = "kpPersistencyBatchJob")
	private KpPersistencyBatchJob kpPersistencyBatchJob;

	@Resource(name = "kpPersistencyHistService")
	private KpPersistencyHistService kpPersistencyHistService;

	@Resource(name = "kpPersistencyDaySumService")
	private KpPersistencyDaySumService kpPersistencyDaySumService;

	@Resource(name = "kpPersistencyMonClsService")
	private KpPersistencyMonClsService kpPersistencyMonClsService;

	@Resource(name = "kpPersistencyReconService")
	private KpPersistencyReconService kpPersistencyReconService;

	private static final String NO = "TKP00000202400";

	private KpPersistencyVO sample() {
		KpPersistencyVO vo = new KpPersistencyVO();
		vo.setPersistNm("산출명 1");
		vo.setBaseYm("202211");
		vo.setBaseDt("20221101");
		vo.setTermMm("11");
		vo.setStartCnt("485");
		vo.setKeepCnt("58");
		vo.setStartAmt("500000");
		vo.setKeepAmt("500000");
		vo.setPersistRate("100");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setPersistNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		kpPersistencyService.registKpPersistency(sample());
		kpPersistencyProcService.extract(NO, user("user01"), "정상 처리");
		kpPersistencyProcService.cleanse(NO, user("user01"), "정상 처리");
		kpPersistencyProcService.load(NO, user("user01"), "정상 처리");
		kpPersistencyProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", kpPersistencyService.retrieveKpPersistency(sample()).getStatCd());
		assertEquals(4, kpPersistencyProcService.retrieveHistory(NO).size());
		try {
			kpPersistencyProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		KpPersistencyVO vo = sample();
		vo.setStatCd("05");
		kpPersistencyService.registKpPersistency(vo);
		assertEquals("01", kpPersistencyService.retrieveKpPersistency(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		kpPersistencyService.registKpPersistency(sample());
		kpPersistencyService.modifyKpPersistency(sample());
		kpPersistencyProcService.extract(NO, user("user01"), "정상 처리");
		try {
			kpPersistencyService.modifyKpPersistency(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			kpPersistencyService.removeKpPersistency(sample());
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
		assertEquals(10, kpPersistencyService.retrieveKpPersistencyList(searchVO).size());
		assertTrue(kpPersistencyService.retrieveKpPersistencyListCnt(searchVO) >= 15);
		assertFalse(kpPersistencyProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(kpPersistencyProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		kpPersistencyService.registKpPersistency(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = kpPersistencyBatchJob.exportFile("20221101", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = kpPersistencyBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		kpPersistencyService.registKpPersistency(sample());
		int first = kpPersistencyProcService.summarizeDaily("20221101", "T1");
		assertTrue(first >= 1);
		assertEquals(first, kpPersistencyProcService.summarizeDaily("20221101", "T2"));
		assertTrue(kpPersistencyBatchJob.summarize("20221101").getSuccessCnt() >= first);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		kpPersistencyService.registKpPersistency(sample());
		int rows = kpPersistencyProcService.closeMonth("202211", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(kpPersistencyProcService.closeMonth(DtUtil.addYm("202211", 1), user("user01")) >= rows);
		try {
			kpPersistencyProcService.reopenMonth("202211", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		kpPersistencyProcService.reopenMonth(DtUtil.addYm("202211", 1), user("user01"));
		kpPersistencyProcService.reopenMonth("202211", user("user01"));
		assertEquals(rows, kpPersistencyProcService.closeMonth("202211", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		kpPersistencyService.registKpPersistency(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		kpPersistencyBatchJob.exportFile("20221101", out);
		assertEquals(0, kpPersistencyBatchJob.reconcileFile("20221101", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(kpPersistencyProcService.reconcile("20221101", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		KpPersistencyHistVO vo = new KpPersistencyHistVO();
		vo.setPersistNo("KP000002024001");
		vo.setHistSeq("99");
		vo.setPersistNm("산출명 1");
		vo.setStartAmt("500000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("03");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230502142400");
		vo.setChgIp("10.20.7.112");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpPersistencyHistService.registKpPersistencyHist(vo);
		vo.setPersistNm("수정");
		kpPersistencyHistService.modifyKpPersistencyHist(vo);
		assertEquals("수정", kpPersistencyHistService.retrieveKpPersistencyHist(vo).getPersistNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpPersistencyHistService.retrieveKpPersistencyHistListCnt(searchVO);
		assertFalse(kpPersistencyHistService.retrieveKpPersistencyHistList(searchVO).isEmpty());
		kpPersistencyHistService.removeKpPersistencyHist(vo);
		assertEquals(before - 1, kpPersistencyHistService.retrieveKpPersistencyHistListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		KpPersistencyDaySumVO vo = new KpPersistencyDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00004422");
		vo.setSumGubunCd("05");
		vo.setNewCnt("293");
		vo.setDoneCnt("181");
		vo.setCancelCnt("425");
		vo.setSumCnt("12");
		vo.setSumAmt("300000");
		vo.setBefDayCnt("345");
		vo.setBefDayAmt("300000");
		vo.setMonAccumCnt("128");
		vo.setMonAccumAmt("100000");
		vo.setJobRunNo("JO00007956");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpPersistencyDaySumService.registKpPersistencyDaySum(vo);
		vo.setJobRunNo("수정");
		kpPersistencyDaySumService.modifyKpPersistencyDaySum(vo);
		assertEquals("수정", kpPersistencyDaySumService.retrieveKpPersistencyDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpPersistencyDaySumService.retrieveKpPersistencyDaySumListCnt(searchVO);
		assertFalse(kpPersistencyDaySumService.retrieveKpPersistencyDaySumList(searchVO).isEmpty());
		kpPersistencyDaySumService.removeKpPersistencyDaySum(vo);
		assertEquals(before - 1, kpPersistencyDaySumService.retrieveKpPersistencyDaySumListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		KpPersistencyMonClsVO vo = new KpPersistencyMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00008403");
		vo.setSumGubunCd("03");
		vo.setOpenCnt("371");
		vo.setOpenAmt("1000000");
		vo.setIncAmt("1000000");
		vo.setDecAmt("2500000");
		vo.setCloseCnt("375");
		vo.setCloseAmt("3000000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20221025");
		vo.setCloseYn("N");
		vo.setReopenCnt("71");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpPersistencyMonClsService.registKpPersistencyMonCls(vo);
		vo.setCloseUserId("수정");
		kpPersistencyMonClsService.modifyKpPersistencyMonCls(vo);
		assertEquals("수정", kpPersistencyMonClsService.retrieveKpPersistencyMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpPersistencyMonClsService.retrieveKpPersistencyMonClsListCnt(searchVO);
		assertFalse(kpPersistencyMonClsService.retrieveKpPersistencyMonClsList(searchVO).isEmpty());
		kpPersistencyMonClsService.removeKpPersistencyMonCls(vo);
		assertEquals(before - 1, kpPersistencyMonClsService.retrieveKpPersistencyMonClsListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		KpPersistencyReconVO vo = new KpPersistencyReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR5928");
		vo.setSrcCnt("434");
		vo.setSrcAmt("2500000");
		vo.setTgtCnt("71");
		vo.setTgtAmt("100000");
		vo.setDiffCnt("86");
		vo.setDiffAmt("1000000");
		vo.setReconStatCd("03");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpPersistencyReconService.registKpPersistencyRecon(vo);
		vo.setDiffReasonCn("수정");
		kpPersistencyReconService.modifyKpPersistencyRecon(vo);
		assertEquals("수정", kpPersistencyReconService.retrieveKpPersistencyRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpPersistencyReconService.retrieveKpPersistencyReconListCnt(searchVO);
		assertFalse(kpPersistencyReconService.retrieveKpPersistencyReconList(searchVO).isEmpty());
		kpPersistencyReconService.removeKpPersistencyRecon(vo);
		assertEquals(before - 1, kpPersistencyReconService.retrieveKpPersistencyReconListCnt(searchVO));
	}
}
