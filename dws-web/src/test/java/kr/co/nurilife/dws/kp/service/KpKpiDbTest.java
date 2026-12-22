package kr.co.nurilife.dws.kp.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.batch.KpKpiBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 핵심지표 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class KpKpiDbTest extends DbTestBase {

	@Resource(name = "kpKpiService")
	private KpKpiService kpKpiService;

	@Resource(name = "kpKpiProcService")
	private KpKpiProcService kpKpiProcService;

	@Resource(name = "kpKpiBatchJob")
	private KpKpiBatchJob kpKpiBatchJob;

	@Resource(name = "kpKpiHistService")
	private KpKpiHistService kpKpiHistService;

	@Resource(name = "kpKpiAprvService")
	private KpKpiAprvService kpKpiAprvService;

	@Resource(name = "kpKpiMonClsService")
	private KpKpiMonClsService kpKpiMonClsService;

	@Resource(name = "kpKpiCrctService")
	private KpKpiCrctService kpKpiCrctService;

	private static final String NO = "TKK00000202400";

	private KpKpiVO sample() {
		KpKpiVO vo = new KpKpiVO();
		vo.setKpiNm("지표명 1");
		vo.setKpiGrpCd("05");
		vo.setFormulaCn("산식 1");
		vo.setUnitCd("03");
		vo.setTargetVal("1000000");
		vo.setActualVal("300000");
		vo.setWeightRate("23.3");
		vo.setBaseDt("20230817");
		vo.setHigherBetterYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setKpiNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		kpKpiService.registKpKpi(sample());
		kpKpiProcService.extract(NO, user("user01"), "정상 처리");
		kpKpiProcService.cleanse(NO, user("user01"), "정상 처리");
		kpKpiProcService.load(NO, user("user01"), "정상 처리");
		kpKpiProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", kpKpiService.retrieveKpKpi(sample()).getStatCd());
		assertEquals(4, kpKpiProcService.retrieveHistory(NO).size());
		try {
			kpKpiProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		KpKpiVO vo = sample();
		vo.setStatCd("05");
		kpKpiService.registKpKpi(vo);
		assertEquals("01", kpKpiService.retrieveKpKpi(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		kpKpiService.registKpKpi(sample());
		kpKpiService.modifyKpKpi(sample());
		kpKpiProcService.extract(NO, user("user01"), "정상 처리");
		try {
			kpKpiService.modifyKpKpi(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			kpKpiService.removeKpKpi(sample());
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
		assertEquals(10, kpKpiService.retrieveKpKpiList(searchVO).size());
		assertTrue(kpKpiService.retrieveKpKpiListCnt(searchVO) >= 15);
		assertFalse(kpKpiProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(kpKpiProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		kpKpiService.registKpKpi(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = kpKpiBatchJob.exportFile("20230817", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = kpKpiBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 월마감과_해제() throws Exception {
		kpKpiService.registKpKpi(sample());
		int rows = kpKpiProcService.closeMonth("202308", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(kpKpiProcService.closeMonth(DtUtil.addYm("202308", 1), user("user01")) >= rows);
		try {
			kpKpiProcService.reopenMonth("202308", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		kpKpiProcService.reopenMonth(DtUtil.addYm("202308", 1), user("user01"));
		kpKpiProcService.reopenMonth("202308", user("user01"));
		assertEquals(rows, kpKpiProcService.closeMonth("202308", user("user01")));
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		kpKpiService.registKpKpi(sample());
		kpKpiProcService.correct(NO, "지표명 1", "오기 정정", user("user01"));
		try {
			kpKpiProcService.correct(NO, "지표명 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		kpKpiService.registKpKpi(sample());
		kpKpiProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			kpKpiProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		kpKpiProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		KpKpiHistVO vo = new KpKpiHistVO();
		vo.setKpiNo("KK000002024001");
		vo.setHistSeq("99");
		vo.setKpiNm("지표명 1");
		vo.setBaseDt("20240618");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("02");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240618121800");
		vo.setChgIp("10.20.21.196");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpKpiHistService.registKpKpiHist(vo);
		vo.setKpiNm("수정");
		kpKpiHistService.modifyKpKpiHist(vo);
		assertEquals("수정", kpKpiHistService.retrieveKpKpiHist(vo).getKpiNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpKpiHistService.retrieveKpKpiHistListCnt(searchVO);
		assertFalse(kpKpiHistService.retrieveKpKpiHistList(searchVO).isEmpty());
		kpKpiHistService.removeKpKpiHist(vo);
		assertEquals(before - 1, kpKpiHistService.retrieveKpKpiHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		KpKpiAprvVO vo = new KpKpiAprvVO();
		vo.setKpiNo("KK000002024001");
		vo.setAprvSeq("99");
		vo.setKpiNm("지표명 1");
		vo.setBaseDt("20221212");
		vo.setAprvStepCd("01");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("박도윤");
		vo.setReqUserId("user01");
		vo.setReqDt("20221205");
		vo.setAprvDt("20221207105800");
		vo.setAprvStatCd("05");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpKpiAprvService.registKpKpiAprv(vo);
		vo.setKpiNm("수정");
		kpKpiAprvService.modifyKpKpiAprv(vo);
		assertEquals("수정", kpKpiAprvService.retrieveKpKpiAprv(vo).getKpiNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpKpiAprvService.retrieveKpKpiAprvListCnt(searchVO);
		assertFalse(kpKpiAprvService.retrieveKpKpiAprvList(searchVO).isEmpty());
		kpKpiAprvService.removeKpKpiAprv(vo);
		assertEquals(before - 1, kpKpiAprvService.retrieveKpKpiAprvListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		KpKpiMonClsVO vo = new KpKpiMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00000701");
		vo.setKpiGrpCd("04");
		vo.setOpenCnt("127");
		vo.setOpenAmt("2500000");
		vo.setIncAmt("3000000");
		vo.setDecAmt("2500000");
		vo.setCloseCnt("491");
		vo.setCloseAmt("100000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20230908");
		vo.setCloseYn("Y");
		vo.setReopenCnt("299");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpKpiMonClsService.registKpKpiMonCls(vo);
		vo.setCloseUserId("수정");
		kpKpiMonClsService.modifyKpKpiMonCls(vo);
		assertEquals("수정", kpKpiMonClsService.retrieveKpKpiMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpKpiMonClsService.retrieveKpKpiMonClsListCnt(searchVO);
		assertFalse(kpKpiMonClsService.retrieveKpKpiMonClsList(searchVO).isEmpty());
		kpKpiMonClsService.removeKpKpiMonCls(vo);
		assertEquals(before - 1, kpKpiMonClsService.retrieveKpKpiMonClsListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		KpKpiCrctVO vo = new KpKpiCrctVO();
		vo.setKpiNo("KK000002024001");
		vo.setCrctSeq("99");
		vo.setKpiNm("지표명 1");
		vo.setBaseDt("20220713");
		vo.setCrctTypeCd("03");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("3000000");
		vo.setAftCrctAmt("1000000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220713");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpKpiCrctService.registKpKpiCrct(vo);
		vo.setKpiNm("수정");
		kpKpiCrctService.modifyKpKpiCrct(vo);
		assertEquals("수정", kpKpiCrctService.retrieveKpKpiCrct(vo).getKpiNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpKpiCrctService.retrieveKpKpiCrctListCnt(searchVO);
		assertFalse(kpKpiCrctService.retrieveKpKpiCrctList(searchVO).isEmpty());
		kpKpiCrctService.removeKpKpiCrct(vo);
		assertEquals(before - 1, kpKpiCrctService.retrieveKpKpiCrctListCnt(searchVO));
	}
}
