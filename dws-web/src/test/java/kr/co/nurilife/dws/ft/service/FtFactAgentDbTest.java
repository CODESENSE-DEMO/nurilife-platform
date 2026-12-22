package kr.co.nurilife.dws.ft.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.batch.FtFactAgentBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 설계사실적팩트 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class FtFactAgentDbTest extends DbTestBase {

	@Resource(name = "ftFactAgentService")
	private FtFactAgentService ftFactAgentService;

	@Resource(name = "ftFactAgentProcService")
	private FtFactAgentProcService ftFactAgentProcService;

	@Resource(name = "ftFactAgentBatchJob")
	private FtFactAgentBatchJob ftFactAgentBatchJob;

	@Resource(name = "ftFactAgentHistService")
	private FtFactAgentHistService ftFactAgentHistService;

	@Resource(name = "ftFactAgentDaySumService")
	private FtFactAgentDaySumService ftFactAgentDaySumService;

	@Resource(name = "ftFactAgentMonClsService")
	private FtFactAgentMonClsService ftFactAgentMonClsService;

	@Resource(name = "ftFactAgentCrctService")
	private FtFactAgentCrctService ftFactAgentCrctService;

	private static final String NO = "TFFA00002024001";

	private FtFactAgentVO sample() {
		FtFactAgentVO vo = new FtFactAgentVO();
		vo.setBaseDt("20220516");
		vo.setAgentCd("AG003758");
		vo.setAgentNm("박도윤");
		vo.setOrgKey("DDO00002024001");
		vo.setNewContCnt("428");
		vo.setPremAmt("300000");
		vo.setCommAmt("1000000");
		vo.setPersistRate("9.9");
		vo.setActiveYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setFactAgentNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ftFactAgentService.registFtFactAgent(sample());
		ftFactAgentProcService.extract(NO, user("user01"), "정상 처리");
		ftFactAgentProcService.cleanse(NO, user("user01"), "정상 처리");
		ftFactAgentProcService.load(NO, user("user01"), "정상 처리");
		ftFactAgentProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", ftFactAgentService.retrieveFtFactAgent(sample()).getStatCd());
		assertEquals(4, ftFactAgentProcService.retrieveHistory(NO).size());
		try {
			ftFactAgentProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		FtFactAgentVO vo = sample();
		vo.setStatCd("05");
		ftFactAgentService.registFtFactAgent(vo);
		assertEquals("01", ftFactAgentService.retrieveFtFactAgent(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ftFactAgentService.registFtFactAgent(sample());
		ftFactAgentService.modifyFtFactAgent(sample());
		ftFactAgentProcService.extract(NO, user("user01"), "정상 처리");
		try {
			ftFactAgentService.modifyFtFactAgent(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ftFactAgentService.removeFtFactAgent(sample());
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
		assertEquals(10, ftFactAgentService.retrieveFtFactAgentList(searchVO).size());
		assertTrue(ftFactAgentService.retrieveFtFactAgentListCnt(searchVO) >= 15);
		assertFalse(ftFactAgentProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ftFactAgentProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ftFactAgentService.registFtFactAgent(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ftFactAgentBatchJob.exportFile("20220516", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ftFactAgentBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		ftFactAgentService.registFtFactAgent(sample());
		int first = ftFactAgentProcService.summarizeDaily("20220516", "T1");
		assertTrue(first >= 1);
		assertEquals(first, ftFactAgentProcService.summarizeDaily("20220516", "T2"));
		assertTrue(ftFactAgentBatchJob.summarize("20220516").getSuccessCnt() >= first);
	}

	@Test
	public void 월마감과_해제() throws Exception {
		ftFactAgentService.registFtFactAgent(sample());
		int rows = ftFactAgentProcService.closeMonth("202205", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(ftFactAgentProcService.closeMonth(DtUtil.addYm("202205", 1), user("user01")) >= rows);
		try {
			ftFactAgentProcService.reopenMonth("202205", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		ftFactAgentProcService.reopenMonth(DtUtil.addYm("202205", 1), user("user01"));
		ftFactAgentProcService.reopenMonth("202205", user("user01"));
		assertEquals(rows, ftFactAgentProcService.closeMonth("202205", user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		ftFactAgentService.registFtFactAgent(sample());
		ftFactAgentProcService.correct(NO, "300000", "오기 정정", user("user01"));
		try {
			ftFactAgentProcService.correct(NO, "300000", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		FtFactAgentHistVO vo = new FtFactAgentHistVO();
		vo.setFactAgentNo("FFA00002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("박도윤");
		vo.setPremAmt("300000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("01");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220504122800");
		vo.setChgIp("10.20.30.142");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactAgentHistService.registFtFactAgentHist(vo);
		vo.setAgentNm("수정");
		ftFactAgentHistService.modifyFtFactAgentHist(vo);
		assertEquals("수정", ftFactAgentHistService.retrieveFtFactAgentHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactAgentHistService.retrieveFtFactAgentHistListCnt(searchVO);
		assertFalse(ftFactAgentHistService.retrieveFtFactAgentHistList(searchVO).isEmpty());
		ftFactAgentHistService.removeFtFactAgentHist(vo);
		assertEquals(before - 1, ftFactAgentHistService.retrieveFtFactAgentHistListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		FtFactAgentDaySumVO vo = new FtFactAgentDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00009843");
		vo.setSumGubunCd("03");
		vo.setNewCnt("53");
		vo.setDoneCnt("478");
		vo.setCancelCnt("118");
		vo.setSumCnt("105");
		vo.setSumAmt("500000");
		vo.setBefDayCnt("106");
		vo.setBefDayAmt("300000");
		vo.setMonAccumCnt("464");
		vo.setMonAccumAmt("300000");
		vo.setJobRunNo("JO00005756");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactAgentDaySumService.registFtFactAgentDaySum(vo);
		vo.setJobRunNo("수정");
		ftFactAgentDaySumService.modifyFtFactAgentDaySum(vo);
		assertEquals("수정", ftFactAgentDaySumService.retrieveFtFactAgentDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactAgentDaySumService.retrieveFtFactAgentDaySumListCnt(searchVO);
		assertFalse(ftFactAgentDaySumService.retrieveFtFactAgentDaySumList(searchVO).isEmpty());
		ftFactAgentDaySumService.removeFtFactAgentDaySum(vo);
		assertEquals(before - 1, ftFactAgentDaySumService.retrieveFtFactAgentDaySumListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		FtFactAgentMonClsVO vo = new FtFactAgentMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00001432");
		vo.setSumGubunCd("04");
		vo.setOpenCnt("172");
		vo.setOpenAmt("100000");
		vo.setIncAmt("500000");
		vo.setDecAmt("1000000");
		vo.setCloseCnt("56");
		vo.setCloseAmt("100000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20241102");
		vo.setCloseYn("Y");
		vo.setReopenCnt("449");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactAgentMonClsService.registFtFactAgentMonCls(vo);
		vo.setCloseUserId("수정");
		ftFactAgentMonClsService.modifyFtFactAgentMonCls(vo);
		assertEquals("수정", ftFactAgentMonClsService.retrieveFtFactAgentMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactAgentMonClsService.retrieveFtFactAgentMonClsListCnt(searchVO);
		assertFalse(ftFactAgentMonClsService.retrieveFtFactAgentMonClsList(searchVO).isEmpty());
		ftFactAgentMonClsService.removeFtFactAgentMonCls(vo);
		assertEquals(before - 1, ftFactAgentMonClsService.retrieveFtFactAgentMonClsListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		FtFactAgentCrctVO vo = new FtFactAgentCrctVO();
		vo.setFactAgentNo("FFA00002024001");
		vo.setCrctSeq("99");
		vo.setAgentNm("이서연");
		vo.setPremAmt("3000000");
		vo.setCrctTypeCd("05");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("1000000");
		vo.setAftCrctAmt("3000000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20240216");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ftFactAgentCrctService.registFtFactAgentCrct(vo);
		vo.setAgentNm("수정");
		ftFactAgentCrctService.modifyFtFactAgentCrct(vo);
		assertEquals("수정", ftFactAgentCrctService.retrieveFtFactAgentCrct(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ftFactAgentCrctService.retrieveFtFactAgentCrctListCnt(searchVO);
		assertFalse(ftFactAgentCrctService.retrieveFtFactAgentCrctList(searchVO).isEmpty());
		ftFactAgentCrctService.removeFtFactAgentCrct(vo);
		assertEquals(before - 1, ftFactAgentCrctService.retrieveFtFactAgentCrctListCnt(searchVO));
	}
}
