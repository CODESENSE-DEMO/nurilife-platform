package kr.co.nurilife.ccs.vc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.batch.VcVocOpinionBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 고객의소리 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class VcVocOpinionDbTest extends DbTestBase {

	@Resource(name = "vcVocOpinionService")
	private VcVocOpinionService vcVocOpinionService;

	@Resource(name = "vcVocOpinionProcService")
	private VcVocOpinionProcService vcVocOpinionProcService;

	@Resource(name = "vcVocOpinionBatchJob")
	private VcVocOpinionBatchJob vcVocOpinionBatchJob;

	@Resource(name = "vcVocOpinionHistService")
	private VcVocOpinionHistService vcVocOpinionHistService;

	@Resource(name = "vcVocOpinionNotiService")
	private VcVocOpinionNotiService vcVocOpinionNotiService;

	@Resource(name = "vcVocOpinionAtchService")
	private VcVocOpinionAtchService vcVocOpinionAtchService;

	@Resource(name = "vcVocOpinionDaySumService")
	private VcVocOpinionDaySumService vcVocOpinionDaySumService;

	private static final String NO = "TVVO0000202400";

	private VcVocOpinionVO sample() {
		VcVocOpinionVO vo = new VcVocOpinionVO();
		vo.setReceiveDt("20221109");
		vo.setCustNm("박도윤");
		vo.setVocTypeCd("03");
		vo.setVocNm("의견제목 1");
		vo.setVocCn("의견내용 1");
		vo.setSatisfyScore("28");
		vo.setDeptCd("DE00004294");
		vo.setReplyDt("20221114");
		vo.setOpenYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setVocNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		vcVocOpinionService.insertVcVocOpinion(sample());
		vcVocOpinionProcService.allocate(NO, user("user01"), "정상 처리");
		vcVocOpinionProcService.begin(NO, user("user01"), "정상 처리");
		vcVocOpinionProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", vcVocOpinionService.selectVcVocOpinion(sample()).getStatCd());
		assertEquals(3, vcVocOpinionProcService.retrieveHistory(NO).size());
		try {
			vcVocOpinionProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		VcVocOpinionVO vo = sample();
		vo.setStatCd("04");
		vcVocOpinionService.insertVcVocOpinion(vo);
		assertEquals("01", vcVocOpinionService.selectVcVocOpinion(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		vcVocOpinionService.insertVcVocOpinion(sample());
		vcVocOpinionService.updateVcVocOpinion(sample());
		vcVocOpinionProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			vcVocOpinionService.updateVcVocOpinion(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			vcVocOpinionService.deleteVcVocOpinion(sample());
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
		assertEquals(10, vcVocOpinionService.selectVcVocOpinionList(searchVO).size());
		assertTrue(vcVocOpinionService.selectVcVocOpinionListTotCnt(searchVO) >= 15);
		assertFalse(vcVocOpinionProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(vcVocOpinionProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		vcVocOpinionService.insertVcVocOpinion(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = vcVocOpinionBatchJob.exportFile("20221109", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = vcVocOpinionBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 일집계는_다시_돌려도_같다() throws Exception {
		vcVocOpinionService.insertVcVocOpinion(sample());
		int first = vcVocOpinionProcService.summarizeDaily("20221109", "T1");
		assertTrue(first >= 1);
		assertEquals(first, vcVocOpinionProcService.summarizeDaily("20221109", "T2"));
		assertTrue(vcVocOpinionBatchJob.summarize("20221109").getSuccessCnt() >= first);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		VcVocOpinionHistVO vo = new VcVocOpinionHistVO();
		vo.setVocNo("VVO00002024001");
		vo.setHistSeq("99");
		vo.setCustNm("김민준");
		vo.setReceiveDt("20230102");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("01");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230106163500");
		vo.setChgIp("10.20.30.197");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcVocOpinionHistService.insertVcVocOpinionHist(vo);
		vo.setCustNm("수정");
		vcVocOpinionHistService.updateVcVocOpinionHist(vo);
		assertEquals("수정", vcVocOpinionHistService.selectVcVocOpinionHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcVocOpinionHistService.selectVcVocOpinionHistListTotCnt(searchVO);
		assertFalse(vcVocOpinionHistService.selectVcVocOpinionHistList(searchVO).isEmpty());
		vcVocOpinionHistService.deleteVcVocOpinionHist(vo);
		assertEquals(before - 1, vcVocOpinionHistService.selectVcVocOpinionHistListTotCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		VcVocOpinionNotiVO vo = new VcVocOpinionNotiVO();
		vo.setVocNo("VVO00002024001");
		vo.setNotiSeq("99");
		vo.setCustNm("박도윤");
		vo.setReceiveDt("20220717");
		vo.setNotiChannelCd("05");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20220707164600");
		vo.setReadYn("Y");
		vo.setSendResultCd("02");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcVocOpinionNotiService.insertVcVocOpinionNoti(vo);
		vo.setCustNm("수정");
		vcVocOpinionNotiService.updateVcVocOpinionNoti(vo);
		assertEquals("수정", vcVocOpinionNotiService.selectVcVocOpinionNoti(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcVocOpinionNotiService.selectVcVocOpinionNotiListTotCnt(searchVO);
		assertFalse(vcVocOpinionNotiService.selectVcVocOpinionNotiList(searchVO).isEmpty());
		vcVocOpinionNotiService.deleteVcVocOpinionNoti(vo);
		assertEquals(before - 1, vcVocOpinionNotiService.selectVcVocOpinionNotiListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		VcVocOpinionAtchVO vo = new VcVocOpinionAtchVO();
		vo.setVocNo("VVO00002024001");
		vo.setAtchSeq("99");
		vo.setCustNm("박도윤");
		vo.setReceiveDt("20221203");
		vo.setAtchTypeCd("01");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00000860");
		vo.setFileSize("15");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20221217");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcVocOpinionAtchService.insertVcVocOpinionAtch(vo);
		vo.setCustNm("수정");
		vcVocOpinionAtchService.updateVcVocOpinionAtch(vo);
		assertEquals("수정", vcVocOpinionAtchService.selectVcVocOpinionAtch(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcVocOpinionAtchService.selectVcVocOpinionAtchListTotCnt(searchVO);
		assertFalse(vcVocOpinionAtchService.selectVcVocOpinionAtchList(searchVO).isEmpty());
		vcVocOpinionAtchService.deleteVcVocOpinionAtch(vo);
		assertEquals(before - 1, vcVocOpinionAtchService.selectVcVocOpinionAtchListTotCnt(searchVO));
	}

	@Test
	public void 일집계_등록_수정_삭제() throws Exception {
		VcVocOpinionDaySumVO vo = new VcVocOpinionDaySumVO();
		vo.setSumDt("20301231");
		vo.setSumOrgCd("SU00002018");
		vo.setVocTypeCd("05");
		vo.setNewCnt("66");
		vo.setDoneCnt("430");
		vo.setCancelCnt("431");
		vo.setSumCnt("375");
		vo.setSumAmt("3000000");
		vo.setBefDayCnt("405");
		vo.setBefDayAmt("500000");
		vo.setMonAccumCnt("215");
		vo.setMonAccumAmt("2500000");
		vo.setJobRunNo("JO00005878");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcVocOpinionDaySumService.insertVcVocOpinionDaySum(vo);
		vo.setJobRunNo("수정");
		vcVocOpinionDaySumService.updateVcVocOpinionDaySum(vo);
		assertEquals("수정", vcVocOpinionDaySumService.selectVcVocOpinionDaySum(vo).getJobRunNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcVocOpinionDaySumService.selectVcVocOpinionDaySumListTotCnt(searchVO);
		assertFalse(vcVocOpinionDaySumService.selectVcVocOpinionDaySumList(searchVO).isEmpty());
		vcVocOpinionDaySumService.deleteVcVocOpinionDaySum(vo);
		assertEquals(before - 1, vcVocOpinionDaySumService.selectVcVocOpinionDaySumListTotCnt(searchVO));
	}
}
