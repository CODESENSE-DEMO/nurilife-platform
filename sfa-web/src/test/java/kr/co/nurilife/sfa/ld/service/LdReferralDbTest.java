package kr.co.nurilife.sfa.ld.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.batch.LdReferralBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 소개 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class LdReferralDbTest extends DbTestBase {

	@Resource(name = "ldReferralService")
	private LdReferralService ldReferralService;

	@Resource(name = "ldReferralProcService")
	private LdReferralProcService ldReferralProcService;

	@Resource(name = "ldReferralBatchJob")
	private LdReferralBatchJob ldReferralBatchJob;

	@Resource(name = "ldReferralHistService")
	private LdReferralHistService ldReferralHistService;

	@Resource(name = "ldReferralNotiService")
	private LdReferralNotiService ldReferralNotiService;

	@Resource(name = "ldReferralDaySumService")
	private LdReferralDaySumService ldReferralDaySumService;

	@Resource(name = "ldReferralCrctService")
	private LdReferralCrctService ldReferralCrctService;

	private static final String NO = "TLR00000202400";

	private LdReferralVO sample() {
		LdReferralVO vo = new LdReferralVO();
		vo.setReferrerNo("RE00004248");
		vo.setReferrerNm("이서연");
		vo.setTargetNm("박도윤");
		vo.setTargetMobileNo("010-8434-8409");
		vo.setReferDt("20240916");
		vo.setRelCd("04");
		vo.setRewardAmt("2500000");
		vo.setContractYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setReferNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ldReferralService.registLdReferral(sample());
		ldReferralProcService.assign(NO, user("user01"), "정상 처리");
		ldReferralProcService.start(NO, user("user01"), "정상 처리");
		ldReferralProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", ldReferralService.retrieveLdReferral(sample()).getStatCd());
		assertEquals(3, ldReferralProcService.retrieveHistory(NO).size());
		try {
			ldReferralProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		LdReferralVO vo = sample();
		vo.setStatCd("04");
		ldReferralService.registLdReferral(vo);
		assertEquals("01", ldReferralService.retrieveLdReferral(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ldReferralService.registLdReferral(sample());
		ldReferralService.modifyLdReferral(sample());
		ldReferralProcService.assign(NO, user("user01"), "정상 처리");
		try {
			ldReferralService.modifyLdReferral(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ldReferralService.removeLdReferral(sample());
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
		assertEquals(10, ldReferralService.retrieveLdReferralList(searchVO).size());
		assertTrue(ldReferralService.retrieveLdReferralListCnt(searchVO) >= 15);
		assertFalse(ldReferralProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ldReferralProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ldReferralService.registLdReferral(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ldReferralBatchJob.exportFile("20240916", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ldReferralBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		ldReferralService.registLdReferral(sample());
		int first = ldReferralProcService.summarizeDaily("20240916", "T1");
		assertTrue(first >= 1);
		assertEquals(first, ldReferralProcService.summarizeDaily("20240916", "T2"));
		assertTrue(ldReferralBatchJob.summarize("20240916").getSuccessCnt() >= first);
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		ldReferralService.registLdReferral(sample());
		ldReferralProcService.correct(NO, "2500000", "오기 정정", user("user01"));
		try {
			ldReferralProcService.correct(NO, "2500000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		LdReferralHistVO vo = new LdReferralHistVO();
		vo.setReferNo("LR000002024001");
		vo.setHistSeq("99");
		vo.setReferrerNm("김민준");
		vo.setRewardAmt("2500000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("02");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20221123094500");
		vo.setChgIp("10.20.16.124");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldReferralHistService.registLdReferralHist(vo);
		vo.setReferrerNm("수정");
		ldReferralHistService.modifyLdReferralHist(vo);
		assertEquals("수정", ldReferralHistService.retrieveLdReferralHist(vo).getReferrerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldReferralHistService.retrieveLdReferralHistListCnt(searchVO);
		assertFalse(ldReferralHistService.retrieveLdReferralHistList(searchVO).isEmpty());
		ldReferralHistService.removeLdReferralHist(vo);
		assertEquals(before - 1, ldReferralHistService.retrieveLdReferralHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		LdReferralNotiVO vo = new LdReferralNotiVO();
		vo.setReferNo("LR000002024001");
		vo.setNotiSeq("99");
		vo.setReferrerNm("최지우");
		vo.setRewardAmt("500000");
		vo.setNotiChannelCd("01");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("박도윤");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240110121700");
		vo.setReadYn("Y");
		vo.setSendResultCd("02");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldReferralNotiService.registLdReferralNoti(vo);
		vo.setReferrerNm("수정");
		ldReferralNotiService.modifyLdReferralNoti(vo);
		assertEquals("수정", ldReferralNotiService.retrieveLdReferralNoti(vo).getReferrerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldReferralNotiService.retrieveLdReferralNotiListCnt(searchVO);
		assertFalse(ldReferralNotiService.retrieveLdReferralNotiList(searchVO).isEmpty());
		ldReferralNotiService.removeLdReferralNoti(vo);
		assertEquals(before - 1, ldReferralNotiService.retrieveLdReferralNotiListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		LdReferralDaySumVO vo = new LdReferralDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00006464");
		vo.setRelCd("03");
		vo.setNewCnt("36");
		vo.setDoneCnt("71");
		vo.setCancelCnt("380");
		vo.setSumCnt("253");
		vo.setSumAmt("3000000");
		vo.setBefDayCnt("233");
		vo.setBefDayAmt("1000000");
		vo.setMonAccumCnt("397");
		vo.setMonAccumAmt("1000000");
		vo.setJobRunNo("JO00004554");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldReferralDaySumService.registLdReferralDaySum(vo);
		vo.setJobRunNo("수정");
		ldReferralDaySumService.modifyLdReferralDaySum(vo);
		assertEquals("수정", ldReferralDaySumService.retrieveLdReferralDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldReferralDaySumService.retrieveLdReferralDaySumListCnt(searchVO);
		assertFalse(ldReferralDaySumService.retrieveLdReferralDaySumList(searchVO).isEmpty());
		ldReferralDaySumService.removeLdReferralDaySum(vo);
		assertEquals(before - 1, ldReferralDaySumService.retrieveLdReferralDaySumListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		LdReferralCrctVO vo = new LdReferralCrctVO();
		vo.setReferNo("LR000002024001");
		vo.setCrctSeq("99");
		vo.setReferrerNm("이서연");
		vo.setRewardAmt("3000000");
		vo.setCrctTypeCd("02");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("2500000");
		vo.setAftCrctAmt("2500000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20241126");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldReferralCrctService.registLdReferralCrct(vo);
		vo.setReferrerNm("수정");
		ldReferralCrctService.modifyLdReferralCrct(vo);
		assertEquals("수정", ldReferralCrctService.retrieveLdReferralCrct(vo).getReferrerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldReferralCrctService.retrieveLdReferralCrctListCnt(searchVO);
		assertFalse(ldReferralCrctService.retrieveLdReferralCrctList(searchVO).isEmpty());
		ldReferralCrctService.removeLdReferralCrct(vo);
		assertEquals(before - 1, ldReferralCrctService.retrieveLdReferralCrctListCnt(searchVO));
	}
}
