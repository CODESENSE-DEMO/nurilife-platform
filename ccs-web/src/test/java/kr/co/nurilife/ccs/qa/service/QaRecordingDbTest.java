package kr.co.nurilife.ccs.qa.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.batch.QaRecordingBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 녹취 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class QaRecordingDbTest extends DbTestBase {

	@Resource(name = "qaRecordingService")
	private QaRecordingService qaRecordingService;

	@Resource(name = "qaRecordingProcService")
	private QaRecordingProcService qaRecordingProcService;

	@Resource(name = "qaRecordingBatchJob")
	private QaRecordingBatchJob qaRecordingBatchJob;

	@Resource(name = "qaRecordingHistService")
	private QaRecordingHistService qaRecordingHistService;

	@Resource(name = "qaRecordingAtchService")
	private QaRecordingAtchService qaRecordingAtchService;

	@Resource(name = "qaRecordingTrgtService")
	private QaRecordingTrgtService qaRecordingTrgtService;

	@Resource(name = "qaRecordingErrService")
	private QaRecordingErrService qaRecordingErrService;

	private static final String NO = "TQR000002024001";

	private QaRecordingVO sample() {
		QaRecordingVO vo = new QaRecordingVO();
		vo.setCallNo("CIC00002024001");
		vo.setRecordDt("20240802");
		vo.setAgentNm("최지우");
		vo.setFilePathNm("파일경로명 1");
		vo.setPlaySec("25");
		vo.setFileSize("1");
		vo.setRetentionDt("20240828");
		vo.setEncryptYn("N");
		vo.setSttYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setRecordNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		qaRecordingService.insertQaRecording(sample());
		qaRecordingProcService.allocate(NO, user("user01"), "정상 처리");
		qaRecordingProcService.begin(NO, user("user01"), "정상 처리");
		qaRecordingProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", qaRecordingService.selectQaRecording(sample()).getStatCd());
		assertEquals(3, qaRecordingProcService.retrieveHistory(NO).size());
		try {
			qaRecordingProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		QaRecordingVO vo = sample();
		vo.setStatCd("04");
		qaRecordingService.insertQaRecording(vo);
		assertEquals("01", qaRecordingService.selectQaRecording(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		qaRecordingService.insertQaRecording(sample());
		qaRecordingService.updateQaRecording(sample());
		qaRecordingProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			qaRecordingService.updateQaRecording(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			qaRecordingService.deleteQaRecording(sample());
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
		assertEquals(10, qaRecordingService.selectQaRecordingList(searchVO).size());
		assertTrue(qaRecordingService.selectQaRecordingListTotCnt(searchVO) >= 15);
		assertFalse(qaRecordingProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(qaRecordingProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		qaRecordingService.insertQaRecording(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = qaRecordingBatchJob.exportFile("20240802", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = qaRecordingBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		qaRecordingService.insertQaRecording(sample());
		BatchResult result = qaRecordingBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", qaRecordingService.selectQaRecording(sample()).getStatCd());
		assertEquals(result.getFailCnt(), qaRecordingProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		QaRecordingHistVO vo = new QaRecordingHistVO();
		vo.setRecordNo("QR000002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("이서연");
		vo.setRecordDt("20230102");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("01");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230128103400");
		vo.setChgIp("10.20.9.178");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		qaRecordingHistService.insertQaRecordingHist(vo);
		vo.setAgentNm("수정");
		qaRecordingHistService.updateQaRecordingHist(vo);
		assertEquals("수정", qaRecordingHistService.selectQaRecordingHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = qaRecordingHistService.selectQaRecordingHistListTotCnt(searchVO);
		assertFalse(qaRecordingHistService.selectQaRecordingHistList(searchVO).isEmpty());
		qaRecordingHistService.deleteQaRecordingHist(vo);
		assertEquals(before - 1, qaRecordingHistService.selectQaRecordingHistListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		QaRecordingAtchVO vo = new QaRecordingAtchVO();
		vo.setRecordNo("QR000002024001");
		vo.setAtchSeq("99");
		vo.setAgentNm("박도윤");
		vo.setRecordDt("20221227");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00007803");
		vo.setFileSize("26");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20221225");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		qaRecordingAtchService.insertQaRecordingAtch(vo);
		vo.setAgentNm("수정");
		qaRecordingAtchService.updateQaRecordingAtch(vo);
		assertEquals("수정", qaRecordingAtchService.selectQaRecordingAtch(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = qaRecordingAtchService.selectQaRecordingAtchListTotCnt(searchVO);
		assertFalse(qaRecordingAtchService.selectQaRecordingAtchList(searchVO).isEmpty());
		qaRecordingAtchService.deleteQaRecordingAtch(vo);
		assertEquals(before - 1, qaRecordingAtchService.selectQaRecordingAtchListTotCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		QaRecordingTrgtVO vo = new QaRecordingTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("05");
		vo.setTrgtNo("TR00000013");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("2500000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20241022");
		vo.setProcResultCd("02");
		vo.setRetryCnt("406");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		qaRecordingTrgtService.insertQaRecordingTrgt(vo);
		vo.setTrgtNo("수정");
		qaRecordingTrgtService.updateQaRecordingTrgt(vo);
		assertEquals("수정", qaRecordingTrgtService.selectQaRecordingTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = qaRecordingTrgtService.selectQaRecordingTrgtListTotCnt(searchVO);
		assertFalse(qaRecordingTrgtService.selectQaRecordingTrgtList(searchVO).isEmpty());
		qaRecordingTrgtService.deleteQaRecordingTrgt(vo);
		assertEquals(before - 1, qaRecordingTrgtService.selectQaRecordingTrgtListTotCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		QaRecordingErrVO vo = new QaRecordingErrVO();
		vo.setRecordNo("QR000002024001");
		vo.setErrSeq("99");
		vo.setAgentNm("박도윤");
		vo.setRecordDt("20220313");
		vo.setErrCd("ER00002501");
		vo.setErrStepCd("05");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20220304185300");
		vo.setRetryCnt("455");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20220303");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		qaRecordingErrService.insertQaRecordingErr(vo);
		vo.setAgentNm("수정");
		qaRecordingErrService.updateQaRecordingErr(vo);
		assertEquals("수정", qaRecordingErrService.selectQaRecordingErr(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = qaRecordingErrService.selectQaRecordingErrListTotCnt(searchVO);
		assertFalse(qaRecordingErrService.selectQaRecordingErrList(searchVO).isEmpty());
		qaRecordingErrService.deleteQaRecordingErr(vo);
		assertEquals(before - 1, qaRecordingErrService.selectQaRecordingErrListTotCnt(searchVO));
	}
}
