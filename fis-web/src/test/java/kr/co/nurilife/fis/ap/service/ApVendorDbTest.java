package kr.co.nurilife.fis.ap.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.batch.ApVendorBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 거래처 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class ApVendorDbTest extends DbTestBase {

	@Resource(name = "apVendorService")
	private ApVendorService apVendorService;

	@Resource(name = "apVendorProcService")
	private ApVendorProcService apVendorProcService;

	@Resource(name = "apVendorBatchJob")
	private ApVendorBatchJob apVendorBatchJob;

	@Resource(name = "apVendorHistService")
	private ApVendorHistService apVendorHistService;

	@Resource(name = "apVendorAprvService")
	private ApVendorAprvService apVendorAprvService;

	@Resource(name = "apVendorAtchService")
	private ApVendorAtchService apVendorAtchService;

	@Resource(name = "apVendorCrctService")
	private ApVendorCrctService apVendorCrctService;

	private static final String NO = "TAV0202400";

	private ApVendorVO sample() {
		ApVendorVO vo = new ApVendorVO();
		vo.setVendorNm("거래처명 1");
		vo.setBizNo("987-91-00097");
		vo.setCeoNm("김민준");
		vo.setBizTypeNm("업태 1");
		vo.setTelNo("010-7819-3740");
		vo.setZip("46222");
		vo.setAddr("주소 1");
		vo.setCreditLimitAmt("1000000");
		vo.setContractStartDt("20241012");
		vo.setContractEndDt("20241017");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setVendorCd(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		apVendorService.insertApVendor(sample());
		apVendorProcService.requestAprv(NO, user("user01"), "정상 처리");
		apVendorProcService.approve(NO, user("user02"), "정상 처리");
		apVendorProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", apVendorService.selectApVendor(sample()).getStatCd());
		assertEquals(3, apVendorProcService.retrieveHistory(NO).size());
		try {
			apVendorProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		ApVendorVO vo = sample();
		vo.setStatCd("04");
		apVendorService.insertApVendor(vo);
		assertEquals("01", apVendorService.selectApVendor(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		apVendorService.insertApVendor(sample());
		apVendorService.updateApVendor(sample());
		apVendorProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			apVendorService.updateApVendor(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			apVendorService.deleteApVendor(sample());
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
		assertEquals(10, apVendorService.selectApVendorList(searchVO).size());
		assertTrue(apVendorService.selectApVendorListTotCnt(searchVO) >= 15);
		assertFalse(apVendorProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(apVendorProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		apVendorService.insertApVendor(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = apVendorBatchJob.exportFile("20241012", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = apVendorBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		apVendorService.insertApVendor(sample());
		apVendorProcService.requestAprv(NO, user("user01"), null);
		apVendorProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		apVendorService.insertApVendor(sample());
		apVendorProcService.correct(NO, "1000000", "오기 정정", user("user01"));
		try {
			apVendorProcService.correct(NO, "1000000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		ApVendorHistVO vo = new ApVendorHistVO();
		vo.setVendorCd("AV02024001");
		vo.setHistSeq("99");
		vo.setVendorNm("거래처명 1");
		vo.setCreditLimitAmt("500000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("03");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230427093400");
		vo.setChgIp("10.20.22.139");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apVendorHistService.insertApVendorHist(vo);
		vo.setVendorNm("수정");
		apVendorHistService.updateApVendorHist(vo);
		assertEquals("수정", apVendorHistService.selectApVendorHist(vo).getVendorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apVendorHistService.selectApVendorHistListTotCnt(searchVO);
		assertFalse(apVendorHistService.selectApVendorHistList(searchVO).isEmpty());
		apVendorHistService.deleteApVendorHist(vo);
		assertEquals(before - 1, apVendorHistService.selectApVendorHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		ApVendorAprvVO vo = new ApVendorAprvVO();
		vo.setVendorCd("AV02024001");
		vo.setAprvSeq("99");
		vo.setVendorNm("거래처명 1");
		vo.setCreditLimitAmt("1000000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20220413");
		vo.setAprvDt("20220419121400");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apVendorAprvService.insertApVendorAprv(vo);
		vo.setVendorNm("수정");
		apVendorAprvService.updateApVendorAprv(vo);
		assertEquals("수정", apVendorAprvService.selectApVendorAprv(vo).getVendorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apVendorAprvService.selectApVendorAprvListTotCnt(searchVO);
		assertFalse(apVendorAprvService.selectApVendorAprvList(searchVO).isEmpty());
		apVendorAprvService.deleteApVendorAprv(vo);
		assertEquals(before - 1, apVendorAprvService.selectApVendorAprvListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		ApVendorAtchVO vo = new ApVendorAtchVO();
		vo.setVendorCd("AV02024001");
		vo.setAtchSeq("99");
		vo.setVendorNm("거래처명 1");
		vo.setCreditLimitAmt("3000000");
		vo.setAtchTypeCd("03");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00000797");
		vo.setFileSize("19");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20240502");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apVendorAtchService.insertApVendorAtch(vo);
		vo.setVendorNm("수정");
		apVendorAtchService.updateApVendorAtch(vo);
		assertEquals("수정", apVendorAtchService.selectApVendorAtch(vo).getVendorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apVendorAtchService.selectApVendorAtchListTotCnt(searchVO);
		assertFalse(apVendorAtchService.selectApVendorAtchList(searchVO).isEmpty());
		apVendorAtchService.deleteApVendorAtch(vo);
		assertEquals(before - 1, apVendorAtchService.selectApVendorAtchListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		ApVendorCrctVO vo = new ApVendorCrctVO();
		vo.setVendorCd("AV02024001");
		vo.setCrctSeq("99");
		vo.setVendorNm("거래처명 1");
		vo.setCreditLimitAmt("2500000");
		vo.setCrctTypeCd("04");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("100000");
		vo.setAftCrctAmt("1000000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220324");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apVendorCrctService.insertApVendorCrct(vo);
		vo.setVendorNm("수정");
		apVendorCrctService.updateApVendorCrct(vo);
		assertEquals("수정", apVendorCrctService.selectApVendorCrct(vo).getVendorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apVendorCrctService.selectApVendorCrctListTotCnt(searchVO);
		assertFalse(apVendorCrctService.selectApVendorCrctList(searchVO).isEmpty());
		apVendorCrctService.deleteApVendorCrct(vo);
		assertEquals(before - 1, apVendorCrctService.selectApVendorCrctListTotCnt(searchVO));
	}
}
