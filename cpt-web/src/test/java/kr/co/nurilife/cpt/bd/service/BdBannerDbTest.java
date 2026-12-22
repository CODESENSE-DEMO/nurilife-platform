package kr.co.nurilife.cpt.bd.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.batch.BdBannerBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 배너 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class BdBannerDbTest extends DbTestBase {

	@Resource(name = "bdBannerService")
	private BdBannerService bdBannerService;

	@Resource(name = "bdBannerProcService")
	private BdBannerProcService bdBannerProcService;

	@Resource(name = "bdBannerBatchJob")
	private BdBannerBatchJob bdBannerBatchJob;

	@Resource(name = "bdBannerHistService")
	private BdBannerHistService bdBannerHistService;

	@Resource(name = "bdBannerAprvService")
	private BdBannerAprvService bdBannerAprvService;

	@Resource(name = "bdBannerAtchService")
	private BdBannerAtchService bdBannerAtchService;

	@Resource(name = "bdBannerDaySumService")
	private BdBannerDaySumService bdBannerDaySumService;

	private static final String NO = "TBB00000202400";

	private BdBannerVO sample() {
		BdBannerVO vo = new BdBannerVO();
		vo.setBannerNm("배너명 1");
		vo.setPositionCd("01");
		vo.setImgFileNm("이미지파일명 1");
		vo.setLinkUrl("/bd/view.do?no=1");
		vo.setStartDt("20230103");
		vo.setEndDt("20230118");
		vo.setClickCnt("105");
		vo.setExposeCnt("211");
		vo.setNewWindowYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setBannerNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		bdBannerService.registBdBanner(sample());
		bdBannerProcService.verify(NO, user("user01"), "정상 처리");
		bdBannerProcService.receive(NO, user("user01"), "정상 처리");
		bdBannerProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", bdBannerService.retrieveBdBanner(sample()).getStatCd());
		assertEquals(3, bdBannerProcService.retrieveHistory(NO).size());
		try {
			bdBannerProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		BdBannerVO vo = sample();
		vo.setStatCd("04");
		bdBannerService.registBdBanner(vo);
		assertEquals("01", bdBannerService.retrieveBdBanner(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		bdBannerService.registBdBanner(sample());
		bdBannerService.modifyBdBanner(sample());
		bdBannerProcService.verify(NO, user("user01"), "정상 처리");
		try {
			bdBannerService.modifyBdBanner(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			bdBannerService.removeBdBanner(sample());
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
		assertEquals(10, bdBannerService.retrieveBdBannerList(searchVO).size());
		assertTrue(bdBannerService.retrieveBdBannerListCnt(searchVO) >= 15);
		assertFalse(bdBannerProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(bdBannerProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		bdBannerService.registBdBanner(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = bdBannerBatchJob.exportFile("20230103", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = bdBannerBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		bdBannerService.registBdBanner(sample());
		int first = bdBannerProcService.summarizeDaily("20230103", "T1");
		assertTrue(first >= 1);
		assertEquals(first, bdBannerProcService.summarizeDaily("20230103", "T2"));
		assertTrue(bdBannerBatchJob.summarize("20230103").getSuccessCnt() >= first);
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		bdBannerService.registBdBanner(sample());
		bdBannerProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			bdBannerProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		bdBannerProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		BdBannerHistVO vo = new BdBannerHistVO();
		vo.setBannerNo("BB000002024001");
		vo.setHistSeq("99");
		vo.setBannerNm("배너명 1");
		vo.setStartDt("20230413");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("04");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230419181600");
		vo.setChgIp("10.20.7.119");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdBannerHistService.registBdBannerHist(vo);
		vo.setBannerNm("수정");
		bdBannerHistService.modifyBdBannerHist(vo);
		assertEquals("수정", bdBannerHistService.retrieveBdBannerHist(vo).getBannerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdBannerHistService.retrieveBdBannerHistListCnt(searchVO);
		assertFalse(bdBannerHistService.retrieveBdBannerHistList(searchVO).isEmpty());
		bdBannerHistService.removeBdBannerHist(vo);
		assertEquals(before - 1, bdBannerHistService.retrieveBdBannerHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		BdBannerAprvVO vo = new BdBannerAprvVO();
		vo.setBannerNo("BB000002024001");
		vo.setAprvSeq("99");
		vo.setBannerNm("배너명 1");
		vo.setStartDt("20220713");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("최지우");
		vo.setReqUserId("user01");
		vo.setReqDt("20220707");
		vo.setAprvDt("20220709114800");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdBannerAprvService.registBdBannerAprv(vo);
		vo.setBannerNm("수정");
		bdBannerAprvService.modifyBdBannerAprv(vo);
		assertEquals("수정", bdBannerAprvService.retrieveBdBannerAprv(vo).getBannerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdBannerAprvService.retrieveBdBannerAprvListCnt(searchVO);
		assertFalse(bdBannerAprvService.retrieveBdBannerAprvList(searchVO).isEmpty());
		bdBannerAprvService.removeBdBannerAprv(vo);
		assertEquals(before - 1, bdBannerAprvService.retrieveBdBannerAprvListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		BdBannerAtchVO vo = new BdBannerAtchVO();
		vo.setBannerNo("BB000002024001");
		vo.setAtchSeq("99");
		vo.setBannerNm("배너명 1");
		vo.setStartDt("20230805");
		vo.setAtchTypeCd("03");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00009939");
		vo.setFileSize("13");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230823");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdBannerAtchService.registBdBannerAtch(vo);
		vo.setBannerNm("수정");
		bdBannerAtchService.modifyBdBannerAtch(vo);
		assertEquals("수정", bdBannerAtchService.retrieveBdBannerAtch(vo).getBannerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdBannerAtchService.retrieveBdBannerAtchListCnt(searchVO);
		assertFalse(bdBannerAtchService.retrieveBdBannerAtchList(searchVO).isEmpty());
		bdBannerAtchService.removeBdBannerAtch(vo);
		assertEquals(before - 1, bdBannerAtchService.retrieveBdBannerAtchListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		BdBannerDaySumVO vo = new BdBannerDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00005285");
		vo.setPositionCd("05");
		vo.setNewCnt("435");
		vo.setDoneCnt("427");
		vo.setCancelCnt("177");
		vo.setSumCnt("24");
		vo.setSumAmt("2500000");
		vo.setBefDayCnt("145");
		vo.setBefDayAmt("500000");
		vo.setMonAccumCnt("302");
		vo.setMonAccumAmt("2500000");
		vo.setJobRunNo("JO00002371");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdBannerDaySumService.registBdBannerDaySum(vo);
		vo.setJobRunNo("수정");
		bdBannerDaySumService.modifyBdBannerDaySum(vo);
		assertEquals("수정", bdBannerDaySumService.retrieveBdBannerDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdBannerDaySumService.retrieveBdBannerDaySumListCnt(searchVO);
		assertFalse(bdBannerDaySumService.retrieveBdBannerDaySumList(searchVO).isEmpty());
		bdBannerDaySumService.removeBdBannerDaySum(vo);
		assertEquals(before - 1, bdBannerDaySumService.retrieveBdBannerDaySumListCnt(searchVO));
	}
}
