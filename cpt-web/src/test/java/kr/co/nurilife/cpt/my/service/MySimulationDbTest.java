package kr.co.nurilife.cpt.my.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.batch.MySimulationBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 해약환급금조회 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class MySimulationDbTest extends DbTestBase {

	@Resource(name = "mySimulationService")
	private MySimulationService mySimulationService;

	@Resource(name = "mySimulationProcService")
	private MySimulationProcService mySimulationProcService;

	@Resource(name = "mySimulationBatchJob")
	private MySimulationBatchJob mySimulationBatchJob;

	@Resource(name = "mySimulationHistService")
	private MySimulationHistService mySimulationHistService;

	@Resource(name = "mySimulationDtlService")
	private MySimulationDtlService mySimulationDtlService;

	@Resource(name = "mySimulationDaySumService")
	private MySimulationDaySumService mySimulationDaySumService;

	@Resource(name = "mySimulationErrService")
	private MySimulationErrService mySimulationErrService;

	private static final String NO = "TMS00000202400";

	private MySimulationVO sample() {
		MySimulationVO vo = new MySimulationVO();
		vo.setContNo("CO00002526");
		vo.setMemberNm("김민준");
		vo.setBaseDt("20220905");
		vo.setPaidPremAmt("2500000");
		vo.setReserveAmt("2500000");
		vo.setSurrenderAmt("1000000");
		vo.setLoanAmt("1000000");
		vo.setNetAmt("0");
		vo.setReturnRate("26.2");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setSimulNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		mySimulationService.registMySimulation(sample());
		mySimulationProcService.verify(NO, user("user01"), "정상 처리");
		mySimulationProcService.receive(NO, user("user01"), "정상 처리");
		mySimulationProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", mySimulationService.retrieveMySimulation(sample()).getStatCd());
		assertEquals(3, mySimulationProcService.retrieveHistory(NO).size());
		try {
			mySimulationProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		MySimulationVO vo = sample();
		vo.setStatCd("04");
		mySimulationService.registMySimulation(vo);
		assertEquals("01", mySimulationService.retrieveMySimulation(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		mySimulationService.registMySimulation(sample());
		mySimulationService.modifyMySimulation(sample());
		mySimulationProcService.verify(NO, user("user01"), "정상 처리");
		try {
			mySimulationService.modifyMySimulation(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			mySimulationService.removeMySimulation(sample());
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
		assertEquals(10, mySimulationService.retrieveMySimulationList(searchVO).size());
		assertTrue(mySimulationService.retrieveMySimulationListCnt(searchVO) >= 15);
		assertFalse(mySimulationProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(mySimulationProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		mySimulationService.registMySimulation(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = mySimulationBatchJob.exportFile("20220905", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = mySimulationBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		mySimulationService.registMySimulation(sample());
		int first = mySimulationProcService.summarizeDaily("20220905", "T1");
		assertTrue(first >= 1);
		assertEquals(first, mySimulationProcService.summarizeDaily("20220905", "T2"));
		assertTrue(mySimulationBatchJob.summarize("20220905").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		MySimulationHistVO vo = new MySimulationHistVO();
		vo.setSimulNo("MS000002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("이서연");
		vo.setPaidPremAmt("100000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("05");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240519165200");
		vo.setChgIp("10.20.28.17");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mySimulationHistService.registMySimulationHist(vo);
		vo.setMemberNm("수정");
		mySimulationHistService.modifyMySimulationHist(vo);
		assertEquals("수정", mySimulationHistService.retrieveMySimulationHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mySimulationHistService.retrieveMySimulationHistListCnt(searchVO);
		assertFalse(mySimulationHistService.retrieveMySimulationHistList(searchVO).isEmpty());
		mySimulationHistService.removeMySimulationHist(vo);
		assertEquals(before - 1, mySimulationHistService.retrieveMySimulationHistListCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		MySimulationDtlVO vo = new MySimulationDtlVO();
		vo.setSimulNo("MS000002024001");
		vo.setDtlSeq("99");
		vo.setMemberNm("최지우");
		vo.setPaidPremAmt("3000000");
		vo.setItemCd("IT00009169");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("05");
		vo.setItemQty("476");
		vo.setUnitAmt("3000000");
		vo.setDtlAmt("300000");
		vo.setMgmtNo("MG00003646");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mySimulationDtlService.registMySimulationDtl(vo);
		vo.setMemberNm("수정");
		mySimulationDtlService.modifyMySimulationDtl(vo);
		assertEquals("수정", mySimulationDtlService.retrieveMySimulationDtl(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mySimulationDtlService.retrieveMySimulationDtlListCnt(searchVO);
		assertFalse(mySimulationDtlService.retrieveMySimulationDtlList(searchVO).isEmpty());
		mySimulationDtlService.removeMySimulationDtl(vo);
		assertEquals(before - 1, mySimulationDtlService.retrieveMySimulationDtlListCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		MySimulationDaySumVO vo = new MySimulationDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00000337");
		vo.setSumGubunCd("05");
		vo.setNewCnt("150");
		vo.setDoneCnt("67");
		vo.setCancelCnt("194");
		vo.setSumCnt("14");
		vo.setSumAmt("2500000");
		vo.setBefDayCnt("205");
		vo.setBefDayAmt("3000000");
		vo.setMonAccumCnt("227");
		vo.setMonAccumAmt("500000");
		vo.setJobRunNo("JO00000356");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mySimulationDaySumService.registMySimulationDaySum(vo);
		vo.setJobRunNo("수정");
		mySimulationDaySumService.modifyMySimulationDaySum(vo);
		assertEquals("수정", mySimulationDaySumService.retrieveMySimulationDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mySimulationDaySumService.retrieveMySimulationDaySumListCnt(searchVO);
		assertFalse(mySimulationDaySumService.retrieveMySimulationDaySumList(searchVO).isEmpty());
		mySimulationDaySumService.removeMySimulationDaySum(vo);
		assertEquals(before - 1, mySimulationDaySumService.retrieveMySimulationDaySumListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		MySimulationErrVO vo = new MySimulationErrVO();
		vo.setSimulNo("MS000002024001");
		vo.setErrSeq("99");
		vo.setMemberNm("박도윤");
		vo.setPaidPremAmt("300000");
		vo.setErrCd("ER00008042");
		vo.setErrStepCd("05");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20221228153600");
		vo.setRetryCnt("82");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20221202");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mySimulationErrService.registMySimulationErr(vo);
		vo.setMemberNm("수정");
		mySimulationErrService.modifyMySimulationErr(vo);
		assertEquals("수정", mySimulationErrService.retrieveMySimulationErr(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mySimulationErrService.retrieveMySimulationErrListCnt(searchVO);
		assertFalse(mySimulationErrService.retrieveMySimulationErrList(searchVO).isEmpty());
		mySimulationErrService.removeMySimulationErr(vo);
		assertEquals(before - 1, mySimulationErrService.retrieveMySimulationErrListCnt(searchVO));
	}
}
