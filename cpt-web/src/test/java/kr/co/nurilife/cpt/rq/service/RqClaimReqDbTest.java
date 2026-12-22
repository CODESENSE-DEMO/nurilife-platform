package kr.co.nurilife.cpt.rq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.batch.RqClaimReqBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 보험금청구 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RqClaimReqDbTest extends DbTestBase {

	@Resource(name = "rqClaimReqService")
	private RqClaimReqService rqClaimReqService;

	@Resource(name = "rqClaimReqProcService")
	private RqClaimReqProcService rqClaimReqProcService;

	@Resource(name = "rqClaimReqBatchJob")
	private RqClaimReqBatchJob rqClaimReqBatchJob;

	@Resource(name = "rqClaimReqHistService")
	private RqClaimReqHistService rqClaimReqHistService;

	@Resource(name = "rqClaimReqAtchService")
	private RqClaimReqAtchService rqClaimReqAtchService;

	@Resource(name = "rqClaimReqNotiService")
	private RqClaimReqNotiService rqClaimReqNotiService;

	@Resource(name = "rqClaimReqAprvService")
	private RqClaimReqAprvService rqClaimReqAprvService;

	private static final String NO = "TRCR0000202400";

	private RqClaimReqVO sample() {
		RqClaimReqVO vo = new RqClaimReqVO();
		vo.setContNo("CO00008949");
		vo.setMemberNo("MM000002024001");
		vo.setInsuredNm("김민준");
		vo.setAccidentDt("20230404");
		vo.setClaimTypeCd("05");
		vo.setHospitalNm("의료기관명 1");
		vo.setDiseaseCd("DI6962");
		vo.setClaimAmt("1000000");
		vo.setReceiveDt("20230423");
		vo.setBankCd("658");
		vo.setAcctNo("AC00004504");
		vo.setSimpleYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setClaimReqNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rqClaimReqService.registRqClaimReq(sample());
		rqClaimReqProcService.verify(NO, user("user01"), "정상 처리");
		rqClaimReqProcService.receive(NO, user("user01"), "정상 처리");
		rqClaimReqProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", rqClaimReqService.retrieveRqClaimReq(sample()).getStatCd());
		assertEquals(3, rqClaimReqProcService.retrieveHistory(NO).size());
		try {
			rqClaimReqProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RqClaimReqVO vo = sample();
		vo.setStatCd("04");
		rqClaimReqService.registRqClaimReq(vo);
		assertEquals("01", rqClaimReqService.retrieveRqClaimReq(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rqClaimReqService.registRqClaimReq(sample());
		rqClaimReqService.modifyRqClaimReq(sample());
		rqClaimReqProcService.verify(NO, user("user01"), "정상 처리");
		try {
			rqClaimReqService.modifyRqClaimReq(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rqClaimReqService.removeRqClaimReq(sample());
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
		assertEquals(10, rqClaimReqService.retrieveRqClaimReqList(searchVO).size());
		assertTrue(rqClaimReqService.retrieveRqClaimReqListCnt(searchVO) >= 15);
		assertFalse(rqClaimReqProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rqClaimReqProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rqClaimReqService.registRqClaimReq(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rqClaimReqBatchJob.exportFile("20230404", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rqClaimReqBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		rqClaimReqService.registRqClaimReq(sample());
		rqClaimReqProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			rqClaimReqProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		rqClaimReqProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RqClaimReqHistVO vo = new RqClaimReqHistVO();
		vo.setClaimReqNo("RCR00002024001");
		vo.setHistSeq("99");
		vo.setInsuredNm("이서연");
		vo.setClaimAmt("2500000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("02");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220213142700");
		vo.setChgIp("10.20.2.200");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqClaimReqHistService.registRqClaimReqHist(vo);
		vo.setInsuredNm("수정");
		rqClaimReqHistService.modifyRqClaimReqHist(vo);
		assertEquals("수정", rqClaimReqHistService.retrieveRqClaimReqHist(vo).getInsuredNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqClaimReqHistService.retrieveRqClaimReqHistListCnt(searchVO);
		assertFalse(rqClaimReqHistService.retrieveRqClaimReqHistList(searchVO).isEmpty());
		rqClaimReqHistService.removeRqClaimReqHist(vo);
		assertEquals(before - 1, rqClaimReqHistService.retrieveRqClaimReqHistListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		RqClaimReqAtchVO vo = new RqClaimReqAtchVO();
		vo.setClaimReqNo("RCR00002024001");
		vo.setAtchSeq("99");
		vo.setInsuredNm("김민준");
		vo.setClaimAmt("100000");
		vo.setAtchTypeCd("03");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00004303");
		vo.setFileSize("3");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230321");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqClaimReqAtchService.registRqClaimReqAtch(vo);
		vo.setInsuredNm("수정");
		rqClaimReqAtchService.modifyRqClaimReqAtch(vo);
		assertEquals("수정", rqClaimReqAtchService.retrieveRqClaimReqAtch(vo).getInsuredNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqClaimReqAtchService.retrieveRqClaimReqAtchListCnt(searchVO);
		assertFalse(rqClaimReqAtchService.retrieveRqClaimReqAtchList(searchVO).isEmpty());
		rqClaimReqAtchService.removeRqClaimReqAtch(vo);
		assertEquals(before - 1, rqClaimReqAtchService.retrieveRqClaimReqAtchListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		RqClaimReqNotiVO vo = new RqClaimReqNotiVO();
		vo.setClaimReqNo("RCR00002024001");
		vo.setNotiSeq("99");
		vo.setInsuredNm("이서연");
		vo.setClaimAmt("500000");
		vo.setNotiChannelCd("05");
		vo.setNotiTypeCd("04");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240715121500");
		vo.setReadYn("N");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqClaimReqNotiService.registRqClaimReqNoti(vo);
		vo.setInsuredNm("수정");
		rqClaimReqNotiService.modifyRqClaimReqNoti(vo);
		assertEquals("수정", rqClaimReqNotiService.retrieveRqClaimReqNoti(vo).getInsuredNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqClaimReqNotiService.retrieveRqClaimReqNotiListCnt(searchVO);
		assertFalse(rqClaimReqNotiService.retrieveRqClaimReqNotiList(searchVO).isEmpty());
		rqClaimReqNotiService.removeRqClaimReqNoti(vo);
		assertEquals(before - 1, rqClaimReqNotiService.retrieveRqClaimReqNotiListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		RqClaimReqAprvVO vo = new RqClaimReqAprvVO();
		vo.setClaimReqNo("RCR00002024001");
		vo.setAprvSeq("99");
		vo.setInsuredNm("이서연");
		vo.setClaimAmt("500000");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20221009");
		vo.setAprvDt("20221024092700");
		vo.setAprvStatCd("05");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqClaimReqAprvService.registRqClaimReqAprv(vo);
		vo.setInsuredNm("수정");
		rqClaimReqAprvService.modifyRqClaimReqAprv(vo);
		assertEquals("수정", rqClaimReqAprvService.retrieveRqClaimReqAprv(vo).getInsuredNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqClaimReqAprvService.retrieveRqClaimReqAprvListCnt(searchVO);
		assertFalse(rqClaimReqAprvService.retrieveRqClaimReqAprvList(searchVO).isEmpty());
		rqClaimReqAprvService.removeRqClaimReqAprv(vo);
		assertEquals(before - 1, rqClaimReqAprvService.retrieveRqClaimReqAprvListCnt(searchVO));
	}
}
