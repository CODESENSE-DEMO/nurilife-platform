package kr.co.nurilife.fis.ap.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.batch.ApPayReqBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 지급요청 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class ApPayReqDbTest extends DbTestBase {

	@Resource(name = "apPayReqService")
	private ApPayReqService apPayReqService;

	@Resource(name = "apPayReqProcService")
	private ApPayReqProcService apPayReqProcService;

	@Resource(name = "apPayReqBatchJob")
	private ApPayReqBatchJob apPayReqBatchJob;

	@Resource(name = "apPayReqHistService")
	private ApPayReqHistService apPayReqHistService;

	@Resource(name = "apPayReqAprvService")
	private ApPayReqAprvService apPayReqAprvService;

	@Resource(name = "apPayReqDtlService")
	private ApPayReqDtlService apPayReqDtlService;

	@Resource(name = "apPayReqNotiService")
	private ApPayReqNotiService apPayReqNotiService;

	private static final String NO = "TAPR0000202400";

	private ApPayReqVO sample() {
		ApPayReqVO vo = new ApPayReqVO();
		vo.setReqDt("20230303");
		vo.setPayDueDt("20230312");
		vo.setVendorCd("AV02024001");
		vo.setVendorNm("거래처명 1");
		vo.setBankCd("521");
		vo.setAcctNo("AC00004006");
		vo.setSupplyAmt("500000");
		vo.setVatAmt("300000");
		vo.setPayAmt("800000");
		vo.setPayTypeCd("05");
		vo.setUrgentYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setPayReqNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		apPayReqService.insertApPayReq(sample());
		apPayReqProcService.requestAprv(NO, user("user01"), "정상 처리");
		apPayReqProcService.approve(NO, user("user02"), "정상 처리");
		apPayReqProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", apPayReqService.selectApPayReq(sample()).getStatCd());
		assertEquals(3, apPayReqProcService.retrieveHistory(NO).size());
		try {
			apPayReqProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		ApPayReqVO vo = sample();
		vo.setStatCd("04");
		apPayReqService.insertApPayReq(vo);
		assertEquals("01", apPayReqService.selectApPayReq(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		apPayReqService.insertApPayReq(sample());
		apPayReqService.updateApPayReq(sample());
		apPayReqProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			apPayReqService.updateApPayReq(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			apPayReqService.deleteApPayReq(sample());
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
		assertEquals(10, apPayReqService.selectApPayReqList(searchVO).size());
		assertTrue(apPayReqService.selectApPayReqListTotCnt(searchVO) >= 15);
		assertFalse(apPayReqProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(apPayReqProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		apPayReqService.insertApPayReq(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = apPayReqBatchJob.exportFile("20230303", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = apPayReqBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		apPayReqService.insertApPayReq(sample());
		apPayReqProcService.requestAprv(NO, user("user01"), null);
		apPayReqProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		ApPayReqHistVO vo = new ApPayReqHistVO();
		vo.setPayReqNo("APR00002024001");
		vo.setHistSeq("99");
		vo.setVendorNm("거래처명 1");
		vo.setSupplyAmt("3000000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("02");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230721093200");
		vo.setChgIp("10.20.9.157");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apPayReqHistService.insertApPayReqHist(vo);
		vo.setVendorNm("수정");
		apPayReqHistService.updateApPayReqHist(vo);
		assertEquals("수정", apPayReqHistService.selectApPayReqHist(vo).getVendorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apPayReqHistService.selectApPayReqHistListTotCnt(searchVO);
		assertFalse(apPayReqHistService.selectApPayReqHistList(searchVO).isEmpty());
		apPayReqHistService.deleteApPayReqHist(vo);
		assertEquals(before - 1, apPayReqHistService.selectApPayReqHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		ApPayReqAprvVO vo = new ApPayReqAprvVO();
		vo.setPayReqNo("APR00002024001");
		vo.setAprvSeq("99");
		vo.setVendorNm("거래처명 1");
		vo.setSupplyAmt("300000");
		vo.setAprvStepCd("05");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20220624");
		vo.setAprvDt("20220624171600");
		vo.setAprvStatCd("02");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apPayReqAprvService.insertApPayReqAprv(vo);
		vo.setVendorNm("수정");
		apPayReqAprvService.updateApPayReqAprv(vo);
		assertEquals("수정", apPayReqAprvService.selectApPayReqAprv(vo).getVendorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apPayReqAprvService.selectApPayReqAprvListTotCnt(searchVO);
		assertFalse(apPayReqAprvService.selectApPayReqAprvList(searchVO).isEmpty());
		apPayReqAprvService.deleteApPayReqAprv(vo);
		assertEquals(before - 1, apPayReqAprvService.selectApPayReqAprvListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		ApPayReqDtlVO vo = new ApPayReqDtlVO();
		vo.setPayReqNo("APR00002024001");
		vo.setDtlSeq("99");
		vo.setVendorNm("거래처명 1");
		vo.setSupplyAmt("3000000");
		vo.setItemCd("IT00003196");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("02");
		vo.setItemQty("257");
		vo.setUnitAmt("3000000");
		vo.setDtlAmt("100000");
		vo.setMgmtNo("MG00007996");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apPayReqDtlService.insertApPayReqDtl(vo);
		vo.setVendorNm("수정");
		apPayReqDtlService.updateApPayReqDtl(vo);
		assertEquals("수정", apPayReqDtlService.selectApPayReqDtl(vo).getVendorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apPayReqDtlService.selectApPayReqDtlListTotCnt(searchVO);
		assertFalse(apPayReqDtlService.selectApPayReqDtlList(searchVO).isEmpty());
		apPayReqDtlService.deleteApPayReqDtl(vo);
		assertEquals(before - 1, apPayReqDtlService.selectApPayReqDtlListTotCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		ApPayReqNotiVO vo = new ApPayReqNotiVO();
		vo.setPayReqNo("APR00002024001");
		vo.setNotiSeq("99");
		vo.setVendorNm("거래처명 1");
		vo.setSupplyAmt("3000000");
		vo.setNotiChannelCd("03");
		vo.setNotiTypeCd("02");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20220419165800");
		vo.setReadYn("Y");
		vo.setSendResultCd("05");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apPayReqNotiService.insertApPayReqNoti(vo);
		vo.setVendorNm("수정");
		apPayReqNotiService.updateApPayReqNoti(vo);
		assertEquals("수정", apPayReqNotiService.selectApPayReqNoti(vo).getVendorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apPayReqNotiService.selectApPayReqNotiListTotCnt(searchVO);
		assertFalse(apPayReqNotiService.selectApPayReqNotiList(searchVO).isEmpty());
		apPayReqNotiService.deleteApPayReqNoti(vo);
		assertEquals(before - 1, apPayReqNotiService.selectApPayReqNotiListTotCnt(searchVO));
	}
}
