package kr.co.nurilife.ccs.vc.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.batch.VcComplaintBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 민원 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class VcComplaintDbTest extends DbTestBase {

	@Resource(name = "vcComplaintService")
	private VcComplaintService vcComplaintService;

	@Resource(name = "vcComplaintProcService")
	private VcComplaintProcService vcComplaintProcService;

	@Resource(name = "vcComplaintBatchJob")
	private VcComplaintBatchJob vcComplaintBatchJob;

	@Resource(name = "vcComplaintHistService")
	private VcComplaintHistService vcComplaintHistService;

	@Resource(name = "vcComplaintAprvService")
	private VcComplaintAprvService vcComplaintAprvService;

	@Resource(name = "vcComplaintDtlService")
	private VcComplaintDtlService vcComplaintDtlService;

	@Resource(name = "vcComplaintAtchService")
	private VcComplaintAtchService vcComplaintAtchService;

	private static final String NO = "TVC00000202400";

	private VcComplaintVO sample() {
		VcComplaintVO vo = new VcComplaintVO();
		vo.setReceiveDt("20221015");
		vo.setComplainerNm("최지우");
		vo.setTelNo("010-6215-8765");
		vo.setComplaintTypeCd("04");
		vo.setChannelCd("02");
		vo.setContNo("CO00002869");
		vo.setDueDt("20221016");
		vo.setClaimAmt("3000000");
		vo.setComplaintNm("민원제목 1");
		vo.setFssYn("N");
		vo.setRepeatYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setComplaintNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		vcComplaintService.insertVcComplaint(sample());
		VcComplaintAtchVO atch = new VcComplaintAtchVO();
		atch.setComplaintNo(NO);
		atch.setAtchSeq("1");
		atch.setComplainerNm("최지우");
		atch.setClaimAmt("3000000");
		atch.setAtchTypeCd("02");
		atch.setAtchFileId("user01");
		atch.setOrignlFileNm("원파일명 1");
		atch.setFileExtsn("FI00006121");
		atch.setFileSize("14");
		atch.setUploadUserId("user01");
		atch.setUploadDt("20220111");
		atch.setDelYn("N");
		vcComplaintAtchService.insertVcComplaintAtch(atch);
		vcComplaintProcService.allocate(NO, user("user01"), "정상 처리");
		vcComplaintProcService.begin(NO, user("user01"), "정상 처리");
		vcComplaintProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", vcComplaintService.selectVcComplaint(sample()).getStatCd());
		assertEquals(3, vcComplaintProcService.retrieveHistory(NO).size());
		try {
			vcComplaintProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		VcComplaintVO vo = sample();
		vo.setStatCd("04");
		vcComplaintService.insertVcComplaint(vo);
		assertEquals("01", vcComplaintService.selectVcComplaint(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		vcComplaintService.insertVcComplaint(sample());
		vcComplaintService.updateVcComplaint(sample());
		vcComplaintProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			vcComplaintService.updateVcComplaint(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			vcComplaintService.deleteVcComplaint(sample());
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
		assertEquals(10, vcComplaintService.selectVcComplaintList(searchVO).size());
		assertTrue(vcComplaintService.selectVcComplaintListTotCnt(searchVO) >= 15);
		assertFalse(vcComplaintProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(vcComplaintProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		vcComplaintService.insertVcComplaint(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = vcComplaintBatchJob.exportFile("20221015", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = vcComplaintBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		vcComplaintService.insertVcComplaint(sample());
		vcComplaintProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			vcComplaintProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		vcComplaintProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		VcComplaintHistVO vo = new VcComplaintHistVO();
		vo.setComplaintNo("VC000002024001");
		vo.setHistSeq("99");
		vo.setComplainerNm("김민준");
		vo.setClaimAmt("2500000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("04");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20221224092700");
		vo.setChgIp("10.20.1.249");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcComplaintHistService.insertVcComplaintHist(vo);
		vo.setComplainerNm("수정");
		vcComplaintHistService.updateVcComplaintHist(vo);
		assertEquals("수정", vcComplaintHistService.selectVcComplaintHist(vo).getComplainerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcComplaintHistService.selectVcComplaintHistListTotCnt(searchVO);
		assertFalse(vcComplaintHistService.selectVcComplaintHistList(searchVO).isEmpty());
		vcComplaintHistService.deleteVcComplaintHist(vo);
		assertEquals(before - 1, vcComplaintHistService.selectVcComplaintHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		VcComplaintAprvVO vo = new VcComplaintAprvVO();
		vo.setComplaintNo("VC000002024001");
		vo.setAprvSeq("99");
		vo.setComplainerNm("김민준");
		vo.setClaimAmt("3000000");
		vo.setAprvStepCd("02");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20240301");
		vo.setAprvDt("20240324122500");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcComplaintAprvService.insertVcComplaintAprv(vo);
		vo.setComplainerNm("수정");
		vcComplaintAprvService.updateVcComplaintAprv(vo);
		assertEquals("수정", vcComplaintAprvService.selectVcComplaintAprv(vo).getComplainerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcComplaintAprvService.selectVcComplaintAprvListTotCnt(searchVO);
		assertFalse(vcComplaintAprvService.selectVcComplaintAprvList(searchVO).isEmpty());
		vcComplaintAprvService.deleteVcComplaintAprv(vo);
		assertEquals(before - 1, vcComplaintAprvService.selectVcComplaintAprvListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		VcComplaintDtlVO vo = new VcComplaintDtlVO();
		vo.setComplaintNo("VC000002024001");
		vo.setDtlSeq("99");
		vo.setComplainerNm("이서연");
		vo.setClaimAmt("500000");
		vo.setItemCd("IT00003318");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("05");
		vo.setItemQty("83");
		vo.setUnitAmt("1000000");
		vo.setDtlAmt("1000000");
		vo.setMgmtNo("MG00002527");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcComplaintDtlService.insertVcComplaintDtl(vo);
		vo.setComplainerNm("수정");
		vcComplaintDtlService.updateVcComplaintDtl(vo);
		assertEquals("수정", vcComplaintDtlService.selectVcComplaintDtl(vo).getComplainerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcComplaintDtlService.selectVcComplaintDtlListTotCnt(searchVO);
		assertFalse(vcComplaintDtlService.selectVcComplaintDtlList(searchVO).isEmpty());
		vcComplaintDtlService.deleteVcComplaintDtl(vo);
		assertEquals(before - 1, vcComplaintDtlService.selectVcComplaintDtlListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		VcComplaintAtchVO vo = new VcComplaintAtchVO();
		vo.setComplaintNo("VC000002024001");
		vo.setAtchSeq("99");
		vo.setComplainerNm("최지우");
		vo.setClaimAmt("3000000");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00006121");
		vo.setFileSize("14");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220111");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		vcComplaintAtchService.insertVcComplaintAtch(vo);
		vo.setComplainerNm("수정");
		vcComplaintAtchService.updateVcComplaintAtch(vo);
		assertEquals("수정", vcComplaintAtchService.selectVcComplaintAtch(vo).getComplainerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = vcComplaintAtchService.selectVcComplaintAtchListTotCnt(searchVO);
		assertFalse(vcComplaintAtchService.selectVcComplaintAtchList(searchVO).isEmpty());
		vcComplaintAtchService.deleteVcComplaintAtch(vo);
		assertEquals(before - 1, vcComplaintAtchService.selectVcComplaintAtchListTotCnt(searchVO));
	}
}
