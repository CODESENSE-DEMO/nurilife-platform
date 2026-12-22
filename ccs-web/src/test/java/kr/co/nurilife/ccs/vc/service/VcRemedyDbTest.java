package kr.co.nurilife.ccs.vc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.batch.VcRemedyBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 개선과제 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class VcRemedyDbTest extends DbTestBase {

	@Resource(name = "vcRemedyService")
	private VcRemedyService vcRemedyService;

	@Resource(name = "vcRemedyProcService")
	private VcRemedyProcService vcRemedyProcService;

	@Resource(name = "vcRemedyBatchJob")
	private VcRemedyBatchJob vcRemedyBatchJob;

	@Resource(name = "vcRemedyHistService")
	private VcRemedyHistService vcRemedyHistService;

	@Resource(name = "vcRemedyAprvService")
	private VcRemedyAprvService vcRemedyAprvService;

	@Resource(name = "vcRemedyAtchService")
	private VcRemedyAtchService vcRemedyAtchService;

	@Resource(name = "vcRemedyMonClsService")
	private VcRemedyMonClsService vcRemedyMonClsService;

	private static final String NO = "TVR00000202400";

	private VcRemedyVO sample() {
		VcRemedyVO vo = new VcRemedyVO();
		vo.setRemedyNm("과제명 1");
		vo.setDeptCd("DE00003578");
		vo.setPlanStartDt("20230416");
		vo.setPlanEndDt("20230423");
		vo.setProgressRate("11.2");
		vo.setCostAmt("1000000");
		vo.setEffectAmt("1000000");
		vo.setGradeCd("4");
		vo.setReportYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setRemedyNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		vcRemedyService.insertVcRemedy(sample());
		VcRemedyAtchVO atch = new VcRemedyAtchVO();
		atch.setRemedyNo(NO);
		atch.setAtchSeq("1");
		atch.setRemedyNm("과제명 1");
		atch.setCostAmt("2500000");
		atch.setAtchTypeCd("04");
		atch.setAtchFileId("user01");
		atch.setOrignlFileNm("원파일명 1");
		atch.setFileExtsn("FI00002839");
		atch.setFileSize("5");
		atch.setUploadUserId("user01");
		atch.setUploadDt("20220314");
		atch.setDelYn("N");
		vcRemedyAtchService.insertVcRemedyAtch(atch);
		vcRemedyProcService.allocate(NO, user("user01"), "정상 처리");
		vcRemedyProcService.begin(NO, user("user01"), "정상 처리");
		vcRemedyProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", vcRemedyService.selectVcRemedy(sample()).getStatCd());
		assertEquals(3, vcRemedyProcService.retrieveHistory(NO).size());
		try {
			vcRemedyProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		VcRemedyVO vo = sample();
		vo.setStatCd("04");
		vcRemedyService.insertVcRemedy(vo);
		assertEquals("01", vcRemedyService.selectVcRemedy(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		vcRemedyService.insertVcRemedy(sample());
		vcRemedyService.updateVcRemedy(sample());
		vcRemedyProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			vcRemedyService.updateVcRemedy(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			vcRemedyService.deleteVcRemedy(sample());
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
		assertEquals(10, vcRemedyService.selectVcRemedyList(searchVO).size());
		assertTrue(vcRemedyService.selectVcRemedyListTotCnt(searchVO) >= 15);
		assertFalse(vcRemedyProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(vcRemedyProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		vcRemedyService.insertVcRemedy(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = vcRemedyBatchJob.exportFile("20230416", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = vcRemedyBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 월마감과_해제() throws Exception {
		vcRemedyService.insertVcRemedy(sample());
		int rows = vcRemedyProcService.closeMonth("202304", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(vcRemedyProcService.closeMonth(DtUtil.addYm("202304", 1), user("user01")) >= rows);
		try {
			vcRemedyProcService.reopenMonth("202304", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		vcRemedyProcService.reopenMonth(DtUtil.addYm("202304", 1), user("user01"));
		vcRemedyProcService.reopenMonth("202304", user("user01"));
		assertEquals(rows, vcRemedyProcService.closeMonth("202304", user("user01")));
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		vcRemedyService.insertVcRemedy(sample());
		vcRemedyProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			vcRemedyProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		vcRemedyProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		VcRemedyHistVO vo = new VcRemedyHistVO();
		vo.setRemedyNo("VR000002024001");
		vo.setHistSeq("99");
		vo.setRemedyNm("과제명 1");
		vo.setCostAmt("500000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("04");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20241003104500");
		vo.setChgIp("10.20.27.112");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcRemedyHistService.insertVcRemedyHist(vo);
		vo.setRemedyNm("수정");
		vcRemedyHistService.updateVcRemedyHist(vo);
		assertEquals("수정", vcRemedyHistService.selectVcRemedyHist(vo).getRemedyNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcRemedyHistService.selectVcRemedyHistListTotCnt(searchVO);
		assertFalse(vcRemedyHistService.selectVcRemedyHistList(searchVO).isEmpty());
		vcRemedyHistService.deleteVcRemedyHist(vo);
		assertEquals(before - 1, vcRemedyHistService.selectVcRemedyHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		VcRemedyAprvVO vo = new VcRemedyAprvVO();
		vo.setRemedyNo("VR000002024001");
		vo.setAprvSeq("99");
		vo.setRemedyNm("과제명 1");
		vo.setCostAmt("300000");
		vo.setAprvStepCd("03");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20231106");
		vo.setAprvDt("20231105103200");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcRemedyAprvService.insertVcRemedyAprv(vo);
		vo.setRemedyNm("수정");
		vcRemedyAprvService.updateVcRemedyAprv(vo);
		assertEquals("수정", vcRemedyAprvService.selectVcRemedyAprv(vo).getRemedyNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcRemedyAprvService.selectVcRemedyAprvListTotCnt(searchVO);
		assertFalse(vcRemedyAprvService.selectVcRemedyAprvList(searchVO).isEmpty());
		vcRemedyAprvService.deleteVcRemedyAprv(vo);
		assertEquals(before - 1, vcRemedyAprvService.selectVcRemedyAprvListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		VcRemedyAtchVO vo = new VcRemedyAtchVO();
		vo.setRemedyNo("VR000002024001");
		vo.setAtchSeq("99");
		vo.setRemedyNm("과제명 1");
		vo.setCostAmt("2500000");
		vo.setAtchTypeCd("04");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00002839");
		vo.setFileSize("5");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220314");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcRemedyAtchService.insertVcRemedyAtch(vo);
		vo.setRemedyNm("수정");
		vcRemedyAtchService.updateVcRemedyAtch(vo);
		assertEquals("수정", vcRemedyAtchService.selectVcRemedyAtch(vo).getRemedyNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcRemedyAtchService.selectVcRemedyAtchListTotCnt(searchVO);
		assertFalse(vcRemedyAtchService.selectVcRemedyAtchList(searchVO).isEmpty());
		vcRemedyAtchService.deleteVcRemedyAtch(vo);
		assertEquals(before - 1, vcRemedyAtchService.selectVcRemedyAtchListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		VcRemedyMonClsVO vo = new VcRemedyMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00001335");
		vo.setSumGubunCd("04");
		vo.setOpenCnt("421");
		vo.setOpenAmt("1000000");
		vo.setIncAmt("100000");
		vo.setDecAmt("1000000");
		vo.setCloseCnt("435");
		vo.setCloseAmt("1000000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20240116");
		vo.setCloseYn("Y");
		vo.setReopenCnt("1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcRemedyMonClsService.insertVcRemedyMonCls(vo);
		vo.setCloseUserId("수정");
		vcRemedyMonClsService.updateVcRemedyMonCls(vo);
		assertEquals("수정", vcRemedyMonClsService.selectVcRemedyMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcRemedyMonClsService.selectVcRemedyMonClsListTotCnt(searchVO);
		assertFalse(vcRemedyMonClsService.selectVcRemedyMonClsList(searchVO).isEmpty());
		vcRemedyMonClsService.deleteVcRemedyMonCls(vo);
		assertEquals(before - 1, vcRemedyMonClsService.selectVcRemedyMonClsListTotCnt(searchVO));
	}
}
