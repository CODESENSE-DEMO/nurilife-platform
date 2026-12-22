package kr.co.nurilife.fis.fa.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.batch.FaDisposalBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 자산처분 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class FaDisposalDbTest extends DbTestBase {

	@Resource(name = "faDisposalService")
	private FaDisposalService faDisposalService;

	@Resource(name = "faDisposalProcService")
	private FaDisposalProcService faDisposalProcService;

	@Resource(name = "faDisposalBatchJob")
	private FaDisposalBatchJob faDisposalBatchJob;

	@Resource(name = "faDisposalHistService")
	private FaDisposalHistService faDisposalHistService;

	@Resource(name = "faDisposalAprvService")
	private FaDisposalAprvService faDisposalAprvService;

	@Resource(name = "faDisposalDtlService")
	private FaDisposalDtlService faDisposalDtlService;

	@Resource(name = "faDisposalAtchService")
	private FaDisposalAtchService faDisposalAtchService;

	private static final String NO = "TFD00000202400";

	private FaDisposalVO sample() {
		FaDisposalVO vo = new FaDisposalVO();
		vo.setAssetNo("FA000002024001");
		vo.setDisposalDt("20240512");
		vo.setDisposalTypeCd("01");
		vo.setBookAmt("2500000");
		vo.setSaleAmt("2500000");
		vo.setGainLossAmt("0");
		vo.setBuyerNm("매수자명 1");
		vo.setTaxInvoiceYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setDisposalNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		faDisposalService.insertFaDisposal(sample());
		faDisposalProcService.requestAprv(NO, user("user01"), "정상 처리");
		faDisposalProcService.approve(NO, user("user02"), "정상 처리");
		faDisposalProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", faDisposalService.selectFaDisposal(sample()).getStatCd());
		assertEquals(3, faDisposalProcService.retrieveHistory(NO).size());
		try {
			faDisposalProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		FaDisposalVO vo = sample();
		vo.setStatCd("04");
		faDisposalService.insertFaDisposal(vo);
		assertEquals("01", faDisposalService.selectFaDisposal(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		faDisposalService.insertFaDisposal(sample());
		faDisposalService.updateFaDisposal(sample());
		faDisposalProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			faDisposalService.updateFaDisposal(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			faDisposalService.deleteFaDisposal(sample());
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
		assertEquals(10, faDisposalService.selectFaDisposalList(searchVO).size());
		assertTrue(faDisposalService.selectFaDisposalListTotCnt(searchVO) >= 15);
		assertFalse(faDisposalProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(faDisposalProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		faDisposalService.insertFaDisposal(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = faDisposalBatchJob.exportFile("20240512", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = faDisposalBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		faDisposalService.insertFaDisposal(sample());
		faDisposalProcService.requestAprv(NO, user("user01"), null);
		faDisposalProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		FaDisposalHistVO vo = new FaDisposalHistVO();
		vo.setDisposalNo("FD000002024001");
		vo.setHistSeq("99");
		vo.setBuyerNm("매수자명 1");
		vo.setBookAmt("1000000");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("02");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20231012161200");
		vo.setChgIp("10.20.11.211");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		faDisposalHistService.insertFaDisposalHist(vo);
		vo.setBuyerNm("수정");
		faDisposalHistService.updateFaDisposalHist(vo);
		assertEquals("수정", faDisposalHistService.selectFaDisposalHist(vo).getBuyerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = faDisposalHistService.selectFaDisposalHistListTotCnt(searchVO);
		assertFalse(faDisposalHistService.selectFaDisposalHistList(searchVO).isEmpty());
		faDisposalHistService.deleteFaDisposalHist(vo);
		assertEquals(before - 1, faDisposalHistService.selectFaDisposalHistListTotCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		FaDisposalAprvVO vo = new FaDisposalAprvVO();
		vo.setDisposalNo("FD000002024001");
		vo.setAprvSeq("99");
		vo.setBuyerNm("매수자명 1");
		vo.setBookAmt("2500000");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("이서연");
		vo.setReqUserId("user01");
		vo.setReqDt("20220808");
		vo.setAprvDt("20220802140300");
		vo.setAprvStatCd("03");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		faDisposalAprvService.insertFaDisposalAprv(vo);
		vo.setBuyerNm("수정");
		faDisposalAprvService.updateFaDisposalAprv(vo);
		assertEquals("수정", faDisposalAprvService.selectFaDisposalAprv(vo).getBuyerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = faDisposalAprvService.selectFaDisposalAprvListTotCnt(searchVO);
		assertFalse(faDisposalAprvService.selectFaDisposalAprvList(searchVO).isEmpty());
		faDisposalAprvService.deleteFaDisposalAprv(vo);
		assertEquals(before - 1, faDisposalAprvService.selectFaDisposalAprvListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		FaDisposalDtlVO vo = new FaDisposalDtlVO();
		vo.setDisposalNo("FD000002024001");
		vo.setDtlSeq("99");
		vo.setBuyerNm("매수자명 1");
		vo.setBookAmt("100000");
		vo.setItemCd("IT00006102");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("05");
		vo.setItemQty("485");
		vo.setUnitAmt("300000");
		vo.setDtlAmt("2500000");
		vo.setMgmtNo("MG00007515");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		faDisposalDtlService.insertFaDisposalDtl(vo);
		vo.setBuyerNm("수정");
		faDisposalDtlService.updateFaDisposalDtl(vo);
		assertEquals("수정", faDisposalDtlService.selectFaDisposalDtl(vo).getBuyerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = faDisposalDtlService.selectFaDisposalDtlListTotCnt(searchVO);
		assertFalse(faDisposalDtlService.selectFaDisposalDtlList(searchVO).isEmpty());
		faDisposalDtlService.deleteFaDisposalDtl(vo);
		assertEquals(before - 1, faDisposalDtlService.selectFaDisposalDtlListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		FaDisposalAtchVO vo = new FaDisposalAtchVO();
		vo.setDisposalNo("FD000002024001");
		vo.setAtchSeq("99");
		vo.setBuyerNm("매수자명 1");
		vo.setBookAmt("2500000");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00008742");
		vo.setFileSize("16");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20221101");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		faDisposalAtchService.insertFaDisposalAtch(vo);
		vo.setBuyerNm("수정");
		faDisposalAtchService.updateFaDisposalAtch(vo);
		assertEquals("수정", faDisposalAtchService.selectFaDisposalAtch(vo).getBuyerNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = faDisposalAtchService.selectFaDisposalAtchListTotCnt(searchVO);
		assertFalse(faDisposalAtchService.selectFaDisposalAtchList(searchVO).isEmpty());
		faDisposalAtchService.deleteFaDisposalAtch(vo);
		assertEquals(before - 1, faDisposalAtchService.selectFaDisposalAtchListTotCnt(searchVO));
	}
}
