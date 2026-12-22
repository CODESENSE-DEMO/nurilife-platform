package kr.co.nurilife.sfa.rm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.batch.RmContTransferBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 계약이관 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RmContTransferDbTest extends DbTestBase {

	@Resource(name = "rmContTransferService")
	private RmContTransferService rmContTransferService;

	@Resource(name = "rmContTransferProcService")
	private RmContTransferProcService rmContTransferProcService;

	@Resource(name = "rmContTransferBatchJob")
	private RmContTransferBatchJob rmContTransferBatchJob;

	@Resource(name = "rmContTransferHistService")
	private RmContTransferHistService rmContTransferHistService;

	@Resource(name = "rmContTransferTrgtService")
	private RmContTransferTrgtService rmContTransferTrgtService;

	@Resource(name = "rmContTransferErrService")
	private RmContTransferErrService rmContTransferErrService;

	@Resource(name = "rmContTransferDtlService")
	private RmContTransferDtlService rmContTransferDtlService;

	private static final String NO = "TRCT0000202400";

	private RmContTransferVO sample() {
		RmContTransferVO vo = new RmContTransferVO();
		vo.setFromAgentCd("FR005894");
		vo.setToAgentCd("TO009536");
		vo.setTransferDt("20220324");
		vo.setReasonCd("05");
		vo.setContCnt("168");
		vo.setPremAmt("500000");
		vo.setCustAgreeYn("Y");
		vo.setNoticeDt("20220321");
		vo.setTransferNm("이관명 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setContTransferNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rmContTransferService.registRmContTransfer(sample());
		rmContTransferProcService.assign(NO, user("user01"), "정상 처리");
		rmContTransferProcService.start(NO, user("user01"), "정상 처리");
		rmContTransferProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", rmContTransferService.retrieveRmContTransfer(sample()).getStatCd());
		assertEquals(3, rmContTransferProcService.retrieveHistory(NO).size());
		try {
			rmContTransferProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RmContTransferVO vo = sample();
		vo.setStatCd("04");
		rmContTransferService.registRmContTransfer(vo);
		assertEquals("01", rmContTransferService.retrieveRmContTransfer(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rmContTransferService.registRmContTransfer(sample());
		rmContTransferService.modifyRmContTransfer(sample());
		rmContTransferProcService.assign(NO, user("user01"), "정상 처리");
		try {
			rmContTransferService.modifyRmContTransfer(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rmContTransferService.removeRmContTransfer(sample());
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
		assertEquals(10, rmContTransferService.retrieveRmContTransferList(searchVO).size());
		assertTrue(rmContTransferService.retrieveRmContTransferListCnt(searchVO) >= 15);
		assertFalse(rmContTransferProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rmContTransferProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rmContTransferService.registRmContTransfer(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rmContTransferBatchJob.exportFile("20220324", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rmContTransferBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		rmContTransferService.registRmContTransfer(sample());
		BatchResult result = rmContTransferBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", rmContTransferService.retrieveRmContTransfer(sample()).getStatCd());
		assertEquals(result.getFailCnt(), rmContTransferProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RmContTransferHistVO vo = new RmContTransferHistVO();
		vo.setContTransferNo("RCT00002024001");
		vo.setHistSeq("99");
		vo.setTransferNm("이관명 1");
		vo.setPremAmt("2500000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("03");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230221095700");
		vo.setChgIp("10.20.7.208");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmContTransferHistService.registRmContTransferHist(vo);
		vo.setTransferNm("수정");
		rmContTransferHistService.modifyRmContTransferHist(vo);
		assertEquals("수정", rmContTransferHistService.retrieveRmContTransferHist(vo).getTransferNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmContTransferHistService.retrieveRmContTransferHistListCnt(searchVO);
		assertFalse(rmContTransferHistService.retrieveRmContTransferHistList(searchVO).isEmpty());
		rmContTransferHistService.removeRmContTransferHist(vo);
		assertEquals(before - 1, rmContTransferHistService.retrieveRmContTransferHistListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		RmContTransferTrgtVO vo = new RmContTransferTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("01");
		vo.setTrgtNo("TR00001716");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("300000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20230525");
		vo.setProcResultCd("01");
		vo.setRetryCnt("212");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmContTransferTrgtService.registRmContTransferTrgt(vo);
		vo.setTrgtNo("수정");
		rmContTransferTrgtService.modifyRmContTransferTrgt(vo);
		assertEquals("수정", rmContTransferTrgtService.retrieveRmContTransferTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmContTransferTrgtService.retrieveRmContTransferTrgtListCnt(searchVO);
		assertFalse(rmContTransferTrgtService.retrieveRmContTransferTrgtList(searchVO).isEmpty());
		rmContTransferTrgtService.removeRmContTransferTrgt(vo);
		assertEquals(before - 1, rmContTransferTrgtService.retrieveRmContTransferTrgtListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		RmContTransferErrVO vo = new RmContTransferErrVO();
		vo.setContTransferNo("RCT00002024001");
		vo.setErrSeq("99");
		vo.setTransferNm("이관명 1");
		vo.setPremAmt("100000");
		vo.setErrCd("ER00002948");
		vo.setErrStepCd("02");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230414090100");
		vo.setRetryCnt("318");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230412");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmContTransferErrService.registRmContTransferErr(vo);
		vo.setTransferNm("수정");
		rmContTransferErrService.modifyRmContTransferErr(vo);
		assertEquals("수정", rmContTransferErrService.retrieveRmContTransferErr(vo).getTransferNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmContTransferErrService.retrieveRmContTransferErrListCnt(searchVO);
		assertFalse(rmContTransferErrService.retrieveRmContTransferErrList(searchVO).isEmpty());
		rmContTransferErrService.removeRmContTransferErr(vo);
		assertEquals(before - 1, rmContTransferErrService.retrieveRmContTransferErrListCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		RmContTransferDtlVO vo = new RmContTransferDtlVO();
		vo.setContTransferNo("RCT00002024001");
		vo.setDtlSeq("99");
		vo.setTransferNm("이관명 1");
		vo.setPremAmt("2500000");
		vo.setItemCd("IT00007546");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("02");
		vo.setItemQty("168");
		vo.setUnitAmt("100000");
		vo.setDtlAmt("500000");
		vo.setMgmtNo("MG00002761");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rmContTransferDtlService.registRmContTransferDtl(vo);
		vo.setTransferNm("수정");
		rmContTransferDtlService.modifyRmContTransferDtl(vo);
		assertEquals("수정", rmContTransferDtlService.retrieveRmContTransferDtl(vo).getTransferNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rmContTransferDtlService.retrieveRmContTransferDtlListCnt(searchVO);
		assertFalse(rmContTransferDtlService.retrieveRmContTransferDtlList(searchVO).isEmpty());
		rmContTransferDtlService.removeRmContTransferDtl(vo);
		assertEquals(before - 1, rmContTransferDtlService.retrieveRmContTransferDtlListCnt(searchVO));
	}
}
