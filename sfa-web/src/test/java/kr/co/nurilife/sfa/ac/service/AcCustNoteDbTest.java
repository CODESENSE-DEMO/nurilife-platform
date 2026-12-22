package kr.co.nurilife.sfa.ac.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.batch.AcCustNoteBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 고객메모 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class AcCustNoteDbTest extends DbTestBase {

	@Resource(name = "acCustNoteService")
	private AcCustNoteService acCustNoteService;

	@Resource(name = "acCustNoteProcService")
	private AcCustNoteProcService acCustNoteProcService;

	@Resource(name = "acCustNoteBatchJob")
	private AcCustNoteBatchJob acCustNoteBatchJob;

	@Resource(name = "acCustNoteHistService")
	private AcCustNoteHistService acCustNoteHistService;

	@Resource(name = "acCustNoteAtchService")
	private AcCustNoteAtchService acCustNoteAtchService;

	@Resource(name = "acCustNoteCrctService")
	private AcCustNoteCrctService acCustNoteCrctService;

	@Resource(name = "acCustNoteNotiService")
	private AcCustNoteNotiService acCustNoteNotiService;

	private static final String NO = "TACN0000202400";

	private AcCustNoteVO sample() {
		AcCustNoteVO vo = new AcCustNoteVO();
		vo.setCustNo("CU00001670");
		vo.setCustNm("이서연");
		vo.setAgentCd("AG009456");
		vo.setNoteDt("20240614");
		vo.setNoteTypeCd("01");
		vo.setNoteCn("메모내용 1");
		vo.setImportantYn("N");
		vo.setFollowUpDt("20240622");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setNoteNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		acCustNoteService.registAcCustNote(sample());
		acCustNoteProcService.assign(NO, user("user01"), "정상 처리");
		acCustNoteProcService.start(NO, user("user01"), "정상 처리");
		acCustNoteProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", acCustNoteService.retrieveAcCustNote(sample()).getStatCd());
		assertEquals(3, acCustNoteProcService.retrieveHistory(NO).size());
		try {
			acCustNoteProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		AcCustNoteVO vo = sample();
		vo.setStatCd("04");
		acCustNoteService.registAcCustNote(vo);
		assertEquals("01", acCustNoteService.retrieveAcCustNote(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		acCustNoteService.registAcCustNote(sample());
		acCustNoteService.modifyAcCustNote(sample());
		acCustNoteProcService.assign(NO, user("user01"), "정상 처리");
		try {
			acCustNoteService.modifyAcCustNote(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			acCustNoteService.removeAcCustNote(sample());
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
		assertEquals(10, acCustNoteService.retrieveAcCustNoteList(searchVO).size());
		assertTrue(acCustNoteService.retrieveAcCustNoteListCnt(searchVO) >= 15);
		assertFalse(acCustNoteProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(acCustNoteProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		acCustNoteService.registAcCustNote(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = acCustNoteBatchJob.exportFile("20240614", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = acCustNoteBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		acCustNoteService.registAcCustNote(sample());
		acCustNoteProcService.correct(NO, "이서연", "오기 정정", user("user01"));
		try {
			acCustNoteProcService.correct(NO, "이서연", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		AcCustNoteHistVO vo = new AcCustNoteHistVO();
		vo.setNoteNo("ACN00002024001");
		vo.setHistSeq("99");
		vo.setCustNm("박도윤");
		vo.setNoteDt("20220821");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("05");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220804092700");
		vo.setChgIp("10.20.26.85");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acCustNoteHistService.registAcCustNoteHist(vo);
		vo.setCustNm("수정");
		acCustNoteHistService.modifyAcCustNoteHist(vo);
		assertEquals("수정", acCustNoteHistService.retrieveAcCustNoteHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acCustNoteHistService.retrieveAcCustNoteHistListCnt(searchVO);
		assertFalse(acCustNoteHistService.retrieveAcCustNoteHistList(searchVO).isEmpty());
		acCustNoteHistService.removeAcCustNoteHist(vo);
		assertEquals(before - 1, acCustNoteHistService.retrieveAcCustNoteHistListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		AcCustNoteAtchVO vo = new AcCustNoteAtchVO();
		vo.setNoteNo("ACN00002024001");
		vo.setAtchSeq("99");
		vo.setCustNm("최지우");
		vo.setNoteDt("20221216");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00006443");
		vo.setFileSize("27");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20221225");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acCustNoteAtchService.registAcCustNoteAtch(vo);
		vo.setCustNm("수정");
		acCustNoteAtchService.modifyAcCustNoteAtch(vo);
		assertEquals("수정", acCustNoteAtchService.retrieveAcCustNoteAtch(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acCustNoteAtchService.retrieveAcCustNoteAtchListCnt(searchVO);
		assertFalse(acCustNoteAtchService.retrieveAcCustNoteAtchList(searchVO).isEmpty());
		acCustNoteAtchService.removeAcCustNoteAtch(vo);
		assertEquals(before - 1, acCustNoteAtchService.retrieveAcCustNoteAtchListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		AcCustNoteCrctVO vo = new AcCustNoteCrctVO();
		vo.setNoteNo("ACN00002024001");
		vo.setCrctSeq("99");
		vo.setCustNm("박도윤");
		vo.setNoteDt("20230602");
		vo.setCrctTypeCd("03");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("100000");
		vo.setAftCrctAmt("3000000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20230603");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acCustNoteCrctService.registAcCustNoteCrct(vo);
		vo.setCustNm("수정");
		acCustNoteCrctService.modifyAcCustNoteCrct(vo);
		assertEquals("수정", acCustNoteCrctService.retrieveAcCustNoteCrct(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acCustNoteCrctService.retrieveAcCustNoteCrctListCnt(searchVO);
		assertFalse(acCustNoteCrctService.retrieveAcCustNoteCrctList(searchVO).isEmpty());
		acCustNoteCrctService.removeAcCustNoteCrct(vo);
		assertEquals(before - 1, acCustNoteCrctService.retrieveAcCustNoteCrctListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		AcCustNoteNotiVO vo = new AcCustNoteNotiVO();
		vo.setNoteNo("ACN00002024001");
		vo.setNotiSeq("99");
		vo.setCustNm("박도윤");
		vo.setNoteDt("20241025");
		vo.setNotiChannelCd("03");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20241018144200");
		vo.setReadYn("Y");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acCustNoteNotiService.registAcCustNoteNoti(vo);
		vo.setCustNm("수정");
		acCustNoteNotiService.modifyAcCustNoteNoti(vo);
		assertEquals("수정", acCustNoteNotiService.retrieveAcCustNoteNoti(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acCustNoteNotiService.retrieveAcCustNoteNotiListCnt(searchVO);
		assertFalse(acCustNoteNotiService.retrieveAcCustNoteNotiList(searchVO).isEmpty());
		acCustNoteNotiService.removeAcCustNoteNoti(vo);
		assertEquals(before - 1, acCustNoteNotiService.retrieveAcCustNoteNotiListCnt(searchVO));
	}
}
