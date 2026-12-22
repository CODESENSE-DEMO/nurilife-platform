package kr.co.nurilife.ccs.vc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.batch.VcDisputeBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 분쟁조정 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class VcDisputeDbTest extends DbTestBase {

	@Resource(name = "vcDisputeService")
	private VcDisputeService vcDisputeService;

	@Resource(name = "vcDisputeProcService")
	private VcDisputeProcService vcDisputeProcService;

	@Resource(name = "vcDisputeBatchJob")
	private VcDisputeBatchJob vcDisputeBatchJob;

	@Resource(name = "vcDisputeHistService")
	private VcDisputeHistService vcDisputeHistService;

	@Resource(name = "vcDisputeAprvService")
	private VcDisputeAprvService vcDisputeAprvService;

	@Resource(name = "vcDisputeAtchService")
	private VcDisputeAtchService vcDisputeAtchService;

	@Resource(name = "vcDisputeNotiService")
	private VcDisputeNotiService vcDisputeNotiService;

	private static final String NO = "TVD00000202400";

	private VcDisputeVO sample() {
		VcDisputeVO vo = new VcDisputeVO();
		vo.setComplaintNo("VC000002024001");
		vo.setApplyDt("20220913");
		vo.setApplicantNm("이서연");
		vo.setDisputeTypeCd("05");
		vo.setClaimAmt("100000");
		vo.setMediateAmt("50000");
		vo.setMediateDt("20220916");
		vo.setAcceptYn("Y");
		vo.setLawsuitYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setDisputeNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		vcDisputeService.insertVcDispute(sample());
		vcDisputeProcService.allocate(NO, user("user01"), "정상 처리");
		vcDisputeProcService.begin(NO, user("user01"), "정상 처리");
		vcDisputeProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", vcDisputeService.selectVcDispute(sample()).getStatCd());
		assertEquals(3, vcDisputeProcService.retrieveHistory(NO).size());
		try {
			vcDisputeProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		VcDisputeVO vo = sample();
		vo.setStatCd("04");
		vcDisputeService.insertVcDispute(vo);
		assertEquals("01", vcDisputeService.selectVcDispute(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		vcDisputeService.insertVcDispute(sample());
		vcDisputeService.updateVcDispute(sample());
		vcDisputeProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			vcDisputeService.updateVcDispute(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			vcDisputeService.deleteVcDispute(sample());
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
		assertEquals(10, vcDisputeService.selectVcDisputeList(searchVO).size());
		assertTrue(vcDisputeService.selectVcDisputeListTotCnt(searchVO) >= 15);
		assertFalse(vcDisputeProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(vcDisputeProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		vcDisputeService.insertVcDispute(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = vcDisputeBatchJob.exportFile("20220913", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = vcDisputeBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		vcDisputeService.insertVcDispute(sample());
		vcDisputeProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			vcDisputeProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		vcDisputeProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		VcDisputeHistVO vo = new VcDisputeHistVO();
		vo.setDisputeNo("VD000002024001");
		vo.setHistSeq("99");
		vo.setApplicantNm("박도윤");
		vo.setClaimAmt("500000");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("04");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230506142600");
		vo.setChgIp("10.20.29.29");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcDisputeHistService.insertVcDisputeHist(vo);
		vo.setApplicantNm("수정");
		vcDisputeHistService.updateVcDisputeHist(vo);
		assertEquals("수정", vcDisputeHistService.selectVcDisputeHist(vo).getApplicantNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcDisputeHistService.selectVcDisputeHistListTotCnt(searchVO);
		assertFalse(vcDisputeHistService.selectVcDisputeHistList(searchVO).isEmpty());
		vcDisputeHistService.deleteVcDisputeHist(vo);
		assertEquals(before - 1, vcDisputeHistService.selectVcDisputeHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		VcDisputeAprvVO vo = new VcDisputeAprvVO();
		vo.setDisputeNo("VD000002024001");
		vo.setAprvSeq("99");
		vo.setApplicantNm("최지우");
		vo.setClaimAmt("1000000");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20230326");
		vo.setAprvDt("20230313130000");
		vo.setAprvStatCd("05");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcDisputeAprvService.insertVcDisputeAprv(vo);
		vo.setApplicantNm("수정");
		vcDisputeAprvService.updateVcDisputeAprv(vo);
		assertEquals("수정", vcDisputeAprvService.selectVcDisputeAprv(vo).getApplicantNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcDisputeAprvService.selectVcDisputeAprvListTotCnt(searchVO);
		assertFalse(vcDisputeAprvService.selectVcDisputeAprvList(searchVO).isEmpty());
		vcDisputeAprvService.deleteVcDisputeAprv(vo);
		assertEquals(before - 1, vcDisputeAprvService.selectVcDisputeAprvListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		VcDisputeAtchVO vo = new VcDisputeAtchVO();
		vo.setDisputeNo("VD000002024001");
		vo.setAtchSeq("99");
		vo.setApplicantNm("최지우");
		vo.setClaimAmt("2500000");
		vo.setAtchTypeCd("04");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00004231");
		vo.setFileSize("25");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220427");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcDisputeAtchService.insertVcDisputeAtch(vo);
		vo.setApplicantNm("수정");
		vcDisputeAtchService.updateVcDisputeAtch(vo);
		assertEquals("수정", vcDisputeAtchService.selectVcDisputeAtch(vo).getApplicantNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcDisputeAtchService.selectVcDisputeAtchListTotCnt(searchVO);
		assertFalse(vcDisputeAtchService.selectVcDisputeAtchList(searchVO).isEmpty());
		vcDisputeAtchService.deleteVcDisputeAtch(vo);
		assertEquals(before - 1, vcDisputeAtchService.selectVcDisputeAtchListTotCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		VcDisputeNotiVO vo = new VcDisputeNotiVO();
		vo.setDisputeNo("VD000002024001");
		vo.setNotiSeq("99");
		vo.setApplicantNm("김민준");
		vo.setClaimAmt("300000");
		vo.setNotiChannelCd("05");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240105124300");
		vo.setReadYn("Y");
		vo.setSendResultCd("05");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcDisputeNotiService.insertVcDisputeNoti(vo);
		vo.setApplicantNm("수정");
		vcDisputeNotiService.updateVcDisputeNoti(vo);
		assertEquals("수정", vcDisputeNotiService.selectVcDisputeNoti(vo).getApplicantNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcDisputeNotiService.selectVcDisputeNotiListTotCnt(searchVO);
		assertFalse(vcDisputeNotiService.selectVcDisputeNotiList(searchVO).isEmpty());
		vcDisputeNotiService.deleteVcDisputeNoti(vo);
		assertEquals(before - 1, vcDisputeNotiService.selectVcDisputeNotiListTotCnt(searchVO));
	}
}
