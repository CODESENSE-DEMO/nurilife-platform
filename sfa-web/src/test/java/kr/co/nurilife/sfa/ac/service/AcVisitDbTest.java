package kr.co.nurilife.sfa.ac.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.batch.AcVisitBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 방문활동 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class AcVisitDbTest extends DbTestBase {

	@Resource(name = "acVisitService")
	private AcVisitService acVisitService;

	@Resource(name = "acVisitProcService")
	private AcVisitProcService acVisitProcService;

	@Resource(name = "acVisitBatchJob")
	private AcVisitBatchJob acVisitBatchJob;

	@Resource(name = "acVisitHistService")
	private AcVisitHistService acVisitHistService;

	@Resource(name = "acVisitAtchService")
	private AcVisitAtchService acVisitAtchService;

	@Resource(name = "acVisitDaySumService")
	private AcVisitDaySumService acVisitDaySumService;

	@Resource(name = "acVisitNotiService")
	private AcVisitNotiService acVisitNotiService;

	private static final String NO = "TAV00000202400";

	private AcVisitVO sample() {
		AcVisitVO vo = new AcVisitVO();
		vo.setAgentCd("AG003997");
		vo.setCustNo("CU00002766");
		vo.setCustNm("최지우");
		vo.setVisitDt("20220511");
		vo.setVisitTm("0920");
		vo.setVisitPurposeCd("02");
		vo.setPlaceNm("방문장소명 1");
		vo.setDurationMi("14");
		vo.setNextVisitDt("20220526");
		vo.setResultCd("03");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setVisitNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		acVisitService.registAcVisit(sample());
		acVisitProcService.assign(NO, user("user01"), "정상 처리");
		acVisitProcService.start(NO, user("user01"), "정상 처리");
		acVisitProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", acVisitService.retrieveAcVisit(sample()).getStatCd());
		assertEquals(3, acVisitProcService.retrieveHistory(NO).size());
		try {
			acVisitProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		AcVisitVO vo = sample();
		vo.setStatCd("04");
		acVisitService.registAcVisit(vo);
		assertEquals("01", acVisitService.retrieveAcVisit(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		acVisitService.registAcVisit(sample());
		acVisitService.modifyAcVisit(sample());
		acVisitProcService.assign(NO, user("user01"), "정상 처리");
		try {
			acVisitService.modifyAcVisit(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			acVisitService.removeAcVisit(sample());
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
		assertEquals(10, acVisitService.retrieveAcVisitList(searchVO).size());
		assertTrue(acVisitService.retrieveAcVisitListCnt(searchVO) >= 15);
		assertFalse(acVisitProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(acVisitProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		acVisitService.registAcVisit(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = acVisitBatchJob.exportFile("20220511", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = acVisitBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		acVisitService.registAcVisit(sample());
		int first = acVisitProcService.summarizeDaily("20220511", "T1");
		assertTrue(first >= 1);
		assertEquals(first, acVisitProcService.summarizeDaily("20220511", "T2"));
		assertTrue(acVisitBatchJob.summarize("20220511").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		AcVisitHistVO vo = new AcVisitHistVO();
		vo.setVisitNo("AV000002024001");
		vo.setHistSeq("99");
		vo.setCustNm("최지우");
		vo.setVisitDt("20240502");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("04");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240526153700");
		vo.setChgIp("10.20.22.44");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acVisitHistService.registAcVisitHist(vo);
		vo.setCustNm("수정");
		acVisitHistService.modifyAcVisitHist(vo);
		assertEquals("수정", acVisitHistService.retrieveAcVisitHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acVisitHistService.retrieveAcVisitHistListCnt(searchVO);
		assertFalse(acVisitHistService.retrieveAcVisitHistList(searchVO).isEmpty());
		acVisitHistService.removeAcVisitHist(vo);
		assertEquals(before - 1, acVisitHistService.retrieveAcVisitHistListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		AcVisitAtchVO vo = new AcVisitAtchVO();
		vo.setVisitNo("AV000002024001");
		vo.setAtchSeq("99");
		vo.setCustNm("박도윤");
		vo.setVisitDt("20230705");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00008639");
		vo.setFileSize("26");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230703");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acVisitAtchService.registAcVisitAtch(vo);
		vo.setCustNm("수정");
		acVisitAtchService.modifyAcVisitAtch(vo);
		assertEquals("수정", acVisitAtchService.retrieveAcVisitAtch(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acVisitAtchService.retrieveAcVisitAtchListCnt(searchVO);
		assertFalse(acVisitAtchService.retrieveAcVisitAtchList(searchVO).isEmpty());
		acVisitAtchService.removeAcVisitAtch(vo);
		assertEquals(before - 1, acVisitAtchService.retrieveAcVisitAtchListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		AcVisitDaySumVO vo = new AcVisitDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00008830");
		vo.setVisitPurposeCd("05");
		vo.setNewCnt("276");
		vo.setDoneCnt("41");
		vo.setCancelCnt("68");
		vo.setSumCnt("452");
		vo.setSumAmt("1000000");
		vo.setBefDayCnt("406");
		vo.setBefDayAmt("100000");
		vo.setMonAccumCnt("20");
		vo.setMonAccumAmt("3000000");
		vo.setJobRunNo("JO00007921");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acVisitDaySumService.registAcVisitDaySum(vo);
		vo.setJobRunNo("수정");
		acVisitDaySumService.modifyAcVisitDaySum(vo);
		assertEquals("수정", acVisitDaySumService.retrieveAcVisitDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acVisitDaySumService.retrieveAcVisitDaySumListCnt(searchVO);
		assertFalse(acVisitDaySumService.retrieveAcVisitDaySumList(searchVO).isEmpty());
		acVisitDaySumService.removeAcVisitDaySum(vo);
		assertEquals(before - 1, acVisitDaySumService.retrieveAcVisitDaySumListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		AcVisitNotiVO vo = new AcVisitNotiVO();
		vo.setVisitNo("AV000002024001");
		vo.setNotiSeq("99");
		vo.setCustNm("김민준");
		vo.setVisitDt("20231011");
		vo.setNotiChannelCd("03");
		vo.setNotiTypeCd("05");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20231015175800");
		vo.setReadYn("Y");
		vo.setSendResultCd("03");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		acVisitNotiService.registAcVisitNoti(vo);
		vo.setCustNm("수정");
		acVisitNotiService.modifyAcVisitNoti(vo);
		assertEquals("수정", acVisitNotiService.retrieveAcVisitNoti(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = acVisitNotiService.retrieveAcVisitNotiListCnt(searchVO);
		assertFalse(acVisitNotiService.retrieveAcVisitNotiList(searchVO).isEmpty());
		acVisitNotiService.removeAcVisitNoti(vo);
		assertEquals(before - 1, acVisitNotiService.retrieveAcVisitNotiListCnt(searchVO));
	}
}
