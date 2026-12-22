package kr.co.nurilife.ccs.sm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.batch.SmDmBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 우편발송 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class SmDmDbTest extends DbTestBase {

	@Resource(name = "smDmService")
	private SmDmService smDmService;

	@Resource(name = "smDmProcService")
	private SmDmProcService smDmProcService;

	@Resource(name = "smDmBatchJob")
	private SmDmBatchJob smDmBatchJob;

	@Resource(name = "smDmHistService")
	private SmDmHistService smDmHistService;

	@Resource(name = "smDmTrgtService")
	private SmDmTrgtService smDmTrgtService;

	@Resource(name = "smDmReconService")
	private SmDmReconService smDmReconService;

	@Resource(name = "smDmDaySumService")
	private SmDmDaySumService smDmDaySumService;

	private static final String NO = "TSD00000202400";

	private SmDmVO sample() {
		SmDmVO vo = new SmDmVO();
		vo.setSendDt("20220807");
		vo.setDmTypeCd("05");
		vo.setRecvNm("최지우");
		vo.setZip("20139");
		vo.setAddr("주소 1");
		vo.setRegisterNo("RE00001608");
		vo.setPostageAmt("300000");
		vo.setReturnYn("N");
		vo.setReturnDt("20220825");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setDmNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		smDmService.insertSmDm(sample());
		smDmProcService.allocate(NO, user("user01"), "정상 처리");
		smDmProcService.begin(NO, user("user01"), "정상 처리");
		smDmProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", smDmService.selectSmDm(sample()).getStatCd());
		assertEquals(3, smDmProcService.retrieveHistory(NO).size());
		try {
			smDmProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		SmDmVO vo = sample();
		vo.setStatCd("04");
		smDmService.insertSmDm(vo);
		assertEquals("01", smDmService.selectSmDm(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		smDmService.insertSmDm(sample());
		smDmService.updateSmDm(sample());
		smDmProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			smDmService.updateSmDm(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			smDmService.deleteSmDm(sample());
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
		assertEquals(10, smDmService.selectSmDmList(searchVO).size());
		assertTrue(smDmService.selectSmDmListTotCnt(searchVO) >= 15);
		assertFalse(smDmProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(smDmProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		smDmService.insertSmDm(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = smDmBatchJob.exportFile("20220807", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = smDmBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		smDmService.insertSmDm(sample());
		int first = smDmProcService.summarizeDaily("20220807", "T1");
		assertTrue(first >= 1);
		assertEquals(first, smDmProcService.summarizeDaily("20220807", "T2"));
		assertTrue(smDmBatchJob.summarize("20220807").getSuccessCnt() >= first);
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		smDmService.insertSmDm(sample());
		BatchResult result = smDmBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", smDmService.selectSmDm(sample()).getStatCd());
		assertEquals(result.getFailCnt(), smDmProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		smDmService.insertSmDm(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		smDmBatchJob.exportFile("20220807", out);
		assertEquals(0, smDmBatchJob.reconcileFile("20220807", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(smDmProcService.reconcile("20220807", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		SmDmHistVO vo = new SmDmHistVO();
		vo.setDmNo("SD000002024001");
		vo.setHistSeq("99");
		vo.setRecvNm("이서연");
		vo.setPostageAmt("100000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("03");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220113181300");
		vo.setChgIp("10.20.13.177");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smDmHistService.insertSmDmHist(vo);
		vo.setRecvNm("수정");
		smDmHistService.updateSmDmHist(vo);
		assertEquals("수정", smDmHistService.selectSmDmHist(vo).getRecvNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smDmHistService.selectSmDmHistListTotCnt(searchVO);
		assertFalse(smDmHistService.selectSmDmHistList(searchVO).isEmpty());
		smDmHistService.deleteSmDmHist(vo);
		assertEquals(before - 1, smDmHistService.selectSmDmHistListTotCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		SmDmTrgtVO vo = new SmDmTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("05");
		vo.setTrgtNo("TR00002540");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("500000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20240726");
		vo.setProcResultCd("02");
		vo.setRetryCnt("22");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smDmTrgtService.insertSmDmTrgt(vo);
		vo.setTrgtNo("수정");
		smDmTrgtService.updateSmDmTrgt(vo);
		assertEquals("수정", smDmTrgtService.selectSmDmTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smDmTrgtService.selectSmDmTrgtListTotCnt(searchVO);
		assertFalse(smDmTrgtService.selectSmDmTrgtList(searchVO).isEmpty());
		smDmTrgtService.deleteSmDmTrgt(vo);
		assertEquals(before - 1, smDmTrgtService.selectSmDmTrgtListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		SmDmReconVO vo = new SmDmReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR1226");
		vo.setSrcCnt("475");
		vo.setSrcAmt("1000000");
		vo.setTgtCnt("291");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("80");
		vo.setDiffAmt("1000000");
		vo.setReconStatCd("03");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smDmReconService.insertSmDmRecon(vo);
		vo.setDiffReasonCn("수정");
		smDmReconService.updateSmDmRecon(vo);
		assertEquals("수정", smDmReconService.selectSmDmRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smDmReconService.selectSmDmReconListTotCnt(searchVO);
		assertFalse(smDmReconService.selectSmDmReconList(searchVO).isEmpty());
		smDmReconService.deleteSmDmRecon(vo);
		assertEquals(before - 1, smDmReconService.selectSmDmReconListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		SmDmDaySumVO vo = new SmDmDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00007310");
		vo.setDmTypeCd("05");
		vo.setNewCnt("413");
		vo.setDoneCnt("439");
		vo.setCancelCnt("490");
		vo.setSumCnt("231");
		vo.setSumAmt("300000");
		vo.setBefDayCnt("445");
		vo.setBefDayAmt("300000");
		vo.setMonAccumCnt("388");
		vo.setMonAccumAmt("100000");
		vo.setJobRunNo("JO00001740");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		smDmDaySumService.insertSmDmDaySum(vo);
		vo.setJobRunNo("수정");
		smDmDaySumService.updateSmDmDaySum(vo);
		assertEquals("수정", smDmDaySumService.selectSmDmDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = smDmDaySumService.selectSmDmDaySumListTotCnt(searchVO);
		assertFalse(smDmDaySumService.selectSmDmDaySumList(searchVO).isEmpty());
		smDmDaySumService.deleteSmDmDaySum(vo);
		assertEquals(before - 1, smDmDaySumService.selectSmDmDaySumListTotCnt(searchVO));
	}
}
