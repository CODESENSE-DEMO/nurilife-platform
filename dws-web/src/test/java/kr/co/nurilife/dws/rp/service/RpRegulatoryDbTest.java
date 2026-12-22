package kr.co.nurilife.dws.rp.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.batch.RpRegulatoryBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 감독보고 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RpRegulatoryDbTest extends DbTestBase {

	@Resource(name = "rpRegulatoryService")
	private RpRegulatoryService rpRegulatoryService;

	@Resource(name = "rpRegulatoryProcService")
	private RpRegulatoryProcService rpRegulatoryProcService;

	@Resource(name = "rpRegulatoryBatchJob")
	private RpRegulatoryBatchJob rpRegulatoryBatchJob;

	@Resource(name = "rpRegulatoryHistService")
	private RpRegulatoryHistService rpRegulatoryHistService;

	@Resource(name = "rpRegulatoryAprvService")
	private RpRegulatoryAprvService rpRegulatoryAprvService;

	@Resource(name = "rpRegulatoryReconService")
	private RpRegulatoryReconService rpRegulatoryReconService;

	@Resource(name = "rpRegulatoryErrService")
	private RpRegulatoryErrService rpRegulatoryErrService;

	private static final String NO = "TRR00000202400";

	private RpRegulatoryVO sample() {
		RpRegulatoryVO vo = new RpRegulatoryVO();
		vo.setRegReportNm("보고서명 1");
		vo.setAgencyCd("03");
		vo.setBaseYm("202303");
		vo.setDueDt("20230324");
		vo.setSubmitDt("20230323");
		vo.setItemCnt("229");
		vo.setTotAmt("2500000");
		vo.setResubmitCnt("291");
		vo.setLateYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setRegReportNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rpRegulatoryService.registRpRegulatory(sample());
		rpRegulatoryProcService.extract(NO, user("user01"), "정상 처리");
		rpRegulatoryProcService.cleanse(NO, user("user01"), "정상 처리");
		rpRegulatoryProcService.load(NO, user("user01"), "정상 처리");
		rpRegulatoryProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", rpRegulatoryService.retrieveRpRegulatory(sample()).getStatCd());
		assertEquals(4, rpRegulatoryProcService.retrieveHistory(NO).size());
		try {
			rpRegulatoryProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RpRegulatoryVO vo = sample();
		vo.setStatCd("05");
		rpRegulatoryService.registRpRegulatory(vo);
		assertEquals("01", rpRegulatoryService.retrieveRpRegulatory(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rpRegulatoryService.registRpRegulatory(sample());
		rpRegulatoryService.modifyRpRegulatory(sample());
		rpRegulatoryProcService.extract(NO, user("user01"), "정상 처리");
		try {
			rpRegulatoryService.modifyRpRegulatory(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rpRegulatoryService.removeRpRegulatory(sample());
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
		assertEquals(10, rpRegulatoryService.retrieveRpRegulatoryList(searchVO).size());
		assertTrue(rpRegulatoryService.retrieveRpRegulatoryListCnt(searchVO) >= 15);
		assertFalse(rpRegulatoryProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rpRegulatoryProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rpRegulatoryService.registRpRegulatory(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rpRegulatoryBatchJob.exportFile("20230324", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rpRegulatoryBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		rpRegulatoryService.registRpRegulatory(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		rpRegulatoryBatchJob.exportFile("20230324", out);
		assertEquals(0, rpRegulatoryBatchJob.reconcileFile("20230324", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(rpRegulatoryProcService.reconcile("20230324", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		rpRegulatoryService.registRpRegulatory(sample());
		rpRegulatoryProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			rpRegulatoryProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		rpRegulatoryProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RpRegulatoryHistVO vo = new RpRegulatoryHistVO();
		vo.setRegReportNo("RR000002024001");
		vo.setHistSeq("99");
		vo.setRegReportNm("보고서명 1");
		vo.setTotAmt("100000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("03");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230202160400");
		vo.setChgIp("10.20.3.16");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpRegulatoryHistService.registRpRegulatoryHist(vo);
		vo.setRegReportNm("수정");
		rpRegulatoryHistService.modifyRpRegulatoryHist(vo);
		assertEquals("수정", rpRegulatoryHistService.retrieveRpRegulatoryHist(vo).getRegReportNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpRegulatoryHistService.retrieveRpRegulatoryHistListCnt(searchVO);
		assertFalse(rpRegulatoryHistService.retrieveRpRegulatoryHistList(searchVO).isEmpty());
		rpRegulatoryHistService.removeRpRegulatoryHist(vo);
		assertEquals(before - 1, rpRegulatoryHistService.retrieveRpRegulatoryHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		RpRegulatoryAprvVO vo = new RpRegulatoryAprvVO();
		vo.setRegReportNo("RR000002024001");
		vo.setAprvSeq("99");
		vo.setRegReportNm("보고서명 1");
		vo.setTotAmt("100000");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20240919");
		vo.setAprvDt("20240916170200");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpRegulatoryAprvService.registRpRegulatoryAprv(vo);
		vo.setRegReportNm("수정");
		rpRegulatoryAprvService.modifyRpRegulatoryAprv(vo);
		assertEquals("수정", rpRegulatoryAprvService.retrieveRpRegulatoryAprv(vo).getRegReportNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpRegulatoryAprvService.retrieveRpRegulatoryAprvListCnt(searchVO);
		assertFalse(rpRegulatoryAprvService.retrieveRpRegulatoryAprvList(searchVO).isEmpty());
		rpRegulatoryAprvService.removeRpRegulatoryAprv(vo);
		assertEquals(before - 1, rpRegulatoryAprvService.retrieveRpRegulatoryAprvListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		RpRegulatoryReconVO vo = new RpRegulatoryReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR6977");
		vo.setSrcCnt("127");
		vo.setSrcAmt("500000");
		vo.setTgtCnt("130");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("122");
		vo.setDiffAmt("3000000");
		vo.setReconStatCd("05");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpRegulatoryReconService.registRpRegulatoryRecon(vo);
		vo.setDiffReasonCn("수정");
		rpRegulatoryReconService.modifyRpRegulatoryRecon(vo);
		assertEquals("수정", rpRegulatoryReconService.retrieveRpRegulatoryRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpRegulatoryReconService.retrieveRpRegulatoryReconListCnt(searchVO);
		assertFalse(rpRegulatoryReconService.retrieveRpRegulatoryReconList(searchVO).isEmpty());
		rpRegulatoryReconService.removeRpRegulatoryRecon(vo);
		assertEquals(before - 1, rpRegulatoryReconService.retrieveRpRegulatoryReconListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		RpRegulatoryErrVO vo = new RpRegulatoryErrVO();
		vo.setRegReportNo("RR000002024001");
		vo.setErrSeq("99");
		vo.setRegReportNm("보고서명 1");
		vo.setTotAmt("3000000");
		vo.setErrCd("ER00006884");
		vo.setErrStepCd("05");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20221003125200");
		vo.setRetryCnt("244");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20221007");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rpRegulatoryErrService.registRpRegulatoryErr(vo);
		vo.setRegReportNm("수정");
		rpRegulatoryErrService.modifyRpRegulatoryErr(vo);
		assertEquals("수정", rpRegulatoryErrService.retrieveRpRegulatoryErr(vo).getRegReportNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rpRegulatoryErrService.retrieveRpRegulatoryErrListCnt(searchVO);
		assertFalse(rpRegulatoryErrService.retrieveRpRegulatoryErrList(searchVO).isEmpty());
		rpRegulatoryErrService.removeRpRegulatoryErr(vo);
		assertEquals(before - 1, rpRegulatoryErrService.retrieveRpRegulatoryErrListCnt(searchVO));
	}
}
