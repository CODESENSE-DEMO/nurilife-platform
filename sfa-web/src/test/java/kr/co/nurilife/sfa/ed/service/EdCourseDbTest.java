package kr.co.nurilife.sfa.ed.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.batch.EdCourseBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 교육과정 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class EdCourseDbTest extends DbTestBase {

	@Resource(name = "edCourseService")
	private EdCourseService edCourseService;

	@Resource(name = "edCourseProcService")
	private EdCourseProcService edCourseProcService;

	@Resource(name = "edCourseBatchJob")
	private EdCourseBatchJob edCourseBatchJob;

	@Resource(name = "edCourseHistService")
	private EdCourseHistService edCourseHistService;

	@Resource(name = "edCourseDtlService")
	private EdCourseDtlService edCourseDtlService;

	@Resource(name = "edCourseAtchService")
	private EdCourseAtchService edCourseAtchService;

	@Resource(name = "edCourseTrgtService")
	private EdCourseTrgtService edCourseTrgtService;

	private static final String NO = "TEC00000202400";

	private EdCourseVO sample() {
		EdCourseVO vo = new EdCourseVO();
		vo.setCourseNm("과정명 1");
		vo.setCourseTypeCd("05");
		vo.setStartDt("20220610");
		vo.setEndDt("20220627");
		vo.setEduHour("12");
		vo.setCapacityCnt("461");
		vo.setApplyCnt("364");
		vo.setLecturerNm("김민준");
		vo.setCostAmt("1000000");
		vo.setLegalYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setCourseNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		edCourseService.registEdCourse(sample());
		edCourseProcService.assign(NO, user("user01"), "정상 처리");
		edCourseProcService.start(NO, user("user01"), "정상 처리");
		edCourseProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", edCourseService.retrieveEdCourse(sample()).getStatCd());
		assertEquals(3, edCourseProcService.retrieveHistory(NO).size());
		try {
			edCourseProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		EdCourseVO vo = sample();
		vo.setStatCd("04");
		edCourseService.registEdCourse(vo);
		assertEquals("01", edCourseService.retrieveEdCourse(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		edCourseService.registEdCourse(sample());
		edCourseService.modifyEdCourse(sample());
		edCourseProcService.assign(NO, user("user01"), "정상 처리");
		try {
			edCourseService.modifyEdCourse(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			edCourseService.removeEdCourse(sample());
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
		assertEquals(10, edCourseService.retrieveEdCourseList(searchVO).size());
		assertTrue(edCourseService.retrieveEdCourseListCnt(searchVO) >= 15);
		assertFalse(edCourseProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(edCourseProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		edCourseService.registEdCourse(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = edCourseBatchJob.exportFile("20220610", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = edCourseBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		edCourseService.registEdCourse(sample());
		BatchResult result = edCourseBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", edCourseService.retrieveEdCourse(sample()).getStatCd());
		assertEquals(result.getFailCnt(), edCourseProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		EdCourseHistVO vo = new EdCourseHistVO();
		vo.setCourseNo("EC000002024001");
		vo.setHistSeq("99");
		vo.setCourseNm("과정명 1");
		vo.setCostAmt("300000");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("04");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220413165600");
		vo.setChgIp("10.20.25.8");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edCourseHistService.registEdCourseHist(vo);
		vo.setCourseNm("수정");
		edCourseHistService.modifyEdCourseHist(vo);
		assertEquals("수정", edCourseHistService.retrieveEdCourseHist(vo).getCourseNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edCourseHistService.retrieveEdCourseHistListCnt(searchVO);
		assertFalse(edCourseHistService.retrieveEdCourseHistList(searchVO).isEmpty());
		edCourseHistService.removeEdCourseHist(vo);
		assertEquals(before - 1, edCourseHistService.retrieveEdCourseHistListCnt(searchVO));
	}

	@Test
	public void 상세_등록_수정_삭제() throws Exception {
		EdCourseDtlVO vo = new EdCourseDtlVO();
		vo.setCourseNo("EC000002024001");
		vo.setDtlSeq("99");
		vo.setCourseNm("과정명 1");
		vo.setCostAmt("300000");
		vo.setItemCd("IT00001110");
		vo.setItemNm("항목명 1");
		vo.setItemTypeCd("04");
		vo.setItemQty("39");
		vo.setUnitAmt("100000");
		vo.setDtlAmt("300000");
		vo.setMgmtNo("MG00008549");
		vo.setSortOrdr("1");
		vo.setDtlRmkCn("상세비고 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edCourseDtlService.registEdCourseDtl(vo);
		vo.setCourseNm("수정");
		edCourseDtlService.modifyEdCourseDtl(vo);
		assertEquals("수정", edCourseDtlService.retrieveEdCourseDtl(vo).getCourseNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edCourseDtlService.retrieveEdCourseDtlListCnt(searchVO);
		assertFalse(edCourseDtlService.retrieveEdCourseDtlList(searchVO).isEmpty());
		edCourseDtlService.removeEdCourseDtl(vo);
		assertEquals(before - 1, edCourseDtlService.retrieveEdCourseDtlListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		EdCourseAtchVO vo = new EdCourseAtchVO();
		vo.setCourseNo("EC000002024001");
		vo.setAtchSeq("99");
		vo.setCourseNm("과정명 1");
		vo.setCostAmt("300000");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00005013");
		vo.setFileSize("10");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220607");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edCourseAtchService.registEdCourseAtch(vo);
		vo.setCourseNm("수정");
		edCourseAtchService.modifyEdCourseAtch(vo);
		assertEquals("수정", edCourseAtchService.retrieveEdCourseAtch(vo).getCourseNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edCourseAtchService.retrieveEdCourseAtchListCnt(searchVO);
		assertFalse(edCourseAtchService.retrieveEdCourseAtchList(searchVO).isEmpty());
		edCourseAtchService.removeEdCourseAtch(vo);
		assertEquals(before - 1, edCourseAtchService.retrieveEdCourseAtchListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		EdCourseTrgtVO vo = new EdCourseTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("02");
		vo.setTrgtNo("TR00001951");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("300000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20230504");
		vo.setProcResultCd("05");
		vo.setRetryCnt("127");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edCourseTrgtService.registEdCourseTrgt(vo);
		vo.setTrgtNo("수정");
		edCourseTrgtService.modifyEdCourseTrgt(vo);
		assertEquals("수정", edCourseTrgtService.retrieveEdCourseTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edCourseTrgtService.retrieveEdCourseTrgtListCnt(searchVO);
		assertFalse(edCourseTrgtService.retrieveEdCourseTrgtList(searchVO).isEmpty());
		edCourseTrgtService.removeEdCourseTrgt(vo);
		assertEquals(before - 1, edCourseTrgtService.retrieveEdCourseTrgtListCnt(searchVO));
	}
}
