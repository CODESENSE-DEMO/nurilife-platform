package kr.co.nurilife.cpt.mb.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.batch.MbTermsAgreeBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 약관동의 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class MbTermsAgreeDbTest extends DbTestBase {

	@Resource(name = "mbTermsAgreeService")
	private MbTermsAgreeService mbTermsAgreeService;

	@Resource(name = "mbTermsAgreeProcService")
	private MbTermsAgreeProcService mbTermsAgreeProcService;

	@Resource(name = "mbTermsAgreeBatchJob")
	private MbTermsAgreeBatchJob mbTermsAgreeBatchJob;

	@Resource(name = "mbTermsAgreeHistService")
	private MbTermsAgreeHistService mbTermsAgreeHistService;

	@Resource(name = "mbTermsAgreeNotiService")
	private MbTermsAgreeNotiService mbTermsAgreeNotiService;

	@Resource(name = "mbTermsAgreeCrctService")
	private MbTermsAgreeCrctService mbTermsAgreeCrctService;

	@Resource(name = "mbTermsAgreeDaySumService")
	private MbTermsAgreeDaySumService mbTermsAgreeDaySumService;

	private static final String NO = "TMTA0000202400";

	private MbTermsAgreeVO sample() {
		MbTermsAgreeVO vo = new MbTermsAgreeVO();
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("이서연");
		vo.setTermsCd("TE0639");
		vo.setTermsVer("TE00001479");
		vo.setAgreeDt("20230707");
		vo.setExpireDt("20230718");
		vo.setRequiredYn("N");
		vo.setAgreeYn("Y");
		vo.setChannelCd("01");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setAgreeNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		mbTermsAgreeService.registMbTermsAgree(sample());
		mbTermsAgreeProcService.verify(NO, user("user01"), "정상 처리");
		mbTermsAgreeProcService.receive(NO, user("user01"), "정상 처리");
		mbTermsAgreeProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", mbTermsAgreeService.retrieveMbTermsAgree(sample()).getStatCd());
		assertEquals(3, mbTermsAgreeProcService.retrieveHistory(NO).size());
		try {
			mbTermsAgreeProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		MbTermsAgreeVO vo = sample();
		vo.setStatCd("04");
		mbTermsAgreeService.registMbTermsAgree(vo);
		assertEquals("01", mbTermsAgreeService.retrieveMbTermsAgree(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		mbTermsAgreeService.registMbTermsAgree(sample());
		mbTermsAgreeService.modifyMbTermsAgree(sample());
		mbTermsAgreeProcService.verify(NO, user("user01"), "정상 처리");
		try {
			mbTermsAgreeService.modifyMbTermsAgree(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			mbTermsAgreeService.removeMbTermsAgree(sample());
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
		assertEquals(10, mbTermsAgreeService.retrieveMbTermsAgreeList(searchVO).size());
		assertTrue(mbTermsAgreeService.retrieveMbTermsAgreeListCnt(searchVO) >= 15);
		assertFalse(mbTermsAgreeProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(mbTermsAgreeProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		mbTermsAgreeService.registMbTermsAgree(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = mbTermsAgreeBatchJob.exportFile("20230707", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = mbTermsAgreeBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		mbTermsAgreeService.registMbTermsAgree(sample());
		int first = mbTermsAgreeProcService.summarizeDaily("20230707", "T1");
		assertTrue(first >= 1);
		assertEquals(first, mbTermsAgreeProcService.summarizeDaily("20230707", "T2"));
		assertTrue(mbTermsAgreeBatchJob.summarize("20230707").getSuccessCnt() >= first);
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		mbTermsAgreeService.registMbTermsAgree(sample());
		mbTermsAgreeProcService.correct(NO, "이서연", "오기 정정", user("user01"));
		try {
			mbTermsAgreeProcService.correct(NO, "이서연", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		MbTermsAgreeHistVO vo = new MbTermsAgreeHistVO();
		vo.setAgreeNo("MTA00002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("이서연");
		vo.setAgreeDt("20221116");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("02");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20221126142200");
		vo.setChgIp("10.20.12.14");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbTermsAgreeHistService.registMbTermsAgreeHist(vo);
		vo.setMemberNm("수정");
		mbTermsAgreeHistService.modifyMbTermsAgreeHist(vo);
		assertEquals("수정", mbTermsAgreeHistService.retrieveMbTermsAgreeHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbTermsAgreeHistService.retrieveMbTermsAgreeHistListCnt(searchVO);
		assertFalse(mbTermsAgreeHistService.retrieveMbTermsAgreeHistList(searchVO).isEmpty());
		mbTermsAgreeHistService.removeMbTermsAgreeHist(vo);
		assertEquals(before - 1, mbTermsAgreeHistService.retrieveMbTermsAgreeHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		MbTermsAgreeNotiVO vo = new MbTermsAgreeNotiVO();
		vo.setAgreeNo("MTA00002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("이서연");
		vo.setAgreeDt("20240304");
		vo.setNotiChannelCd("01");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("박도윤");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240324152300");
		vo.setReadYn("Y");
		vo.setSendResultCd("05");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbTermsAgreeNotiService.registMbTermsAgreeNoti(vo);
		vo.setMemberNm("수정");
		mbTermsAgreeNotiService.modifyMbTermsAgreeNoti(vo);
		assertEquals("수정", mbTermsAgreeNotiService.retrieveMbTermsAgreeNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbTermsAgreeNotiService.retrieveMbTermsAgreeNotiListCnt(searchVO);
		assertFalse(mbTermsAgreeNotiService.retrieveMbTermsAgreeNotiList(searchVO).isEmpty());
		mbTermsAgreeNotiService.removeMbTermsAgreeNoti(vo);
		assertEquals(before - 1, mbTermsAgreeNotiService.retrieveMbTermsAgreeNotiListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		MbTermsAgreeCrctVO vo = new MbTermsAgreeCrctVO();
		vo.setAgreeNo("MTA00002024001");
		vo.setCrctSeq("99");
		vo.setMemberNm("최지우");
		vo.setAgreeDt("20220212");
		vo.setCrctTypeCd("03");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("3000000");
		vo.setAftCrctAmt("100000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220222");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbTermsAgreeCrctService.registMbTermsAgreeCrct(vo);
		vo.setMemberNm("수정");
		mbTermsAgreeCrctService.modifyMbTermsAgreeCrct(vo);
		assertEquals("수정", mbTermsAgreeCrctService.retrieveMbTermsAgreeCrct(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbTermsAgreeCrctService.retrieveMbTermsAgreeCrctListCnt(searchVO);
		assertFalse(mbTermsAgreeCrctService.retrieveMbTermsAgreeCrctList(searchVO).isEmpty());
		mbTermsAgreeCrctService.removeMbTermsAgreeCrct(vo);
		assertEquals(before - 1, mbTermsAgreeCrctService.retrieveMbTermsAgreeCrctListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		MbTermsAgreeDaySumVO vo = new MbTermsAgreeDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00005172");
		vo.setChannelCd("03");
		vo.setNewCnt("58");
		vo.setDoneCnt("342");
		vo.setCancelCnt("71");
		vo.setSumCnt("302");
		vo.setSumAmt("3000000");
		vo.setBefDayCnt("498");
		vo.setBefDayAmt("1000000");
		vo.setMonAccumCnt("108");
		vo.setMonAccumAmt("300000");
		vo.setJobRunNo("JO00007265");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbTermsAgreeDaySumService.registMbTermsAgreeDaySum(vo);
		vo.setJobRunNo("수정");
		mbTermsAgreeDaySumService.modifyMbTermsAgreeDaySum(vo);
		assertEquals("수정", mbTermsAgreeDaySumService.retrieveMbTermsAgreeDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbTermsAgreeDaySumService.retrieveMbTermsAgreeDaySumListCnt(searchVO);
		assertFalse(mbTermsAgreeDaySumService.retrieveMbTermsAgreeDaySumList(searchVO).isEmpty());
		mbTermsAgreeDaySumService.removeMbTermsAgreeDaySum(vo);
		assertEquals(before - 1, mbTermsAgreeDaySumService.retrieveMbTermsAgreeDaySumListCnt(searchVO));
	}
}
