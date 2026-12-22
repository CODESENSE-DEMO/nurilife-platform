package kr.co.nurilife.fis.fa.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.batch.FaAssetBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 고정자산 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class FaAssetDbTest extends DbTestBase {

	@Resource(name = "faAssetService")
	private FaAssetService faAssetService;

	@Resource(name = "faAssetProcService")
	private FaAssetProcService faAssetProcService;

	@Resource(name = "faAssetBatchJob")
	private FaAssetBatchJob faAssetBatchJob;

	@Resource(name = "faAssetHistService")
	private FaAssetHistService faAssetHistService;

	@Resource(name = "faAssetAprvService")
	private FaAssetAprvService faAssetAprvService;

	@Resource(name = "faAssetMonClsService")
	private FaAssetMonClsService faAssetMonClsService;

	@Resource(name = "faAssetCrctService")
	private FaAssetCrctService faAssetCrctService;

	private static final String NO = "TFA00000202400";

	private FaAssetVO sample() {
		FaAssetVO vo = new FaAssetVO();
		vo.setAssetNm("자산명 1");
		vo.setAssetTypeCd("01");
		vo.setAcquireDt("20231018");
		vo.setAcquireAmt("300000");
		vo.setResidualAmt("300000");
		vo.setUsefulYy("1");
		vo.setDeprMethodCd("04");
		vo.setDeprAccumAmt("0");
		vo.setLocationNm("설치장소 1");
		vo.setInsureYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setAssetNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		faAssetService.insertFaAsset(sample());
		faAssetProcService.requestAprv(NO, user("user01"), "정상 처리");
		faAssetProcService.approve(NO, user("user02"), "정상 처리");
		faAssetProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", faAssetService.selectFaAsset(sample()).getStatCd());
		assertEquals(3, faAssetProcService.retrieveHistory(NO).size());
		try {
			faAssetProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		FaAssetVO vo = sample();
		vo.setStatCd("04");
		faAssetService.insertFaAsset(vo);
		assertEquals("01", faAssetService.selectFaAsset(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		faAssetService.insertFaAsset(sample());
		faAssetService.updateFaAsset(sample());
		faAssetProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			faAssetService.updateFaAsset(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			faAssetService.deleteFaAsset(sample());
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
		assertEquals(10, faAssetService.selectFaAssetList(searchVO).size());
		assertTrue(faAssetService.selectFaAssetListTotCnt(searchVO) >= 15);
		assertFalse(faAssetProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(faAssetProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		faAssetService.insertFaAsset(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = faAssetBatchJob.exportFile("20231018", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = faAssetBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		faAssetService.insertFaAsset(sample());
		faAssetProcService.requestAprv(NO, user("user01"), null);
		faAssetProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		faAssetService.insertFaAsset(sample());
		int rows = faAssetProcService.closeMonth("202310", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(faAssetProcService.closeMonth(DtUtil.addYm("202310", 1), user("user01")) >= rows);
		try {
			faAssetProcService.reopenMonth("202310", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		faAssetProcService.reopenMonth(DtUtil.addYm("202310", 1), user("user01"));
		faAssetProcService.reopenMonth("202310", user("user01"));
		assertEquals(rows, faAssetProcService.closeMonth("202310", user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		faAssetService.insertFaAsset(sample());
		faAssetProcService.correct(NO, "300000", "오기 정정", user("user01"));
		try {
			faAssetProcService.correct(NO, "300000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		FaAssetHistVO vo = new FaAssetHistVO();
		vo.setAssetNo("FA000002024001");
		vo.setHistSeq("99");
		vo.setAssetNm("자산명 1");
		vo.setAcquireAmt("100000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("02");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240409160500");
		vo.setChgIp("10.20.6.16");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		faAssetHistService.insertFaAssetHist(vo);
		vo.setAssetNm("수정");
		faAssetHistService.updateFaAssetHist(vo);
		assertEquals("수정", faAssetHistService.selectFaAssetHist(vo).getAssetNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = faAssetHistService.selectFaAssetHistListTotCnt(searchVO);
		assertFalse(faAssetHistService.selectFaAssetHistList(searchVO).isEmpty());
		faAssetHistService.deleteFaAssetHist(vo);
		assertEquals(before - 1, faAssetHistService.selectFaAssetHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		FaAssetAprvVO vo = new FaAssetAprvVO();
		vo.setAssetNo("FA000002024001");
		vo.setAprvSeq("99");
		vo.setAssetNm("자산명 1");
		vo.setAcquireAmt("3000000");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20230818");
		vo.setAprvDt("20230812150900");
		vo.setAprvStatCd("05");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		faAssetAprvService.insertFaAssetAprv(vo);
		vo.setAssetNm("수정");
		faAssetAprvService.updateFaAssetAprv(vo);
		assertEquals("수정", faAssetAprvService.selectFaAssetAprv(vo).getAssetNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = faAssetAprvService.selectFaAssetAprvListTotCnt(searchVO);
		assertFalse(faAssetAprvService.selectFaAssetAprvList(searchVO).isEmpty());
		faAssetAprvService.deleteFaAssetAprv(vo);
		assertEquals(before - 1, faAssetAprvService.selectFaAssetAprvListTotCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		FaAssetMonClsVO vo = new FaAssetMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00000565");
		vo.setAssetTypeCd("03");
		vo.setOpenCnt("70");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("2500000");
		vo.setDecAmt("3000000");
		vo.setCloseCnt("224");
		vo.setCloseAmt("3000000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20231213");
		vo.setCloseYn("Y");
		vo.setReopenCnt("308");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		faAssetMonClsService.insertFaAssetMonCls(vo);
		vo.setCloseUserId("수정");
		faAssetMonClsService.updateFaAssetMonCls(vo);
		assertEquals("수정", faAssetMonClsService.selectFaAssetMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = faAssetMonClsService.selectFaAssetMonClsListTotCnt(searchVO);
		assertFalse(faAssetMonClsService.selectFaAssetMonClsList(searchVO).isEmpty());
		faAssetMonClsService.deleteFaAssetMonCls(vo);
		assertEquals(before - 1, faAssetMonClsService.selectFaAssetMonClsListTotCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		FaAssetCrctVO vo = new FaAssetCrctVO();
		vo.setAssetNo("FA000002024001");
		vo.setCrctSeq("99");
		vo.setAssetNm("자산명 1");
		vo.setAcquireAmt("500000");
		vo.setCrctTypeCd("04");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("300000");
		vo.setAftCrctAmt("100000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20230325");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		faAssetCrctService.insertFaAssetCrct(vo);
		vo.setAssetNm("수정");
		faAssetCrctService.updateFaAssetCrct(vo);
		assertEquals("수정", faAssetCrctService.selectFaAssetCrct(vo).getAssetNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = faAssetCrctService.selectFaAssetCrctListTotCnt(searchVO);
		assertFalse(faAssetCrctService.selectFaAssetCrctList(searchVO).isEmpty());
		faAssetCrctService.deleteFaAssetCrct(vo);
		assertEquals(before - 1, faAssetCrctService.selectFaAssetCrctListTotCnt(searchVO));
	}
}
