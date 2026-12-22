package kr.co.nurilife.fis.ar.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.batch.ArSuspenseBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 가수금 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class ArSuspenseDbTest extends DbTestBase {

	@Resource(name = "arSuspenseService")
	private ArSuspenseService arSuspenseService;

	@Resource(name = "arSuspenseProcService")
	private ArSuspenseProcService arSuspenseProcService;

	@Resource(name = "arSuspenseBatchJob")
	private ArSuspenseBatchJob arSuspenseBatchJob;

	@Resource(name = "arSuspenseHistService")
	private ArSuspenseHistService arSuspenseHistService;

	@Resource(name = "arSuspenseTrgtService")
	private ArSuspenseTrgtService arSuspenseTrgtService;

	@Resource(name = "arSuspenseReconService")
	private ArSuspenseReconService arSuspenseReconService;

	@Resource(name = "arSuspenseErrService")
	private ArSuspenseErrService arSuspenseErrService;

	private static final String NO = "TAS00000202400";

	private ArSuspenseVO sample() {
		ArSuspenseVO vo = new ArSuspenseVO();
		vo.setDepositDt("20231005");
		vo.setBankCd("579");
		vo.setDepositorNm("이서연");
		vo.setDepositAmt("100000");
		vo.setClearAmt("50000");
		vo.setClearDueDt("20231021");
		vo.setSuspTypeCd("04");
		vo.setContNo("CO00000471");
		vo.setAutoMatchYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setSuspNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		arSuspenseService.insertArSuspense(sample());
		arSuspenseProcService.requestAprv(NO, user("user01"), "정상 처리");
		arSuspenseProcService.approve(NO, user("user02"), "정상 처리");
		arSuspenseProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", arSuspenseService.selectArSuspense(sample()).getStatCd());
		assertEquals(3, arSuspenseProcService.retrieveHistory(NO).size());
		try {
			arSuspenseProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		ArSuspenseVO vo = sample();
		vo.setStatCd("04");
		arSuspenseService.insertArSuspense(vo);
		assertEquals("01", arSuspenseService.selectArSuspense(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		arSuspenseService.insertArSuspense(sample());
		arSuspenseService.updateArSuspense(sample());
		arSuspenseProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			arSuspenseService.updateArSuspense(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			arSuspenseService.deleteArSuspense(sample());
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
		assertEquals(10, arSuspenseService.selectArSuspenseList(searchVO).size());
		assertTrue(arSuspenseService.selectArSuspenseListTotCnt(searchVO) >= 15);
		assertFalse(arSuspenseProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(arSuspenseProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		arSuspenseService.insertArSuspense(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = arSuspenseBatchJob.exportFile("20231005", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = arSuspenseBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		arSuspenseService.insertArSuspense(sample());
		arSuspenseProcService.requestAprv(NO, user("user01"), null);
		arSuspenseProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		arSuspenseService.insertArSuspense(sample());
		BatchResult result = arSuspenseBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", arSuspenseService.selectArSuspense(sample()).getStatCd());
		assertEquals(result.getFailCnt(), arSuspenseProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		arSuspenseService.insertArSuspense(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		arSuspenseBatchJob.exportFile("20231005", out);
		assertEquals(0, arSuspenseBatchJob.reconcileFile("20231005", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(arSuspenseProcService.reconcile("20231005", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		ArSuspenseHistVO vo = new ArSuspenseHistVO();
		vo.setSuspNo("AS000002024001");
		vo.setHistSeq("99");
		vo.setDepositorNm("최지우");
		vo.setDepositAmt("1000000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("01");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230103120300");
		vo.setChgIp("10.20.8.11");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		arSuspenseHistService.insertArSuspenseHist(vo);
		vo.setDepositorNm("수정");
		arSuspenseHistService.updateArSuspenseHist(vo);
		assertEquals("수정", arSuspenseHistService.selectArSuspenseHist(vo).getDepositorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = arSuspenseHistService.selectArSuspenseHistListTotCnt(searchVO);
		assertFalse(arSuspenseHistService.selectArSuspenseHistList(searchVO).isEmpty());
		arSuspenseHistService.deleteArSuspenseHist(vo);
		assertEquals(before - 1, arSuspenseHistService.selectArSuspenseHistListTotCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		ArSuspenseTrgtVO vo = new ArSuspenseTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("02");
		vo.setTrgtNo("TR00001731");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("100000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20240313");
		vo.setProcResultCd("02");
		vo.setRetryCnt("193");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		arSuspenseTrgtService.insertArSuspenseTrgt(vo);
		vo.setTrgtNo("수정");
		arSuspenseTrgtService.updateArSuspenseTrgt(vo);
		assertEquals("수정", arSuspenseTrgtService.selectArSuspenseTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = arSuspenseTrgtService.selectArSuspenseTrgtListTotCnt(searchVO);
		assertFalse(arSuspenseTrgtService.selectArSuspenseTrgtList(searchVO).isEmpty());
		arSuspenseTrgtService.deleteArSuspenseTrgt(vo);
		assertEquals(before - 1, arSuspenseTrgtService.selectArSuspenseTrgtListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		ArSuspenseReconVO vo = new ArSuspenseReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR5046");
		vo.setSrcCnt("104");
		vo.setSrcAmt("2500000");
		vo.setTgtCnt("402");
		vo.setTgtAmt("2500000");
		vo.setDiffCnt("487");
		vo.setDiffAmt("500000");
		vo.setReconStatCd("02");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		arSuspenseReconService.insertArSuspenseRecon(vo);
		vo.setDiffReasonCn("수정");
		arSuspenseReconService.updateArSuspenseRecon(vo);
		assertEquals("수정", arSuspenseReconService.selectArSuspenseRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = arSuspenseReconService.selectArSuspenseReconListTotCnt(searchVO);
		assertFalse(arSuspenseReconService.selectArSuspenseReconList(searchVO).isEmpty());
		arSuspenseReconService.deleteArSuspenseRecon(vo);
		assertEquals(before - 1, arSuspenseReconService.selectArSuspenseReconListTotCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		ArSuspenseErrVO vo = new ArSuspenseErrVO();
		vo.setSuspNo("AS000002024001");
		vo.setErrSeq("99");
		vo.setDepositorNm("박도윤");
		vo.setDepositAmt("500000");
		vo.setErrCd("ER00003241");
		vo.setErrStepCd("01");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20240401132500");
		vo.setRetryCnt("333");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20240419");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		arSuspenseErrService.insertArSuspenseErr(vo);
		vo.setDepositorNm("수정");
		arSuspenseErrService.updateArSuspenseErr(vo);
		assertEquals("수정", arSuspenseErrService.selectArSuspenseErr(vo).getDepositorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = arSuspenseErrService.selectArSuspenseErrListTotCnt(searchVO);
		assertFalse(arSuspenseErrService.selectArSuspenseErrList(searchVO).isEmpty());
		arSuspenseErrService.deleteArSuspenseErr(vo);
		assertEquals(before - 1, arSuspenseErrService.selectArSuspenseErrListTotCnt(searchVO));
	}
}
