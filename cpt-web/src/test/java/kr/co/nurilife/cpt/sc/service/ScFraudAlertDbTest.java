package kr.co.nurilife.cpt.sc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.batch.ScFraudAlertBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 이상거래탐지 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class ScFraudAlertDbTest extends DbTestBase {

	@Resource(name = "scFraudAlertService")
	private ScFraudAlertService scFraudAlertService;

	@Resource(name = "scFraudAlertProcService")
	private ScFraudAlertProcService scFraudAlertProcService;

	@Resource(name = "scFraudAlertBatchJob")
	private ScFraudAlertBatchJob scFraudAlertBatchJob;

	@Resource(name = "scFraudAlertHistService")
	private ScFraudAlertHistService scFraudAlertHistService;

	@Resource(name = "scFraudAlertNotiService")
	private ScFraudAlertNotiService scFraudAlertNotiService;

	@Resource(name = "scFraudAlertAprvService")
	private ScFraudAlertAprvService scFraudAlertAprvService;

	@Resource(name = "scFraudAlertErrService")
	private ScFraudAlertErrService scFraudAlertErrService;

	private static final String NO = "TSFA0000202400";

	private ScFraudAlertVO sample() {
		ScFraudAlertVO vo = new ScFraudAlertVO();
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("최지우");
		vo.setDetectDt("20240409");
		vo.setRuleCd("05");
		vo.setRiskScore("23");
		vo.setTranAmt("1000000");
		vo.setAccessIp("10.20.24.127");
		vo.setBlockYn("N");
		vo.setReleaseDt("20240416");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setAlertNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		scFraudAlertService.registScFraudAlert(sample());
		scFraudAlertProcService.verify(NO, user("user01"), "정상 처리");
		scFraudAlertProcService.receive(NO, user("user01"), "정상 처리");
		scFraudAlertProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", scFraudAlertService.retrieveScFraudAlert(sample()).getStatCd());
		assertEquals(3, scFraudAlertProcService.retrieveHistory(NO).size());
		try {
			scFraudAlertProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		ScFraudAlertVO vo = sample();
		vo.setStatCd("04");
		scFraudAlertService.registScFraudAlert(vo);
		assertEquals("01", scFraudAlertService.retrieveScFraudAlert(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		scFraudAlertService.registScFraudAlert(sample());
		scFraudAlertService.modifyScFraudAlert(sample());
		scFraudAlertProcService.verify(NO, user("user01"), "정상 처리");
		try {
			scFraudAlertService.modifyScFraudAlert(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			scFraudAlertService.removeScFraudAlert(sample());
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
		assertEquals(10, scFraudAlertService.retrieveScFraudAlertList(searchVO).size());
		assertTrue(scFraudAlertService.retrieveScFraudAlertListCnt(searchVO) >= 15);
		assertFalse(scFraudAlertProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(scFraudAlertProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		scFraudAlertService.registScFraudAlert(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = scFraudAlertBatchJob.exportFile("20240409", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = scFraudAlertBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		scFraudAlertService.registScFraudAlert(sample());
		scFraudAlertProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			scFraudAlertProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		scFraudAlertProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		ScFraudAlertHistVO vo = new ScFraudAlertHistVO();
		vo.setAlertNo("SFA00002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("박도윤");
		vo.setTranAmt("500000");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("04");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240727131500");
		vo.setChgIp("10.20.19.138");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scFraudAlertHistService.registScFraudAlertHist(vo);
		vo.setMemberNm("수정");
		scFraudAlertHistService.modifyScFraudAlertHist(vo);
		assertEquals("수정", scFraudAlertHistService.retrieveScFraudAlertHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scFraudAlertHistService.retrieveScFraudAlertHistListCnt(searchVO);
		assertFalse(scFraudAlertHistService.retrieveScFraudAlertHistList(searchVO).isEmpty());
		scFraudAlertHistService.removeScFraudAlertHist(vo);
		assertEquals(before - 1, scFraudAlertHistService.retrieveScFraudAlertHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		ScFraudAlertNotiVO vo = new ScFraudAlertNotiVO();
		vo.setAlertNo("SFA00002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("박도윤");
		vo.setTranAmt("1000000");
		vo.setNotiChannelCd("01");
		vo.setNotiTypeCd("01");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240805105100");
		vo.setReadYn("Y");
		vo.setSendResultCd("04");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scFraudAlertNotiService.registScFraudAlertNoti(vo);
		vo.setMemberNm("수정");
		scFraudAlertNotiService.modifyScFraudAlertNoti(vo);
		assertEquals("수정", scFraudAlertNotiService.retrieveScFraudAlertNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scFraudAlertNotiService.retrieveScFraudAlertNotiListCnt(searchVO);
		assertFalse(scFraudAlertNotiService.retrieveScFraudAlertNotiList(searchVO).isEmpty());
		scFraudAlertNotiService.removeScFraudAlertNoti(vo);
		assertEquals(before - 1, scFraudAlertNotiService.retrieveScFraudAlertNotiListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		ScFraudAlertAprvVO vo = new ScFraudAlertAprvVO();
		vo.setAlertNo("SFA00002024001");
		vo.setAprvSeq("99");
		vo.setMemberNm("이서연");
		vo.setTranAmt("3000000");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20220426");
		vo.setAprvDt("20220422152300");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scFraudAlertAprvService.registScFraudAlertAprv(vo);
		vo.setMemberNm("수정");
		scFraudAlertAprvService.modifyScFraudAlertAprv(vo);
		assertEquals("수정", scFraudAlertAprvService.retrieveScFraudAlertAprv(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scFraudAlertAprvService.retrieveScFraudAlertAprvListCnt(searchVO);
		assertFalse(scFraudAlertAprvService.retrieveScFraudAlertAprvList(searchVO).isEmpty());
		scFraudAlertAprvService.removeScFraudAlertAprv(vo);
		assertEquals(before - 1, scFraudAlertAprvService.retrieveScFraudAlertAprvListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		ScFraudAlertErrVO vo = new ScFraudAlertErrVO();
		vo.setAlertNo("SFA00002024001");
		vo.setErrSeq("99");
		vo.setMemberNm("박도윤");
		vo.setTranAmt("500000");
		vo.setErrCd("ER00002428");
		vo.setErrStepCd("05");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230806100800");
		vo.setRetryCnt("82");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230806");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		scFraudAlertErrService.registScFraudAlertErr(vo);
		vo.setMemberNm("수정");
		scFraudAlertErrService.modifyScFraudAlertErr(vo);
		assertEquals("수정", scFraudAlertErrService.retrieveScFraudAlertErr(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = scFraudAlertErrService.retrieveScFraudAlertErrListCnt(searchVO);
		assertFalse(scFraudAlertErrService.retrieveScFraudAlertErrList(searchVO).isEmpty());
		scFraudAlertErrService.removeScFraudAlertErr(vo);
		assertEquals(before - 1, scFraudAlertErrService.retrieveScFraudAlertErrListCnt(searchVO));
	}
}
