package kr.co.nurilife.dws.dm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.batch.DmDimOrgBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 조직차원 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class DmDimOrgDbTest extends DbTestBase {

	@Resource(name = "dmDimOrgService")
	private DmDimOrgService dmDimOrgService;

	@Resource(name = "dmDimOrgProcService")
	private DmDimOrgProcService dmDimOrgProcService;

	@Resource(name = "dmDimOrgBatchJob")
	private DmDimOrgBatchJob dmDimOrgBatchJob;

	@Resource(name = "dmDimOrgHistService")
	private DmDimOrgHistService dmDimOrgHistService;

	@Resource(name = "dmDimOrgCrctService")
	private DmDimOrgCrctService dmDimOrgCrctService;

	@Resource(name = "dmDimOrgReconService")
	private DmDimOrgReconService dmDimOrgReconService;

	@Resource(name = "dmDimOrgMonClsService")
	private DmDimOrgMonClsService dmDimOrgMonClsService;

	private static final String NO = "TDDO0000202400";

	private DmDimOrgVO sample() {
		DmDimOrgVO vo = new DmDimOrgVO();
		vo.setOrgCd("OR2917");
		vo.setOrgNm("조직명 1");
		vo.setUpperOrgCd("UP5201");
		vo.setOrgLevel("1");
		vo.setOrgTypeCd("04");
		vo.setValidStartDt("20240102");
		vo.setValidEndDt("20240114");
		vo.setHeadCnt("383");
		vo.setCloseYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setOrgKey(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		dmDimOrgService.registDmDimOrg(sample());
		dmDimOrgProcService.extract(NO, user("user01"), "정상 처리");
		dmDimOrgProcService.cleanse(NO, user("user01"), "정상 처리");
		dmDimOrgProcService.load(NO, user("user01"), "정상 처리");
		dmDimOrgProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", dmDimOrgService.retrieveDmDimOrg(sample()).getStatCd());
		assertEquals(4, dmDimOrgProcService.retrieveHistory(NO).size());
		try {
			dmDimOrgProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		DmDimOrgVO vo = sample();
		vo.setStatCd("05");
		dmDimOrgService.registDmDimOrg(vo);
		assertEquals("01", dmDimOrgService.retrieveDmDimOrg(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		dmDimOrgService.registDmDimOrg(sample());
		dmDimOrgService.modifyDmDimOrg(sample());
		dmDimOrgProcService.extract(NO, user("user01"), "정상 처리");
		try {
			dmDimOrgService.modifyDmDimOrg(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			dmDimOrgService.removeDmDimOrg(sample());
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
		assertEquals(10, dmDimOrgService.retrieveDmDimOrgList(searchVO).size());
		assertTrue(dmDimOrgService.retrieveDmDimOrgListCnt(searchVO) >= 15);
		assertFalse(dmDimOrgProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(dmDimOrgProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		dmDimOrgService.registDmDimOrg(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = dmDimOrgBatchJob.exportFile("20240102", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = dmDimOrgBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 월마감과_해제() throws Exception {
		dmDimOrgService.registDmDimOrg(sample());
		int rows = dmDimOrgProcService.closeMonth("202401", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(dmDimOrgProcService.closeMonth(DtUtil.addYm("202401", 1), user("user01")) >= rows);
		try {
			dmDimOrgProcService.reopenMonth("202401", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		dmDimOrgProcService.reopenMonth(DtUtil.addYm("202401", 1), user("user01"));
		dmDimOrgProcService.reopenMonth("202401", user("user01"));
		assertEquals(rows, dmDimOrgProcService.closeMonth("202401", user("user01")));
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		dmDimOrgService.registDmDimOrg(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		dmDimOrgBatchJob.exportFile("20240102", out);
		assertEquals(0, dmDimOrgBatchJob.reconcileFile("20240102", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(dmDimOrgProcService.reconcile("20240102", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		dmDimOrgService.registDmDimOrg(sample());
		dmDimOrgProcService.correct(NO, "조직명 1", "오기 정정", user("user01"));
		try {
			dmDimOrgProcService.correct(NO, "조직명 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		DmDimOrgHistVO vo = new DmDimOrgHistVO();
		vo.setOrgKey("DDO00002024001");
		vo.setHistSeq("99");
		vo.setOrgNm("조직명 1");
		vo.setValidStartDt("20231026");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("05");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20231005105900");
		vo.setChgIp("10.20.25.229");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimOrgHistService.registDmDimOrgHist(vo);
		vo.setOrgNm("수정");
		dmDimOrgHistService.modifyDmDimOrgHist(vo);
		assertEquals("수정", dmDimOrgHistService.retrieveDmDimOrgHist(vo).getOrgNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimOrgHistService.retrieveDmDimOrgHistListCnt(searchVO);
		assertFalse(dmDimOrgHistService.retrieveDmDimOrgHistList(searchVO).isEmpty());
		dmDimOrgHistService.removeDmDimOrgHist(vo);
		assertEquals(before - 1, dmDimOrgHistService.retrieveDmDimOrgHistListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		DmDimOrgCrctVO vo = new DmDimOrgCrctVO();
		vo.setOrgKey("DDO00002024001");
		vo.setCrctSeq("99");
		vo.setOrgNm("조직명 1");
		vo.setValidStartDt("20240901");
		vo.setCrctTypeCd("03");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("500000");
		vo.setAftCrctAmt("300000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20240912");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimOrgCrctService.registDmDimOrgCrct(vo);
		vo.setOrgNm("수정");
		dmDimOrgCrctService.modifyDmDimOrgCrct(vo);
		assertEquals("수정", dmDimOrgCrctService.retrieveDmDimOrgCrct(vo).getOrgNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimOrgCrctService.retrieveDmDimOrgCrctListCnt(searchVO);
		assertFalse(dmDimOrgCrctService.retrieveDmDimOrgCrctList(searchVO).isEmpty());
		dmDimOrgCrctService.removeDmDimOrgCrct(vo);
		assertEquals(before - 1, dmDimOrgCrctService.retrieveDmDimOrgCrctListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		DmDimOrgReconVO vo = new DmDimOrgReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR7007");
		vo.setSrcCnt("171");
		vo.setSrcAmt("100000");
		vo.setTgtCnt("252");
		vo.setTgtAmt("300000");
		vo.setDiffCnt("89");
		vo.setDiffAmt("500000");
		vo.setReconStatCd("02");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimOrgReconService.registDmDimOrgRecon(vo);
		vo.setDiffReasonCn("수정");
		dmDimOrgReconService.modifyDmDimOrgRecon(vo);
		assertEquals("수정", dmDimOrgReconService.retrieveDmDimOrgRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimOrgReconService.retrieveDmDimOrgReconListCnt(searchVO);
		assertFalse(dmDimOrgReconService.retrieveDmDimOrgReconList(searchVO).isEmpty());
		dmDimOrgReconService.removeDmDimOrgRecon(vo);
		assertEquals(before - 1, dmDimOrgReconService.retrieveDmDimOrgReconListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		DmDimOrgMonClsVO vo = new DmDimOrgMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00006846");
		vo.setOrgTypeCd("03");
		vo.setOpenCnt("190");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("500000");
		vo.setDecAmt("500000");
		vo.setCloseCnt("123");
		vo.setCloseAmt("100000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20221205");
		vo.setCloseYn("N");
		vo.setReopenCnt("164");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dmDimOrgMonClsService.registDmDimOrgMonCls(vo);
		vo.setCloseUserId("수정");
		dmDimOrgMonClsService.modifyDmDimOrgMonCls(vo);
		assertEquals("수정", dmDimOrgMonClsService.retrieveDmDimOrgMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dmDimOrgMonClsService.retrieveDmDimOrgMonClsListCnt(searchVO);
		assertFalse(dmDimOrgMonClsService.retrieveDmDimOrgMonClsList(searchVO).isEmpty());
		dmDimOrgMonClsService.removeDmDimOrgMonCls(vo);
		assertEquals(before - 1, dmDimOrgMonClsService.retrieveDmDimOrgMonClsListCnt(searchVO));
	}
}
