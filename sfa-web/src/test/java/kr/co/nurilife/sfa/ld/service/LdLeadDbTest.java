package kr.co.nurilife.sfa.ld.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.batch.LdLeadBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 가망고객 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class LdLeadDbTest extends DbTestBase {

	@Resource(name = "ldLeadService")
	private LdLeadService ldLeadService;

	@Resource(name = "ldLeadProcService")
	private LdLeadProcService ldLeadProcService;

	@Resource(name = "ldLeadBatchJob")
	private LdLeadBatchJob ldLeadBatchJob;

	@Resource(name = "ldLeadHistService")
	private LdLeadHistService ldLeadHistService;

	@Resource(name = "ldLeadDtlService")
	private LdLeadDtlService ldLeadDtlService;

	@Resource(name = "ldLeadTrgtService")
	private LdLeadTrgtService ldLeadTrgtService;

	@Resource(name = "ldLeadNotiService")
	private LdLeadNotiService ldLeadNotiService;

	private static final String NO = "TLL00000202400";

	private LdLeadVO sample() {
		LdLeadVO vo = new LdLeadVO();
		vo.setLeadNm("박도윤");
		vo.setMobileNo("010-4828-3777");
		vo.setBirthDt("20231108");
		vo.setSexCd("4");
		vo.setSourceCd("05");
		vo.setInterestProdCd("IN744");
		vo.setExpectPremAmt("500000");
		vo.setAgentCd("AG003292");
		vo.setAgreeYn("Y");
		vo.setAgreeExpireDt("20231124");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setLeadNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		ldLeadService.registLdLead(sample());
		ldLeadProcService.assign(NO, user("user01"), "정상 처리");
		ldLeadProcService.start(NO, user("user01"), "정상 처리");
		ldLeadProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", ldLeadService.retrieveLdLead(sample()).getStatCd());
		assertEquals(3, ldLeadProcService.retrieveHistory(NO).size());
		try {
			ldLeadProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		LdLeadVO vo = sample();
		vo.setStatCd("04");
		ldLeadService.registLdLead(vo);
		assertEquals("01", ldLeadService.retrieveLdLead(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		ldLeadService.registLdLead(sample());
		ldLeadService.modifyLdLead(sample());
		ldLeadProcService.assign(NO, user("user01"), "정상 처리");
		try {
			ldLeadService.modifyLdLead(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			ldLeadService.removeLdLead(sample());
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
		assertEquals(10, ldLeadService.retrieveLdLeadList(searchVO).size());
		assertTrue(ldLeadService.retrieveLdLeadListCnt(searchVO) >= 15);
		assertFalse(ldLeadProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(ldLeadProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		ldLeadService.registLdLead(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = ldLeadBatchJob.exportFile("20231108", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = ldLeadBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		ldLeadService.registLdLead(sample());
		BatchResult result = ldLeadBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", ldLeadService.retrieveLdLead(sample()).getStatCd());
		assertEquals(result.getFailCnt(), ldLeadProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		LdLeadHistVO vo = new LdLeadHistVO();
		vo.setLeadNo("LL000002024001");
		vo.setHistSeq("99");
		vo.setLeadNm("이서연");
		vo.setExpectPremAmt("3000000");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("04");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20241008090600");
		vo.setChgIp("10.20.3.211");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldLeadHistService.registLdLeadHist(vo);
		vo.setLeadNm("수정");
		ldLeadHistService.modifyLdLeadHist(vo);
		assertEquals("수정", ldLeadHistService.retrieveLdLeadHist(vo).getLeadNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldLeadHistService.retrieveLdLeadHistListCnt(searchVO);
		assertFalse(ldLeadHistService.retrieveLdLeadHistList(searchVO).isEmpty());
		ldLeadHistService.removeLdLeadHist(vo);
		assertEquals(before - 1, ldLeadHistService.retrieveLdLeadHistListCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		LdLeadDtlVO vo = new LdLeadDtlVO();
		vo.setLeadNo("LL000002024001");
		vo.setDtlSeq("99");
		vo.setLeadNm("이서연");
		vo.setExpectPremAmt("300000");
		vo.setItemCd("IT00008646");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("03");
		vo.setItemQty("376");
		vo.setUnitAmt("2500000");
		vo.setDtlAmt("300000");
		vo.setMgmtNo("MG00000042");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldLeadDtlService.registLdLeadDtl(vo);
		vo.setLeadNm("수정");
		ldLeadDtlService.modifyLdLeadDtl(vo);
		assertEquals("수정", ldLeadDtlService.retrieveLdLeadDtl(vo).getLeadNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldLeadDtlService.retrieveLdLeadDtlListCnt(searchVO);
		assertFalse(ldLeadDtlService.retrieveLdLeadDtlList(searchVO).isEmpty());
		ldLeadDtlService.removeLdLeadDtl(vo);
		assertEquals(before - 1, ldLeadDtlService.retrieveLdLeadDtlListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		LdLeadTrgtVO vo = new LdLeadTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("01");
		vo.setTrgtNo("TR00001137");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("3000000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20240722");
		vo.setProcResultCd("03");
		vo.setRetryCnt("403");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldLeadTrgtService.registLdLeadTrgt(vo);
		vo.setTrgtNo("수정");
		ldLeadTrgtService.modifyLdLeadTrgt(vo);
		assertEquals("수정", ldLeadTrgtService.retrieveLdLeadTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldLeadTrgtService.retrieveLdLeadTrgtListCnt(searchVO);
		assertFalse(ldLeadTrgtService.retrieveLdLeadTrgtList(searchVO).isEmpty());
		ldLeadTrgtService.removeLdLeadTrgt(vo);
		assertEquals(before - 1, ldLeadTrgtService.retrieveLdLeadTrgtListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		LdLeadNotiVO vo = new LdLeadNotiVO();
		vo.setLeadNo("LL000002024001");
		vo.setNotiSeq("99");
		vo.setLeadNm("최지우");
		vo.setExpectPremAmt("3000000");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("04");
		vo.setRecvUserId("user01");
		vo.setRecvNm("박도윤");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20220926133500");
		vo.setReadYn("Y");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		ldLeadNotiService.registLdLeadNoti(vo);
		vo.setLeadNm("수정");
		ldLeadNotiService.modifyLdLeadNoti(vo);
		assertEquals("수정", ldLeadNotiService.retrieveLdLeadNoti(vo).getLeadNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = ldLeadNotiService.retrieveLdLeadNotiListCnt(searchVO);
		assertFalse(ldLeadNotiService.retrieveLdLeadNotiList(searchVO).isEmpty());
		ldLeadNotiService.removeLdLeadNoti(vo);
		assertEquals(before - 1, ldLeadNotiService.retrieveLdLeadNotiListCnt(searchVO));
	}
}
