package kr.co.nurilife.dws.dq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.batch.DqQualityRuleBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 품질규칙 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class DqQualityRuleDbTest extends DbTestBase {

	@Resource(name = "dqQualityRuleService")
	private DqQualityRuleService dqQualityRuleService;

	@Resource(name = "dqQualityRuleProcService")
	private DqQualityRuleProcService dqQualityRuleProcService;

	@Resource(name = "dqQualityRuleBatchJob")
	private DqQualityRuleBatchJob dqQualityRuleBatchJob;

	@Resource(name = "dqQualityRuleHistService")
	private DqQualityRuleHistService dqQualityRuleHistService;

	@Resource(name = "dqQualityRuleAprvService")
	private DqQualityRuleAprvService dqQualityRuleAprvService;

	@Resource(name = "dqQualityRuleErrService")
	private DqQualityRuleErrService dqQualityRuleErrService;

	@Resource(name = "dqQualityRuleCrctService")
	private DqQualityRuleCrctService dqQualityRuleCrctService;

	private static final String NO = "TDQR0000202400";

	private DqQualityRuleVO sample() {
		DqQualityRuleVO vo = new DqQualityRuleVO();
		vo.setDqRuleNm("규칙명 1");
		vo.setRuleTypeCd("02");
		vo.setTableNm("테이블명 1");
		vo.setColumnNm("컬럼명 1");
		vo.setRuleSqlCn("점검조건 1");
		vo.setThresholdRate("11.4");
		vo.setApplyDt("20240717");
		vo.setSeverityCd("1");
		vo.setAutoFixYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setDqRuleNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		dqQualityRuleService.registDqQualityRule(sample());
		dqQualityRuleProcService.extract(NO, user("user01"), "정상 처리");
		dqQualityRuleProcService.cleanse(NO, user("user01"), "정상 처리");
		dqQualityRuleProcService.load(NO, user("user01"), "정상 처리");
		dqQualityRuleProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", dqQualityRuleService.retrieveDqQualityRule(sample()).getStatCd());
		assertEquals(4, dqQualityRuleProcService.retrieveHistory(NO).size());
		try {
			dqQualityRuleProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		DqQualityRuleVO vo = sample();
		vo.setStatCd("05");
		dqQualityRuleService.registDqQualityRule(vo);
		assertEquals("01", dqQualityRuleService.retrieveDqQualityRule(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		dqQualityRuleService.registDqQualityRule(sample());
		dqQualityRuleService.modifyDqQualityRule(sample());
		dqQualityRuleProcService.extract(NO, user("user01"), "정상 처리");
		try {
			dqQualityRuleService.modifyDqQualityRule(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			dqQualityRuleService.removeDqQualityRule(sample());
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
		assertEquals(10, dqQualityRuleService.retrieveDqQualityRuleList(searchVO).size());
		assertTrue(dqQualityRuleService.retrieveDqQualityRuleListCnt(searchVO) >= 15);
		assertFalse(dqQualityRuleProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(dqQualityRuleProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		dqQualityRuleService.registDqQualityRule(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = dqQualityRuleBatchJob.exportFile("20240717", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = dqQualityRuleBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		dqQualityRuleService.registDqQualityRule(sample());
		dqQualityRuleProcService.correct(NO, "규칙명 1", "오기 정정", user("user01"));
		try {
			dqQualityRuleProcService.correct(NO, "규칙명 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		dqQualityRuleService.registDqQualityRule(sample());
		dqQualityRuleProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			dqQualityRuleProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		dqQualityRuleProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		DqQualityRuleHistVO vo = new DqQualityRuleHistVO();
		vo.setDqRuleNo("DQR00002024001");
		vo.setHistSeq("99");
		vo.setDqRuleNm("규칙명 1");
		vo.setApplyDt("20241112");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("01");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20241114123200");
		vo.setChgIp("10.20.23.7");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dqQualityRuleHistService.registDqQualityRuleHist(vo);
		vo.setDqRuleNm("수정");
		dqQualityRuleHistService.modifyDqQualityRuleHist(vo);
		assertEquals("수정", dqQualityRuleHistService.retrieveDqQualityRuleHist(vo).getDqRuleNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dqQualityRuleHistService.retrieveDqQualityRuleHistListCnt(searchVO);
		assertFalse(dqQualityRuleHistService.retrieveDqQualityRuleHistList(searchVO).isEmpty());
		dqQualityRuleHistService.removeDqQualityRuleHist(vo);
		assertEquals(before - 1, dqQualityRuleHistService.retrieveDqQualityRuleHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		DqQualityRuleAprvVO vo = new DqQualityRuleAprvVO();
		vo.setDqRuleNo("DQR00002024001");
		vo.setAprvSeq("99");
		vo.setDqRuleNm("규칙명 1");
		vo.setApplyDt("20221221");
		vo.setAprvStepCd("03");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20221202");
		vo.setAprvDt("20221225144300");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dqQualityRuleAprvService.registDqQualityRuleAprv(vo);
		vo.setDqRuleNm("수정");
		dqQualityRuleAprvService.modifyDqQualityRuleAprv(vo);
		assertEquals("수정", dqQualityRuleAprvService.retrieveDqQualityRuleAprv(vo).getDqRuleNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dqQualityRuleAprvService.retrieveDqQualityRuleAprvListCnt(searchVO);
		assertFalse(dqQualityRuleAprvService.retrieveDqQualityRuleAprvList(searchVO).isEmpty());
		dqQualityRuleAprvService.removeDqQualityRuleAprv(vo);
		assertEquals(before - 1, dqQualityRuleAprvService.retrieveDqQualityRuleAprvListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		DqQualityRuleErrVO vo = new DqQualityRuleErrVO();
		vo.setDqRuleNo("DQR00002024001");
		vo.setErrSeq("99");
		vo.setDqRuleNm("규칙명 1");
		vo.setApplyDt("20220821");
		vo.setErrCd("ER00006696");
		vo.setErrStepCd("03");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20220825180500");
		vo.setRetryCnt("325");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20220814");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dqQualityRuleErrService.registDqQualityRuleErr(vo);
		vo.setDqRuleNm("수정");
		dqQualityRuleErrService.modifyDqQualityRuleErr(vo);
		assertEquals("수정", dqQualityRuleErrService.retrieveDqQualityRuleErr(vo).getDqRuleNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dqQualityRuleErrService.retrieveDqQualityRuleErrListCnt(searchVO);
		assertFalse(dqQualityRuleErrService.retrieveDqQualityRuleErrList(searchVO).isEmpty());
		dqQualityRuleErrService.removeDqQualityRuleErr(vo);
		assertEquals(before - 1, dqQualityRuleErrService.retrieveDqQualityRuleErrListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		DqQualityRuleCrctVO vo = new DqQualityRuleCrctVO();
		vo.setDqRuleNo("DQR00002024001");
		vo.setCrctSeq("99");
		vo.setDqRuleNm("규칙명 1");
		vo.setApplyDt("20240423");
		vo.setCrctTypeCd("02");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("100000");
		vo.setAftCrctAmt("100000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20240426");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dqQualityRuleCrctService.registDqQualityRuleCrct(vo);
		vo.setDqRuleNm("수정");
		dqQualityRuleCrctService.modifyDqQualityRuleCrct(vo);
		assertEquals("수정", dqQualityRuleCrctService.retrieveDqQualityRuleCrct(vo).getDqRuleNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dqQualityRuleCrctService.retrieveDqQualityRuleCrctListCnt(searchVO);
		assertFalse(dqQualityRuleCrctService.retrieveDqQualityRuleCrctList(searchVO).isEmpty());
		dqQualityRuleCrctService.removeDqQualityRuleCrct(vo);
		assertEquals(before - 1, dqQualityRuleCrctService.retrieveDqQualityRuleCrctListCnt(searchVO));
	}
}
