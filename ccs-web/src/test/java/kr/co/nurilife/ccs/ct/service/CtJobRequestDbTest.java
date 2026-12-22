package kr.co.nurilife.ccs.ct.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.batch.CtJobRequestBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 업무의뢰 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CtJobRequestDbTest extends DbTestBase {

	@Resource(name = "ctJobRequestService")
	private CtJobRequestService ctJobRequestService;

	@Resource(name = "ctJobRequestProcService")
	private CtJobRequestProcService ctJobRequestProcService;

	@Resource(name = "ctJobRequestBatchJob")
	private CtJobRequestBatchJob ctJobRequestBatchJob;

	@Resource(name = "ctJobRequestHistService")
	private CtJobRequestHistService ctJobRequestHistService;

	@Resource(name = "ctJobRequestAprvService")
	private CtJobRequestAprvService ctJobRequestAprvService;

	@Resource(name = "ctJobRequestTrgtService")
	private CtJobRequestTrgtService ctJobRequestTrgtService;

	@Resource(name = "ctJobRequestNotiService")
	private CtJobRequestNotiService ctJobRequestNotiService;

	private static final String NO = "TCJR0000202400";

	private CtJobRequestVO sample() {
		CtJobRequestVO vo = new CtJobRequestVO();
		vo.setReqDt("20230801");
		vo.setReqDeptCd("RE00005115");
		vo.setProcDeptCd("PR00006183");
		vo.setJobReqNm("의뢰제목 1");
		vo.setJobTypeCd("02");
		vo.setDueDt("20230819");
		vo.setFinishDt("20230818");
		vo.setUrgentYn("N");
		vo.setDelayDays("27");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setJobReqNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ctJobRequestService.insertCtJobRequest(sample());
		ctJobRequestProcService.allocate(NO, user("user01"), "정상 처리");
		ctJobRequestProcService.begin(NO, user("user01"), "정상 처리");
		ctJobRequestProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", ctJobRequestService.selectCtJobRequest(sample()).getStatCd());
		assertEquals(3, ctJobRequestProcService.retrieveHistory(NO).size());
		try {
			ctJobRequestProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CtJobRequestVO vo = sample();
		vo.setStatCd("04");
		ctJobRequestService.insertCtJobRequest(vo);
		assertEquals("01", ctJobRequestService.selectCtJobRequest(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ctJobRequestService.insertCtJobRequest(sample());
		ctJobRequestService.updateCtJobRequest(sample());
		ctJobRequestProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			ctJobRequestService.updateCtJobRequest(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ctJobRequestService.deleteCtJobRequest(sample());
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
		assertEquals(10, ctJobRequestService.selectCtJobRequestList(searchVO).size());
		assertTrue(ctJobRequestService.selectCtJobRequestListTotCnt(searchVO) >= 15);
		assertFalse(ctJobRequestProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ctJobRequestProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ctJobRequestService.insertCtJobRequest(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ctJobRequestBatchJob.exportFile("20230801", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ctJobRequestBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		ctJobRequestService.insertCtJobRequest(sample());
		BatchResult result = ctJobRequestBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", ctJobRequestService.selectCtJobRequest(sample()).getStatCd());
		assertEquals(result.getFailCnt(), ctJobRequestProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		ctJobRequestService.insertCtJobRequest(sample());
		ctJobRequestProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			ctJobRequestProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		ctJobRequestProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CtJobRequestHistVO vo = new CtJobRequestHistVO();
		vo.setJobReqNo("CJR00002024001");
		vo.setHistSeq("99");
		vo.setJobReqNm("의뢰제목 1");
		vo.setReqDt("20241002");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("03");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20241014180000");
		vo.setChgIp("10.20.10.17");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctJobRequestHistService.insertCtJobRequestHist(vo);
		vo.setJobReqNm("수정");
		ctJobRequestHistService.updateCtJobRequestHist(vo);
		assertEquals("수정", ctJobRequestHistService.selectCtJobRequestHist(vo).getJobReqNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctJobRequestHistService.selectCtJobRequestHistListTotCnt(searchVO);
		assertFalse(ctJobRequestHistService.selectCtJobRequestHistList(searchVO).isEmpty());
		ctJobRequestHistService.deleteCtJobRequestHist(vo);
		assertEquals(before - 1, ctJobRequestHistService.selectCtJobRequestHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		CtJobRequestAprvVO vo = new CtJobRequestAprvVO();
		vo.setJobReqNo("CJR00002024001");
		vo.setAprvSeq("99");
		vo.setJobReqNm("의뢰제목 1");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20230706");
		vo.setAprvDt("20230713103700");
		vo.setAprvStatCd("03");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctJobRequestAprvService.insertCtJobRequestAprv(vo);
		vo.setJobReqNm("수정");
		ctJobRequestAprvService.updateCtJobRequestAprv(vo);
		assertEquals("수정", ctJobRequestAprvService.selectCtJobRequestAprv(vo).getJobReqNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctJobRequestAprvService.selectCtJobRequestAprvListTotCnt(searchVO);
		assertFalse(ctJobRequestAprvService.selectCtJobRequestAprvList(searchVO).isEmpty());
		ctJobRequestAprvService.deleteCtJobRequestAprv(vo);
		assertEquals(before - 1, ctJobRequestAprvService.selectCtJobRequestAprvListTotCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		CtJobRequestTrgtVO vo = new CtJobRequestTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("03");
		vo.setTrgtNo("TR00003543");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("100000");
		vo.setProcYn("N");
		vo.setTrgtProcDt("20230709");
		vo.setProcResultCd("02");
		vo.setRetryCnt("480");
		vo.setExcludeYn("N");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctJobRequestTrgtService.insertCtJobRequestTrgt(vo);
		vo.setTrgtNo("수정");
		ctJobRequestTrgtService.updateCtJobRequestTrgt(vo);
		assertEquals("수정", ctJobRequestTrgtService.selectCtJobRequestTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctJobRequestTrgtService.selectCtJobRequestTrgtListTotCnt(searchVO);
		assertFalse(ctJobRequestTrgtService.selectCtJobRequestTrgtList(searchVO).isEmpty());
		ctJobRequestTrgtService.deleteCtJobRequestTrgt(vo);
		assertEquals(before - 1, ctJobRequestTrgtService.selectCtJobRequestTrgtListTotCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		CtJobRequestNotiVO vo = new CtJobRequestNotiVO();
		vo.setJobReqNo("CJR00002024001");
		vo.setNotiSeq("99");
		vo.setJobReqNm("의뢰제목 1");
		vo.setReqDt("20240119");
		vo.setNotiChannelCd("05");
		vo.setNotiTypeCd("05");
		vo.setRecvUserId("user01");
		vo.setRecvNm("박도윤");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240122152500");
		vo.setReadYn("Y");
		vo.setSendResultCd("04");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctJobRequestNotiService.insertCtJobRequestNoti(vo);
		vo.setJobReqNm("수정");
		ctJobRequestNotiService.updateCtJobRequestNoti(vo);
		assertEquals("수정", ctJobRequestNotiService.selectCtJobRequestNoti(vo).getJobReqNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctJobRequestNotiService.selectCtJobRequestNotiListTotCnt(searchVO);
		assertFalse(ctJobRequestNotiService.selectCtJobRequestNotiList(searchVO).isEmpty());
		ctJobRequestNotiService.deleteCtJobRequestNoti(vo);
		assertEquals(before - 1, ctJobRequestNotiService.selectCtJobRequestNotiListTotCnt(searchVO));
	}
}
