package kr.co.nurilife.sfa.rm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.batch.RmRecruitBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 위촉 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RmRecruitDbTest extends DbTestBase {

	@Resource(name = "rmRecruitService")
	private RmRecruitService rmRecruitService;

	@Resource(name = "rmRecruitProcService")
	private RmRecruitProcService rmRecruitProcService;

	@Resource(name = "rmRecruitBatchJob")
	private RmRecruitBatchJob rmRecruitBatchJob;

	@Resource(name = "rmRecruitHistService")
	private RmRecruitHistService rmRecruitHistService;

	@Resource(name = "rmRecruitAprvService")
	private RmRecruitAprvService rmRecruitAprvService;

	@Resource(name = "rmRecruitAtchService")
	private RmRecruitAtchService rmRecruitAtchService;

	@Resource(name = "rmRecruitNotiService")
	private RmRecruitNotiService rmRecruitNotiService;

	private static final String NO = "TRR00000202400";

	private RmRecruitVO sample() {
		RmRecruitVO vo = new RmRecruitVO();
		vo.setAgentNm("최지우");
		vo.setMobileNo("010-7854-8993");
		vo.setOrgCd("OR4632");
		vo.setRecruiterCd("RE005846");
		vo.setApplyDt("20240606");
		vo.setRecruitDt("20240608");
		vo.setCareerTypeCd("01");
		vo.setSettleAmt("1000000");
		vo.setGuaranteeAmt("1000000");
		vo.setCrossSellYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setRecruitNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rmRecruitService.registRmRecruit(sample());
		rmRecruitProcService.assign(NO, user("user01"), "정상 처리");
		rmRecruitProcService.start(NO, user("user01"), "정상 처리");
		rmRecruitProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", rmRecruitService.retrieveRmRecruit(sample()).getStatCd());
		assertEquals(3, rmRecruitProcService.retrieveHistory(NO).size());
		try {
			rmRecruitProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RmRecruitVO vo = sample();
		vo.setStatCd("04");
		rmRecruitService.registRmRecruit(vo);
		assertEquals("01", rmRecruitService.retrieveRmRecruit(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rmRecruitService.registRmRecruit(sample());
		rmRecruitService.modifyRmRecruit(sample());
		rmRecruitProcService.assign(NO, user("user01"), "정상 처리");
		try {
			rmRecruitService.modifyRmRecruit(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rmRecruitService.removeRmRecruit(sample());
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
		assertEquals(10, rmRecruitService.retrieveRmRecruitList(searchVO).size());
		assertTrue(rmRecruitService.retrieveRmRecruitListCnt(searchVO) >= 15);
		assertFalse(rmRecruitProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rmRecruitProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rmRecruitService.registRmRecruit(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rmRecruitBatchJob.exportFile("20240606", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rmRecruitBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		rmRecruitService.registRmRecruit(sample());
		rmRecruitProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			rmRecruitProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		rmRecruitProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RmRecruitHistVO vo = new RmRecruitHistVO();
		vo.setRecruitNo("RR000002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("최지우");
		vo.setSettleAmt("2500000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("03");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230103165300");
		vo.setChgIp("10.20.30.159");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmRecruitHistService.registRmRecruitHist(vo);
		vo.setAgentNm("수정");
		rmRecruitHistService.modifyRmRecruitHist(vo);
		assertEquals("수정", rmRecruitHistService.retrieveRmRecruitHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmRecruitHistService.retrieveRmRecruitHistListCnt(searchVO);
		assertFalse(rmRecruitHistService.retrieveRmRecruitHistList(searchVO).isEmpty());
		rmRecruitHistService.removeRmRecruitHist(vo);
		assertEquals(before - 1, rmRecruitHistService.retrieveRmRecruitHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		RmRecruitAprvVO vo = new RmRecruitAprvVO();
		vo.setRecruitNo("RR000002024001");
		vo.setAprvSeq("99");
		vo.setAgentNm("최지우");
		vo.setSettleAmt("500000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20231205");
		vo.setAprvDt("20231226131500");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmRecruitAprvService.registRmRecruitAprv(vo);
		vo.setAgentNm("수정");
		rmRecruitAprvService.modifyRmRecruitAprv(vo);
		assertEquals("수정", rmRecruitAprvService.retrieveRmRecruitAprv(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmRecruitAprvService.retrieveRmRecruitAprvListCnt(searchVO);
		assertFalse(rmRecruitAprvService.retrieveRmRecruitAprvList(searchVO).isEmpty());
		rmRecruitAprvService.removeRmRecruitAprv(vo);
		assertEquals(before - 1, rmRecruitAprvService.retrieveRmRecruitAprvListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		RmRecruitAtchVO vo = new RmRecruitAtchVO();
		vo.setRecruitNo("RR000002024001");
		vo.setAtchSeq("99");
		vo.setAgentNm("이서연");
		vo.setSettleAmt("100000");
		vo.setAtchTypeCd("03");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00006631");
		vo.setFileSize("13");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220104");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmRecruitAtchService.registRmRecruitAtch(vo);
		vo.setAgentNm("수정");
		rmRecruitAtchService.modifyRmRecruitAtch(vo);
		assertEquals("수정", rmRecruitAtchService.retrieveRmRecruitAtch(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmRecruitAtchService.retrieveRmRecruitAtchListCnt(searchVO);
		assertFalse(rmRecruitAtchService.retrieveRmRecruitAtchList(searchVO).isEmpty());
		rmRecruitAtchService.removeRmRecruitAtch(vo);
		assertEquals(before - 1, rmRecruitAtchService.retrieveRmRecruitAtchListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		RmRecruitNotiVO vo = new RmRecruitNotiVO();
		vo.setRecruitNo("RR000002024001");
		vo.setNotiSeq("99");
		vo.setAgentNm("최지우");
		vo.setSettleAmt("2500000");
		vo.setNotiChannelCd("03");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("김민준");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240724163200");
		vo.setReadYn("Y");
		vo.setSendResultCd("03");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmRecruitNotiService.registRmRecruitNoti(vo);
		vo.setAgentNm("수정");
		rmRecruitNotiService.modifyRmRecruitNoti(vo);
		assertEquals("수정", rmRecruitNotiService.retrieveRmRecruitNoti(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmRecruitNotiService.retrieveRmRecruitNotiListCnt(searchVO);
		assertFalse(rmRecruitNotiService.retrieveRmRecruitNotiList(searchVO).isEmpty());
		rmRecruitNotiService.removeRmRecruitNoti(vo);
		assertEquals(before - 1, rmRecruitNotiService.retrieveRmRecruitNotiListCnt(searchVO));
	}
}
