package kr.co.nurilife.ccs.ct.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.batch.CtConsultBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.ccs.DbTestBase;

import org.junit.Test;

/** 상담이력 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CtConsultDbTest extends DbTestBase {

	@Resource(name = "ctConsultService")
	private CtConsultService ctConsultService;

	@Resource(name = "ctConsultProcService")
	private CtConsultProcService ctConsultProcService;

	@Resource(name = "ctConsultBatchJob")
	private CtConsultBatchJob ctConsultBatchJob;

	@Resource(name = "ctConsultHistService")
	private CtConsultHistService ctConsultHistService;

	@Resource(name = "ctConsultDtlService")
	private CtConsultDtlService ctConsultDtlService;

	@Resource(name = "ctConsultAtchService")
	private CtConsultAtchService ctConsultAtchService;

	@Resource(name = "ctConsultNotiService")
	private CtConsultNotiService ctConsultNotiService;

	private static final String NO = "TCC00000202400";

	private CtConsultVO sample() {
		CtConsultVO vo = new CtConsultVO();
		vo.setConsultDt("20221201");
		vo.setCustNo("CU00004540");
		vo.setCustNm("김민준");
		vo.setContNo("CO00006616");
		vo.setConsultTypeCd("04");
		vo.setConsultCn("상담내용 1");
		vo.setAgentId("user01");
		vo.setReContactDt("20221209");
		vo.setAuthYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setConsultNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ctConsultService.insertCtConsult(sample());
		ctConsultProcService.allocate(NO, user("user01"), "정상 처리");
		ctConsultProcService.begin(NO, user("user01"), "정상 처리");
		ctConsultProcService.finish(NO, user("user01"), "정상 처리");
		assertEquals("04", ctConsultService.selectCtConsult(sample()).getStatCd());
		assertEquals(3, ctConsultProcService.retrieveHistory(NO).size());
		try {
			ctConsultProcService.finish(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CtConsultVO vo = sample();
		vo.setStatCd("04");
		ctConsultService.insertCtConsult(vo);
		assertEquals("01", ctConsultService.selectCtConsult(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ctConsultService.insertCtConsult(sample());
		ctConsultService.updateCtConsult(sample());
		ctConsultProcService.allocate(NO, user("user01"), "정상 처리");
		try {
			ctConsultService.updateCtConsult(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ctConsultService.deleteCtConsult(sample());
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
		assertEquals(10, ctConsultService.selectCtConsultList(searchVO).size());
		assertTrue(ctConsultService.selectCtConsultListTotCnt(searchVO) >= 15);
		assertFalse(ctConsultProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ctConsultProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ctConsultService.insertCtConsult(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ctConsultBatchJob.exportFile("20221201", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ctConsultBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CtConsultHistVO vo = new CtConsultHistVO();
		vo.setConsultNo("CC000002024001");
		vo.setHistSeq("99");
		vo.setCustNm("최지우");
		vo.setConsultDt("20241012");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("05");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20241010173900");
		vo.setChgIp("10.20.29.163");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctConsultHistService.insertCtConsultHist(vo);
		vo.setCustNm("수정");
		ctConsultHistService.updateCtConsultHist(vo);
		assertEquals("수정", ctConsultHistService.selectCtConsultHist(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctConsultHistService.selectCtConsultHistListTotCnt(searchVO);
		assertFalse(ctConsultHistService.selectCtConsultHistList(searchVO).isEmpty());
		ctConsultHistService.deleteCtConsultHist(vo);
		assertEquals(before - 1, ctConsultHistService.selectCtConsultHistListTotCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		CtConsultDtlVO vo = new CtConsultDtlVO();
		vo.setConsultNo("CC000002024001");
		vo.setDtlSeq("99");
		vo.setCustNm("이서연");
		vo.setConsultDt("20241006");
		vo.setItemCd("IT00000339");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("05");
		vo.setItemQty("388");
		vo.setUnitAmt("500000");
		vo.setDtlAmt("1000000");
		vo.setMgmtNo("MG00005710");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctConsultDtlService.insertCtConsultDtl(vo);
		vo.setCustNm("수정");
		ctConsultDtlService.updateCtConsultDtl(vo);
		assertEquals("수정", ctConsultDtlService.selectCtConsultDtl(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctConsultDtlService.selectCtConsultDtlListTotCnt(searchVO);
		assertFalse(ctConsultDtlService.selectCtConsultDtlList(searchVO).isEmpty());
		ctConsultDtlService.deleteCtConsultDtl(vo);
		assertEquals(before - 1, ctConsultDtlService.selectCtConsultDtlListTotCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		CtConsultAtchVO vo = new CtConsultAtchVO();
		vo.setConsultNo("CC000002024001");
		vo.setAtchSeq("99");
		vo.setCustNm("최지우");
		vo.setConsultDt("20220509");
		vo.setAtchTypeCd("03");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00001872");
		vo.setFileSize("6");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220519");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctConsultAtchService.insertCtConsultAtch(vo);
		vo.setCustNm("수정");
		ctConsultAtchService.updateCtConsultAtch(vo);
		assertEquals("수정", ctConsultAtchService.selectCtConsultAtch(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctConsultAtchService.selectCtConsultAtchListTotCnt(searchVO);
		assertFalse(ctConsultAtchService.selectCtConsultAtchList(searchVO).isEmpty());
		ctConsultAtchService.deleteCtConsultAtch(vo);
		assertEquals(before - 1, ctConsultAtchService.selectCtConsultAtchListTotCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		CtConsultNotiVO vo = new CtConsultNotiVO();
		vo.setConsultNo("CC000002024001");
		vo.setNotiSeq("99");
		vo.setCustNm("이서연");
		vo.setConsultDt("20231124");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("02");
		vo.setRecvUserId("user01");
		vo.setRecvNm("박도윤");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20231103134000");
		vo.setReadYn("Y");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ctConsultNotiService.insertCtConsultNoti(vo);
		vo.setCustNm("수정");
		ctConsultNotiService.updateCtConsultNoti(vo);
		assertEquals("수정", ctConsultNotiService.selectCtConsultNoti(vo).getCustNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ctConsultNotiService.selectCtConsultNotiListTotCnt(searchVO);
		assertFalse(ctConsultNotiService.selectCtConsultNotiList(searchVO).isEmpty());
		ctConsultNotiService.deleteCtConsultNoti(vo);
		assertEquals(before - 1, ctConsultNotiService.selectCtConsultNotiListTotCnt(searchVO));
	}
}
