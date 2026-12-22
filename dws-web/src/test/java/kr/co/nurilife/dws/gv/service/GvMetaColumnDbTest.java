package kr.co.nurilife.dws.gv.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.batch.GvMetaColumnBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 컬럼메타 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class GvMetaColumnDbTest extends DbTestBase {

	@Resource(name = "gvMetaColumnService")
	private GvMetaColumnService gvMetaColumnService;

	@Resource(name = "gvMetaColumnProcService")
	private GvMetaColumnProcService gvMetaColumnProcService;

	@Resource(name = "gvMetaColumnBatchJob")
	private GvMetaColumnBatchJob gvMetaColumnBatchJob;

	@Resource(name = "gvMetaColumnHistService")
	private GvMetaColumnHistService gvMetaColumnHistService;

	@Resource(name = "gvMetaColumnAprvService")
	private GvMetaColumnAprvService gvMetaColumnAprvService;

	@Resource(name = "gvMetaColumnCrctService")
	private GvMetaColumnCrctService gvMetaColumnCrctService;

	@Resource(name = "gvMetaColumnAtchService")
	private GvMetaColumnAtchService gvMetaColumnAtchService;

	private static final String NO = "TGMC0000202400";

	private GvMetaColumnVO sample() {
		GvMetaColumnVO vo = new GvMetaColumnVO();
		vo.setTableNm("테이블명 1");
		vo.setColumnNm("컬럼명 1");
		vo.setColumnKorNm("컬럼한글명 1");
		vo.setDataTypeCd("05");
		vo.setDataLen("5");
		vo.setRegistDt("20231227");
		vo.setPersonalYn("N");
		vo.setEncryptYn("Y");
		vo.setDomainNm("도메인명 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setMetaNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		gvMetaColumnService.registGvMetaColumn(sample());
		gvMetaColumnProcService.extract(NO, user("user01"), "정상 처리");
		gvMetaColumnProcService.cleanse(NO, user("user01"), "정상 처리");
		gvMetaColumnProcService.load(NO, user("user01"), "정상 처리");
		gvMetaColumnProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", gvMetaColumnService.retrieveGvMetaColumn(sample()).getStatCd());
		assertEquals(4, gvMetaColumnProcService.retrieveHistory(NO).size());
		try {
			gvMetaColumnProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		GvMetaColumnVO vo = sample();
		vo.setStatCd("05");
		gvMetaColumnService.registGvMetaColumn(vo);
		assertEquals("01", gvMetaColumnService.retrieveGvMetaColumn(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		gvMetaColumnService.registGvMetaColumn(sample());
		gvMetaColumnService.modifyGvMetaColumn(sample());
		gvMetaColumnProcService.extract(NO, user("user01"), "정상 처리");
		try {
			gvMetaColumnService.modifyGvMetaColumn(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			gvMetaColumnService.removeGvMetaColumn(sample());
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
		assertEquals(10, gvMetaColumnService.retrieveGvMetaColumnList(searchVO).size());
		assertTrue(gvMetaColumnService.retrieveGvMetaColumnListCnt(searchVO) >= 15);
		assertFalse(gvMetaColumnProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(gvMetaColumnProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		gvMetaColumnService.registGvMetaColumn(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = gvMetaColumnBatchJob.exportFile("20231227", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = gvMetaColumnBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		gvMetaColumnService.registGvMetaColumn(sample());
		gvMetaColumnProcService.correct(NO, "테이블명 1", "오기 정정", user("user01"));
		try {
			gvMetaColumnProcService.correct(NO, "테이블명 1", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		gvMetaColumnService.registGvMetaColumn(sample());
		gvMetaColumnProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			gvMetaColumnProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		gvMetaColumnProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		GvMetaColumnHistVO vo = new GvMetaColumnHistVO();
		vo.setMetaNo("GMC00002024001");
		vo.setHistSeq("99");
		vo.setTableNm("테이블명 1");
		vo.setRegistDt("20231015");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("05");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20231010135500");
		vo.setChgIp("10.20.15.169");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		gvMetaColumnHistService.registGvMetaColumnHist(vo);
		vo.setTableNm("수정");
		gvMetaColumnHistService.modifyGvMetaColumnHist(vo);
		assertEquals("수정", gvMetaColumnHistService.retrieveGvMetaColumnHist(vo).getTableNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = gvMetaColumnHistService.retrieveGvMetaColumnHistListCnt(searchVO);
		assertFalse(gvMetaColumnHistService.retrieveGvMetaColumnHistList(searchVO).isEmpty());
		gvMetaColumnHistService.removeGvMetaColumnHist(vo);
		assertEquals(before - 1, gvMetaColumnHistService.retrieveGvMetaColumnHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		GvMetaColumnAprvVO vo = new GvMetaColumnAprvVO();
		vo.setMetaNo("GMC00002024001");
		vo.setAprvSeq("99");
		vo.setTableNm("테이블명 1");
		vo.setRegistDt("20220202");
		vo.setAprvStepCd("03");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20220219");
		vo.setAprvDt("20220209175300");
		vo.setAprvStatCd("03");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		gvMetaColumnAprvService.registGvMetaColumnAprv(vo);
		vo.setTableNm("수정");
		gvMetaColumnAprvService.modifyGvMetaColumnAprv(vo);
		assertEquals("수정", gvMetaColumnAprvService.retrieveGvMetaColumnAprv(vo).getTableNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = gvMetaColumnAprvService.retrieveGvMetaColumnAprvListCnt(searchVO);
		assertFalse(gvMetaColumnAprvService.retrieveGvMetaColumnAprvList(searchVO).isEmpty());
		gvMetaColumnAprvService.removeGvMetaColumnAprv(vo);
		assertEquals(before - 1, gvMetaColumnAprvService.retrieveGvMetaColumnAprvListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		GvMetaColumnCrctVO vo = new GvMetaColumnCrctVO();
		vo.setMetaNo("GMC00002024001");
		vo.setCrctSeq("99");
		vo.setTableNm("테이블명 1");
		vo.setRegistDt("20220419");
		vo.setCrctTypeCd("01");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("500000");
		vo.setAftCrctAmt("100000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20220416");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		gvMetaColumnCrctService.registGvMetaColumnCrct(vo);
		vo.setTableNm("수정");
		gvMetaColumnCrctService.modifyGvMetaColumnCrct(vo);
		assertEquals("수정", gvMetaColumnCrctService.retrieveGvMetaColumnCrct(vo).getTableNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = gvMetaColumnCrctService.retrieveGvMetaColumnCrctListCnt(searchVO);
		assertFalse(gvMetaColumnCrctService.retrieveGvMetaColumnCrctList(searchVO).isEmpty());
		gvMetaColumnCrctService.removeGvMetaColumnCrct(vo);
		assertEquals(before - 1, gvMetaColumnCrctService.retrieveGvMetaColumnCrctListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		GvMetaColumnAtchVO vo = new GvMetaColumnAtchVO();
		vo.setMetaNo("GMC00002024001");
		vo.setAtchSeq("99");
		vo.setTableNm("테이블명 1");
		vo.setRegistDt("20240911");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00001145");
		vo.setFileSize("21");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20240915");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		gvMetaColumnAtchService.registGvMetaColumnAtch(vo);
		vo.setTableNm("수정");
		gvMetaColumnAtchService.modifyGvMetaColumnAtch(vo);
		assertEquals("수정", gvMetaColumnAtchService.retrieveGvMetaColumnAtch(vo).getTableNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = gvMetaColumnAtchService.retrieveGvMetaColumnAtchListCnt(searchVO);
		assertFalse(gvMetaColumnAtchService.retrieveGvMetaColumnAtchList(searchVO).isEmpty());
		gvMetaColumnAtchService.removeGvMetaColumnAtch(vo);
		assertEquals(before - 1, gvMetaColumnAtchService.retrieveGvMetaColumnAtchListCnt(searchVO));
	}
}
