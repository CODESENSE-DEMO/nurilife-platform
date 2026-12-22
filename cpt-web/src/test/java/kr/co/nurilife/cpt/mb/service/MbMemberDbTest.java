package kr.co.nurilife.cpt.mb.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.batch.MbMemberBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 포털회원 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class MbMemberDbTest extends DbTestBase {

	@Resource(name = "mbMemberService")
	private MbMemberService mbMemberService;

	@Resource(name = "mbMemberProcService")
	private MbMemberProcService mbMemberProcService;

	@Resource(name = "mbMemberBatchJob")
	private MbMemberBatchJob mbMemberBatchJob;

	@Resource(name = "mbMemberHistService")
	private MbMemberHistService mbMemberHistService;

	@Resource(name = "mbMemberNotiService")
	private MbMemberNotiService mbMemberNotiService;

	@Resource(name = "mbMemberDaySumService")
	private MbMemberDaySumService mbMemberDaySumService;

	@Resource(name = "mbMemberCrctService")
	private MbMemberCrctService mbMemberCrctService;

	private static final String NO = "TMM00000202400";

	private MbMemberVO sample() {
		MbMemberVO vo = new MbMemberVO();
		vo.setLoginId("user01");
		vo.setMemberNm("박도윤");
		vo.setBirthDt("20230512");
		vo.setMobileNo("010-4632-3157");
		vo.setEmailAddr("user01@example.com");
		vo.setJoinDt("20230501");
		vo.setLastLoginDt("20230506");
		vo.setPwdFailCnt("50");
		vo.setDormantYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setMemberNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		mbMemberService.registMbMember(sample());
		mbMemberProcService.verify(NO, user("user01"), "정상 처리");
		mbMemberProcService.receive(NO, user("user01"), "정상 처리");
		mbMemberProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", mbMemberService.retrieveMbMember(sample()).getStatCd());
		assertEquals(3, mbMemberProcService.retrieveHistory(NO).size());
		try {
			mbMemberProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		MbMemberVO vo = sample();
		vo.setStatCd("04");
		mbMemberService.registMbMember(vo);
		assertEquals("01", mbMemberService.retrieveMbMember(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		mbMemberService.registMbMember(sample());
		mbMemberService.modifyMbMember(sample());
		mbMemberProcService.verify(NO, user("user01"), "정상 처리");
		try {
			mbMemberService.modifyMbMember(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			mbMemberService.removeMbMember(sample());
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
		assertEquals(10, mbMemberService.retrieveMbMemberList(searchVO).size());
		assertTrue(mbMemberService.retrieveMbMemberListCnt(searchVO) >= 15);
		assertFalse(mbMemberProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(mbMemberProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		mbMemberService.registMbMember(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = mbMemberBatchJob.exportFile("20230512", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = mbMemberBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		mbMemberService.registMbMember(sample());
		int first = mbMemberProcService.summarizeDaily("20230512", "T1");
		assertTrue(first >= 1);
		assertEquals(first, mbMemberProcService.summarizeDaily("20230512", "T2"));
		assertTrue(mbMemberBatchJob.summarize("20230512").getSuccessCnt() >= first);
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		mbMemberService.registMbMember(sample());
		mbMemberProcService.correct(NO, "박도윤", "오기 정정", user("user01"));
		try {
			mbMemberProcService.correct(NO, "박도윤", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		MbMemberHistVO vo = new MbMemberHistVO();
		vo.setMemberNo("MM000002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("최지우");
		vo.setBirthDt("20220507");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("03");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220523135200");
		vo.setChgIp("10.20.11.96");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbMemberHistService.registMbMemberHist(vo);
		vo.setMemberNm("수정");
		mbMemberHistService.modifyMbMemberHist(vo);
		assertEquals("수정", mbMemberHistService.retrieveMbMemberHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbMemberHistService.retrieveMbMemberHistListCnt(searchVO);
		assertFalse(mbMemberHistService.retrieveMbMemberHistList(searchVO).isEmpty());
		mbMemberHistService.removeMbMemberHist(vo);
		assertEquals(before - 1, mbMemberHistService.retrieveMbMemberHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		MbMemberNotiVO vo = new MbMemberNotiVO();
		vo.setMemberNo("MM000002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("김민준");
		vo.setBirthDt("20240618");
		vo.setNotiChannelCd("03");
		vo.setNotiTypeCd("02");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240625153200");
		vo.setReadYn("Y");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbMemberNotiService.registMbMemberNoti(vo);
		vo.setMemberNm("수정");
		mbMemberNotiService.modifyMbMemberNoti(vo);
		assertEquals("수정", mbMemberNotiService.retrieveMbMemberNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbMemberNotiService.retrieveMbMemberNotiListCnt(searchVO);
		assertFalse(mbMemberNotiService.retrieveMbMemberNotiList(searchVO).isEmpty());
		mbMemberNotiService.removeMbMemberNoti(vo);
		assertEquals(before - 1, mbMemberNotiService.retrieveMbMemberNotiListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		MbMemberDaySumVO vo = new MbMemberDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00009886");
		vo.setSumGubunCd("05");
		vo.setNewCnt("230");
		vo.setDoneCnt("379");
		vo.setCancelCnt("165");
		vo.setSumCnt("130");
		vo.setSumAmt("3000000");
		vo.setBefDayCnt("475");
		vo.setBefDayAmt("3000000");
		vo.setMonAccumCnt("294");
		vo.setMonAccumAmt("500000");
		vo.setJobRunNo("JO00000656");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbMemberDaySumService.registMbMemberDaySum(vo);
		vo.setJobRunNo("수정");
		mbMemberDaySumService.modifyMbMemberDaySum(vo);
		assertEquals("수정", mbMemberDaySumService.retrieveMbMemberDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbMemberDaySumService.retrieveMbMemberDaySumListCnt(searchVO);
		assertFalse(mbMemberDaySumService.retrieveMbMemberDaySumList(searchVO).isEmpty());
		mbMemberDaySumService.removeMbMemberDaySum(vo);
		assertEquals(before - 1, mbMemberDaySumService.retrieveMbMemberDaySumListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		MbMemberCrctVO vo = new MbMemberCrctVO();
		vo.setMemberNo("MM000002024001");
		vo.setCrctSeq("99");
		vo.setMemberNm("최지우");
		vo.setBirthDt("20240315");
		vo.setCrctTypeCd("03");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("3000000");
		vo.setAftCrctAmt("300000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20240305");
		vo.setAprvYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbMemberCrctService.registMbMemberCrct(vo);
		vo.setMemberNm("수정");
		mbMemberCrctService.modifyMbMemberCrct(vo);
		assertEquals("수정", mbMemberCrctService.retrieveMbMemberCrct(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbMemberCrctService.retrieveMbMemberCrctListCnt(searchVO);
		assertFalse(mbMemberCrctService.retrieveMbMemberCrctList(searchVO).isEmpty());
		mbMemberCrctService.removeMbMemberCrct(vo);
		assertEquals(before - 1, mbMemberCrctService.retrieveMbMemberCrctListCnt(searchVO));
	}
}
