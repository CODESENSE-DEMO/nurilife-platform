package kr.co.nurilife.cpt.rq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.batch.RqLoanReqBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 보험계약대출신청 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RqLoanReqDbTest extends DbTestBase {

	@Resource(name = "rqLoanReqService")
	private RqLoanReqService rqLoanReqService;

	@Resource(name = "rqLoanReqProcService")
	private RqLoanReqProcService rqLoanReqProcService;

	@Resource(name = "rqLoanReqBatchJob")
	private RqLoanReqBatchJob rqLoanReqBatchJob;

	@Resource(name = "rqLoanReqHistService")
	private RqLoanReqHistService rqLoanReqHistService;

	@Resource(name = "rqLoanReqAtchService")
	private RqLoanReqAtchService rqLoanReqAtchService;

	@Resource(name = "rqLoanReqNotiService")
	private RqLoanReqNotiService rqLoanReqNotiService;

	@Resource(name = "rqLoanReqAprvService")
	private RqLoanReqAprvService rqLoanReqAprvService;

	private static final String NO = "TRLR0000202400";

	private RqLoanReqVO sample() {
		RqLoanReqVO vo = new RqLoanReqVO();
		vo.setContNo("CO00001426");
		vo.setMemberNm("최지우");
		vo.setReqDt("20230307");
		vo.setLimitAmt("1000000");
		vo.setReqAmt("100000");
		vo.setIntRate("3");
		vo.setBankCd("788");
		vo.setAcctNo("AC00001044");
		vo.setExpectPayDt("20230313");
		vo.setRevolvingYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setLoanReqNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rqLoanReqService.registRqLoanReq(sample());
		rqLoanReqProcService.verify(NO, user("user01"), "정상 처리");
		rqLoanReqProcService.receive(NO, user("user01"), "정상 처리");
		rqLoanReqProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", rqLoanReqService.retrieveRqLoanReq(sample()).getStatCd());
		assertEquals(3, rqLoanReqProcService.retrieveHistory(NO).size());
		try {
			rqLoanReqProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RqLoanReqVO vo = sample();
		vo.setStatCd("04");
		rqLoanReqService.registRqLoanReq(vo);
		assertEquals("01", rqLoanReqService.retrieveRqLoanReq(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rqLoanReqService.registRqLoanReq(sample());
		rqLoanReqService.modifyRqLoanReq(sample());
		rqLoanReqProcService.verify(NO, user("user01"), "정상 처리");
		try {
			rqLoanReqService.modifyRqLoanReq(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rqLoanReqService.removeRqLoanReq(sample());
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
		assertEquals(10, rqLoanReqService.retrieveRqLoanReqList(searchVO).size());
		assertTrue(rqLoanReqService.retrieveRqLoanReqListCnt(searchVO) >= 15);
		assertFalse(rqLoanReqProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rqLoanReqProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rqLoanReqService.registRqLoanReq(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rqLoanReqBatchJob.exportFile("20230307", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rqLoanReqBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		rqLoanReqService.registRqLoanReq(sample());
		rqLoanReqProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			rqLoanReqProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		rqLoanReqProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RqLoanReqHistVO vo = new RqLoanReqHistVO();
		vo.setLoanReqNo("RLR00002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("박도윤");
		vo.setLimitAmt("2500000");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("01");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220523092100");
		vo.setChgIp("10.20.24.66");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqLoanReqHistService.registRqLoanReqHist(vo);
		vo.setMemberNm("수정");
		rqLoanReqHistService.modifyRqLoanReqHist(vo);
		assertEquals("수정", rqLoanReqHistService.retrieveRqLoanReqHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqLoanReqHistService.retrieveRqLoanReqHistListCnt(searchVO);
		assertFalse(rqLoanReqHistService.retrieveRqLoanReqHistList(searchVO).isEmpty());
		rqLoanReqHistService.removeRqLoanReqHist(vo);
		assertEquals(before - 1, rqLoanReqHistService.retrieveRqLoanReqHistListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		RqLoanReqAtchVO vo = new RqLoanReqAtchVO();
		vo.setLoanReqNo("RLR00002024001");
		vo.setAtchSeq("99");
		vo.setMemberNm("이서연");
		vo.setLimitAmt("100000");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00000962");
		vo.setFileSize("12");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20240428");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqLoanReqAtchService.registRqLoanReqAtch(vo);
		vo.setMemberNm("수정");
		rqLoanReqAtchService.modifyRqLoanReqAtch(vo);
		assertEquals("수정", rqLoanReqAtchService.retrieveRqLoanReqAtch(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqLoanReqAtchService.retrieveRqLoanReqAtchListCnt(searchVO);
		assertFalse(rqLoanReqAtchService.retrieveRqLoanReqAtchList(searchVO).isEmpty());
		rqLoanReqAtchService.removeRqLoanReqAtch(vo);
		assertEquals(before - 1, rqLoanReqAtchService.retrieveRqLoanReqAtchListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		RqLoanReqNotiVO vo = new RqLoanReqNotiVO();
		vo.setLoanReqNo("RLR00002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("최지우");
		vo.setLimitAmt("3000000");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("05");
		vo.setRecvUserId("user01");
		vo.setRecvNm("박도윤");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240515183600");
		vo.setReadYn("Y");
		vo.setSendResultCd("05");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqLoanReqNotiService.registRqLoanReqNoti(vo);
		vo.setMemberNm("수정");
		rqLoanReqNotiService.modifyRqLoanReqNoti(vo);
		assertEquals("수정", rqLoanReqNotiService.retrieveRqLoanReqNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqLoanReqNotiService.retrieveRqLoanReqNotiListCnt(searchVO);
		assertFalse(rqLoanReqNotiService.retrieveRqLoanReqNotiList(searchVO).isEmpty());
		rqLoanReqNotiService.removeRqLoanReqNoti(vo);
		assertEquals(before - 1, rqLoanReqNotiService.retrieveRqLoanReqNotiListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		RqLoanReqAprvVO vo = new RqLoanReqAprvVO();
		vo.setLoanReqNo("RLR00002024001");
		vo.setAprvSeq("99");
		vo.setMemberNm("박도윤");
		vo.setLimitAmt("1000000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20220907");
		vo.setAprvDt("20220909165400");
		vo.setAprvStatCd("03");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqLoanReqAprvService.registRqLoanReqAprv(vo);
		vo.setMemberNm("수정");
		rqLoanReqAprvService.modifyRqLoanReqAprv(vo);
		assertEquals("수정", rqLoanReqAprvService.retrieveRqLoanReqAprv(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqLoanReqAprvService.retrieveRqLoanReqAprvListCnt(searchVO);
		assertFalse(rqLoanReqAprvService.retrieveRqLoanReqAprvList(searchVO).isEmpty());
		rqLoanReqAprvService.removeRqLoanReqAprv(vo);
		assertEquals(before - 1, rqLoanReqAprvService.retrieveRqLoanReqAprvListCnt(searchVO));
	}
}
