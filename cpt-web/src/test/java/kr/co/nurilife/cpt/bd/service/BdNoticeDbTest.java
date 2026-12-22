package kr.co.nurilife.cpt.bd.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.batch.BdNoticeBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 공지사항 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class BdNoticeDbTest extends DbTestBase {

	@Resource(name = "bdNoticeService")
	private BdNoticeService bdNoticeService;

	@Resource(name = "bdNoticeProcService")
	private BdNoticeProcService bdNoticeProcService;

	@Resource(name = "bdNoticeBatchJob")
	private BdNoticeBatchJob bdNoticeBatchJob;

	@Resource(name = "bdNoticeHistService")
	private BdNoticeHistService bdNoticeHistService;

	@Resource(name = "bdNoticeAprvService")
	private BdNoticeAprvService bdNoticeAprvService;

	@Resource(name = "bdNoticeAtchService")
	private BdNoticeAtchService bdNoticeAtchService;

	@Resource(name = "bdNoticeCrctService")
	private BdNoticeCrctService bdNoticeCrctService;

	private static final String NO = "TBN00000202400";

	private BdNoticeVO sample() {
		BdNoticeVO vo = new BdNoticeVO();
		vo.setNoticeNm("공지제목 1");
		vo.setNoticeCn("공지내용 1");
		vo.setNoticeTypeCd("02");
		vo.setStartDt("20230217");
		vo.setEndDt("20230220");
		vo.setViewCnt("328");
		vo.setTopYn("N");
		vo.setPopupYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setNoticeNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		bdNoticeService.registBdNotice(sample());
		bdNoticeProcService.verify(NO, user("user01"), "정상 처리");
		bdNoticeProcService.receive(NO, user("user01"), "정상 처리");
		bdNoticeProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", bdNoticeService.retrieveBdNotice(sample()).getStatCd());
		assertEquals(3, bdNoticeProcService.retrieveHistory(NO).size());
		try {
			bdNoticeProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		BdNoticeVO vo = sample();
		vo.setStatCd("04");
		bdNoticeService.registBdNotice(vo);
		assertEquals("01", bdNoticeService.retrieveBdNotice(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		bdNoticeService.registBdNotice(sample());
		bdNoticeService.modifyBdNotice(sample());
		bdNoticeProcService.verify(NO, user("user01"), "정상 처리");
		try {
			bdNoticeService.modifyBdNotice(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			bdNoticeService.removeBdNotice(sample());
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
		assertEquals(10, bdNoticeService.retrieveBdNoticeList(searchVO).size());
		assertTrue(bdNoticeService.retrieveBdNoticeListCnt(searchVO) >= 15);
		assertFalse(bdNoticeProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(bdNoticeProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		bdNoticeService.registBdNotice(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = bdNoticeBatchJob.exportFile("20230217", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = bdNoticeBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		bdNoticeService.registBdNotice(sample());
		bdNoticeProcService.correct(NO, "공지제목 1", "오기 정정", user("user01"));
		try {
			bdNoticeProcService.correct(NO, "공지제목 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		bdNoticeService.registBdNotice(sample());
		bdNoticeProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			bdNoticeProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		bdNoticeProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		BdNoticeHistVO vo = new BdNoticeHistVO();
		vo.setNoticeNo("BN000002024001");
		vo.setHistSeq("99");
		vo.setNoticeNm("공지제목 1");
		vo.setStartDt("20230406");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("03");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230428100400");
		vo.setChgIp("10.20.14.19");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdNoticeHistService.registBdNoticeHist(vo);
		vo.setNoticeNm("수정");
		bdNoticeHistService.modifyBdNoticeHist(vo);
		assertEquals("수정", bdNoticeHistService.retrieveBdNoticeHist(vo).getNoticeNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdNoticeHistService.retrieveBdNoticeHistListCnt(searchVO);
		assertFalse(bdNoticeHistService.retrieveBdNoticeHistList(searchVO).isEmpty());
		bdNoticeHistService.removeBdNoticeHist(vo);
		assertEquals(before - 1, bdNoticeHistService.retrieveBdNoticeHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		BdNoticeAprvVO vo = new BdNoticeAprvVO();
		vo.setNoticeNo("BN000002024001");
		vo.setAprvSeq("99");
		vo.setNoticeNm("공지제목 1");
		vo.setStartDt("20230517");
		vo.setAprvStepCd("01");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20230526");
		vo.setAprvDt("20230505110100");
		vo.setAprvStatCd("04");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdNoticeAprvService.registBdNoticeAprv(vo);
		vo.setNoticeNm("수정");
		bdNoticeAprvService.modifyBdNoticeAprv(vo);
		assertEquals("수정", bdNoticeAprvService.retrieveBdNoticeAprv(vo).getNoticeNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdNoticeAprvService.retrieveBdNoticeAprvListCnt(searchVO);
		assertFalse(bdNoticeAprvService.retrieveBdNoticeAprvList(searchVO).isEmpty());
		bdNoticeAprvService.removeBdNoticeAprv(vo);
		assertEquals(before - 1, bdNoticeAprvService.retrieveBdNoticeAprvListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		BdNoticeAtchVO vo = new BdNoticeAtchVO();
		vo.setNoticeNo("BN000002024001");
		vo.setAtchSeq("99");
		vo.setNoticeNm("공지제목 1");
		vo.setStartDt("20240517");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00003874");
		vo.setFileSize("20");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20240508");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdNoticeAtchService.registBdNoticeAtch(vo);
		vo.setNoticeNm("수정");
		bdNoticeAtchService.modifyBdNoticeAtch(vo);
		assertEquals("수정", bdNoticeAtchService.retrieveBdNoticeAtch(vo).getNoticeNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdNoticeAtchService.retrieveBdNoticeAtchListCnt(searchVO);
		assertFalse(bdNoticeAtchService.retrieveBdNoticeAtchList(searchVO).isEmpty());
		bdNoticeAtchService.removeBdNoticeAtch(vo);
		assertEquals(before - 1, bdNoticeAtchService.retrieveBdNoticeAtchListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		BdNoticeCrctVO vo = new BdNoticeCrctVO();
		vo.setNoticeNo("BN000002024001");
		vo.setCrctSeq("99");
		vo.setNoticeNm("공지제목 1");
		vo.setStartDt("20220513");
		vo.setCrctTypeCd("04");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("300000");
		vo.setAftCrctAmt("500000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220525");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		bdNoticeCrctService.registBdNoticeCrct(vo);
		vo.setNoticeNm("수정");
		bdNoticeCrctService.modifyBdNoticeCrct(vo);
		assertEquals("수정", bdNoticeCrctService.retrieveBdNoticeCrct(vo).getNoticeNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = bdNoticeCrctService.retrieveBdNoticeCrctListCnt(searchVO);
		assertFalse(bdNoticeCrctService.retrieveBdNoticeCrctList(searchVO).isEmpty());
		bdNoticeCrctService.removeBdNoticeCrct(vo);
		assertEquals(before - 1, bdNoticeCrctService.retrieveBdNoticeCrctListCnt(searchVO));
	}
}
