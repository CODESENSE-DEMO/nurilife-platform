package kr.co.nurilife.cpt.rq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.batch.RqSurrenderReqBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 해약신청 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RqSurrenderReqDbTest extends DbTestBase {

	@Resource(name = "rqSurrenderReqService")
	private RqSurrenderReqService rqSurrenderReqService;

	@Resource(name = "rqSurrenderReqProcService")
	private RqSurrenderReqProcService rqSurrenderReqProcService;

	@Resource(name = "rqSurrenderReqBatchJob")
	private RqSurrenderReqBatchJob rqSurrenderReqBatchJob;

	@Resource(name = "rqSurrenderReqHistService")
	private RqSurrenderReqHistService rqSurrenderReqHistService;

	@Resource(name = "rqSurrenderReqAtchService")
	private RqSurrenderReqAtchService rqSurrenderReqAtchService;

	@Resource(name = "rqSurrenderReqNotiService")
	private RqSurrenderReqNotiService rqSurrenderReqNotiService;

	@Resource(name = "rqSurrenderReqAprvService")
	private RqSurrenderReqAprvService rqSurrenderReqAprvService;

	private static final String NO = "TRSR0000202400";

	private RqSurrenderReqVO sample() {
		RqSurrenderReqVO vo = new RqSurrenderReqVO();
		vo.setContNo("CO00002891");
		vo.setMemberNm("최지우");
		vo.setReqDt("20220603");
		vo.setSurrTypeCd("01");
		vo.setReasonCd("04");
		vo.setSurrenderAmt("3000000");
		vo.setTaxAmt("500000");
		vo.setPayDueDt("20220617");
		vo.setRetentionYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setSurrReqNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rqSurrenderReqService.registRqSurrenderReq(sample());
		RqSurrenderReqAtchVO atch = new RqSurrenderReqAtchVO();
		atch.setSurrReqNo(NO);
		atch.setAtchSeq("1");
		atch.setMemberNm("박도윤");
		atch.setSurrenderAmt("2500000");
		atch.setAtchTypeCd("02");
		atch.setAtchFileId("user01");
		atch.setOrignlFileNm("원파일명 1");
		atch.setFileExtsn("FI00006102");
		atch.setFileSize("28");
		atch.setUploadUserId("user01");
		atch.setUploadDt("20230511");
		atch.setDelYn("N");
		rqSurrenderReqAtchService.registRqSurrenderReqAtch(atch);
		rqSurrenderReqProcService.verify(NO, user("user01"), "정상 처리");
		rqSurrenderReqProcService.receive(NO, user("user01"), "정상 처리");
		rqSurrenderReqProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", rqSurrenderReqService.retrieveRqSurrenderReq(sample()).getStatCd());
		assertEquals(3, rqSurrenderReqProcService.retrieveHistory(NO).size());
		try {
			rqSurrenderReqProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RqSurrenderReqVO vo = sample();
		vo.setStatCd("04");
		rqSurrenderReqService.registRqSurrenderReq(vo);
		assertEquals("01", rqSurrenderReqService.retrieveRqSurrenderReq(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rqSurrenderReqService.registRqSurrenderReq(sample());
		rqSurrenderReqService.modifyRqSurrenderReq(sample());
		rqSurrenderReqProcService.verify(NO, user("user01"), "정상 처리");
		try {
			rqSurrenderReqService.modifyRqSurrenderReq(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rqSurrenderReqService.removeRqSurrenderReq(sample());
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
		assertEquals(10, rqSurrenderReqService.retrieveRqSurrenderReqList(searchVO).size());
		assertTrue(rqSurrenderReqService.retrieveRqSurrenderReqListCnt(searchVO) >= 15);
		assertFalse(rqSurrenderReqProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rqSurrenderReqProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rqSurrenderReqService.registRqSurrenderReq(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rqSurrenderReqBatchJob.exportFile("20220603", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rqSurrenderReqBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		rqSurrenderReqService.registRqSurrenderReq(sample());
		rqSurrenderReqProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			rqSurrenderReqProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		rqSurrenderReqProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RqSurrenderReqHistVO vo = new RqSurrenderReqHistVO();
		vo.setSurrReqNo("RSR00002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("박도윤");
		vo.setSurrenderAmt("500000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("04");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220713091200");
		vo.setChgIp("10.20.15.247");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqSurrenderReqHistService.registRqSurrenderReqHist(vo);
		vo.setMemberNm("수정");
		rqSurrenderReqHistService.modifyRqSurrenderReqHist(vo);
		assertEquals("수정", rqSurrenderReqHistService.retrieveRqSurrenderReqHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqSurrenderReqHistService.retrieveRqSurrenderReqHistListCnt(searchVO);
		assertFalse(rqSurrenderReqHistService.retrieveRqSurrenderReqHistList(searchVO).isEmpty());
		rqSurrenderReqHistService.removeRqSurrenderReqHist(vo);
		assertEquals(before - 1, rqSurrenderReqHistService.retrieveRqSurrenderReqHistListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		RqSurrenderReqAtchVO vo = new RqSurrenderReqAtchVO();
		vo.setSurrReqNo("RSR00002024001");
		vo.setAtchSeq("99");
		vo.setMemberNm("박도윤");
		vo.setSurrenderAmt("2500000");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00006102");
		vo.setFileSize("28");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230511");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqSurrenderReqAtchService.registRqSurrenderReqAtch(vo);
		vo.setMemberNm("수정");
		rqSurrenderReqAtchService.modifyRqSurrenderReqAtch(vo);
		assertEquals("수정", rqSurrenderReqAtchService.retrieveRqSurrenderReqAtch(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqSurrenderReqAtchService.retrieveRqSurrenderReqAtchListCnt(searchVO);
		assertFalse(rqSurrenderReqAtchService.retrieveRqSurrenderReqAtchList(searchVO).isEmpty());
		rqSurrenderReqAtchService.removeRqSurrenderReqAtch(vo);
		assertEquals(before - 1, rqSurrenderReqAtchService.retrieveRqSurrenderReqAtchListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		RqSurrenderReqNotiVO vo = new RqSurrenderReqNotiVO();
		vo.setSurrReqNo("RSR00002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("이서연");
		vo.setSurrenderAmt("500000");
		vo.setNotiChannelCd("02");
		vo.setNotiTypeCd("01");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20221105092100");
		vo.setReadYn("Y");
		vo.setSendResultCd("05");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqSurrenderReqNotiService.registRqSurrenderReqNoti(vo);
		vo.setMemberNm("수정");
		rqSurrenderReqNotiService.modifyRqSurrenderReqNoti(vo);
		assertEquals("수정", rqSurrenderReqNotiService.retrieveRqSurrenderReqNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqSurrenderReqNotiService.retrieveRqSurrenderReqNotiListCnt(searchVO);
		assertFalse(rqSurrenderReqNotiService.retrieveRqSurrenderReqNotiList(searchVO).isEmpty());
		rqSurrenderReqNotiService.removeRqSurrenderReqNoti(vo);
		assertEquals(before - 1, rqSurrenderReqNotiService.retrieveRqSurrenderReqNotiListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		RqSurrenderReqAprvVO vo = new RqSurrenderReqAprvVO();
		vo.setSurrReqNo("RSR00002024001");
		vo.setAprvSeq("99");
		vo.setMemberNm("이서연");
		vo.setSurrenderAmt("300000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("이서연");
		vo.setReqUserId("user01");
		vo.setReqDt("20230410");
		vo.setAprvDt("20230418105700");
		vo.setAprvStatCd("04");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqSurrenderReqAprvService.registRqSurrenderReqAprv(vo);
		vo.setMemberNm("수정");
		rqSurrenderReqAprvService.modifyRqSurrenderReqAprv(vo);
		assertEquals("수정", rqSurrenderReqAprvService.retrieveRqSurrenderReqAprv(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqSurrenderReqAprvService.retrieveRqSurrenderReqAprvListCnt(searchVO);
		assertFalse(rqSurrenderReqAprvService.retrieveRqSurrenderReqAprvList(searchVO).isEmpty());
		rqSurrenderReqAprvService.removeRqSurrenderReqAprv(vo);
		assertEquals(before - 1, rqSurrenderReqAprvService.retrieveRqSurrenderReqAprvListCnt(searchVO));
	}
}
