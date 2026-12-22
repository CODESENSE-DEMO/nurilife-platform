package kr.co.nurilife.sfa.ed.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.batch.EdEnrollBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 수강신청 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class EdEnrollDbTest extends DbTestBase {

	@Resource(name = "edEnrollService")
	private EdEnrollService edEnrollService;

	@Resource(name = "edEnrollProcService")
	private EdEnrollProcService edEnrollProcService;

	@Resource(name = "edEnrollBatchJob")
	private EdEnrollBatchJob edEnrollBatchJob;

	@Resource(name = "edEnrollHistService")
	private EdEnrollHistService edEnrollHistService;

	@Resource(name = "edEnrollErrService")
	private EdEnrollErrService edEnrollErrService;

	@Resource(name = "edEnrollNotiService")
	private EdEnrollNotiService edEnrollNotiService;

	@Resource(name = "edEnrollAtchService")
	private EdEnrollAtchService edEnrollAtchService;

	private static final String NO = "TEE00000202400";

	private EdEnrollVO sample() {
		EdEnrollVO vo = new EdEnrollVO();
		vo.setCourseNo("EC000002024001");
		vo.setAgentCd("AG006226");
		vo.setAgentNm("김민준");
		vo.setApplyDt("20220105");
		vo.setAttendRate("19.5");
		vo.setScore("16");
		vo.setPassYn("N");
		vo.setCertNo("CE00004135");
		vo.setFinishDt("20220117");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setEnrollNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		edEnrollService.registEdEnroll(sample());
		edEnrollProcService.assign(NO, user("user01"), "정상 처리");
		edEnrollProcService.start(NO, user("user01"), "정상 처리");
		edEnrollProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", edEnrollService.retrieveEdEnroll(sample()).getStatCd());
		assertEquals(3, edEnrollProcService.retrieveHistory(NO).size());
		try {
			edEnrollProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		EdEnrollVO vo = sample();
		vo.setStatCd("04");
		edEnrollService.registEdEnroll(vo);
		assertEquals("01", edEnrollService.retrieveEdEnroll(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		edEnrollService.registEdEnroll(sample());
		edEnrollService.modifyEdEnroll(sample());
		edEnrollProcService.assign(NO, user("user01"), "정상 처리");
		try {
			edEnrollService.modifyEdEnroll(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			edEnrollService.removeEdEnroll(sample());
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
		assertEquals(10, edEnrollService.retrieveEdEnrollList(searchVO).size());
		assertTrue(edEnrollService.retrieveEdEnrollListCnt(searchVO) >= 15);
		assertFalse(edEnrollProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(edEnrollProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		edEnrollService.registEdEnroll(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = edEnrollBatchJob.exportFile("20220105", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = edEnrollBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		EdEnrollHistVO vo = new EdEnrollHistVO();
		vo.setEnrollNo("EE000002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("최지우");
		vo.setApplyDt("20220316");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("05");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220315173300");
		vo.setChgIp("10.20.13.6");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edEnrollHistService.registEdEnrollHist(vo);
		vo.setAgentNm("수정");
		edEnrollHistService.modifyEdEnrollHist(vo);
		assertEquals("수정", edEnrollHistService.retrieveEdEnrollHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edEnrollHistService.retrieveEdEnrollHistListCnt(searchVO);
		assertFalse(edEnrollHistService.retrieveEdEnrollHistList(searchVO).isEmpty());
		edEnrollHistService.removeEdEnrollHist(vo);
		assertEquals(before - 1, edEnrollHistService.retrieveEdEnrollHistListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		EdEnrollErrVO vo = new EdEnrollErrVO();
		vo.setEnrollNo("EE000002024001");
		vo.setErrSeq("99");
		vo.setAgentNm("최지우");
		vo.setApplyDt("20221227");
		vo.setErrCd("ER00005412");
		vo.setErrStepCd("05");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20221218174100");
		vo.setRetryCnt("60");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20221215");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edEnrollErrService.registEdEnrollErr(vo);
		vo.setAgentNm("수정");
		edEnrollErrService.modifyEdEnrollErr(vo);
		assertEquals("수정", edEnrollErrService.retrieveEdEnrollErr(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edEnrollErrService.retrieveEdEnrollErrListCnt(searchVO);
		assertFalse(edEnrollErrService.retrieveEdEnrollErrList(searchVO).isEmpty());
		edEnrollErrService.removeEdEnrollErr(vo);
		assertEquals(before - 1, edEnrollErrService.retrieveEdEnrollErrListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		EdEnrollNotiVO vo = new EdEnrollNotiVO();
		vo.setEnrollNo("EE000002024001");
		vo.setNotiSeq("99");
		vo.setAgentNm("최지우");
		vo.setApplyDt("20240223");
		vo.setNotiChannelCd("05");
		vo.setNotiTypeCd("04");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240221175000");
		vo.setReadYn("N");
		vo.setSendResultCd("02");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edEnrollNotiService.registEdEnrollNoti(vo);
		vo.setAgentNm("수정");
		edEnrollNotiService.modifyEdEnrollNoti(vo);
		assertEquals("수정", edEnrollNotiService.retrieveEdEnrollNoti(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edEnrollNotiService.retrieveEdEnrollNotiListCnt(searchVO);
		assertFalse(edEnrollNotiService.retrieveEdEnrollNotiList(searchVO).isEmpty());
		edEnrollNotiService.removeEdEnrollNoti(vo);
		assertEquals(before - 1, edEnrollNotiService.retrieveEdEnrollNotiListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		EdEnrollAtchVO vo = new EdEnrollAtchVO();
		vo.setEnrollNo("EE000002024001");
		vo.setAtchSeq("99");
		vo.setAgentNm("김민준");
		vo.setApplyDt("20221024");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00003375");
		vo.setFileSize("4");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20221026");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edEnrollAtchService.registEdEnrollAtch(vo);
		vo.setAgentNm("수정");
		edEnrollAtchService.modifyEdEnrollAtch(vo);
		assertEquals("수정", edEnrollAtchService.retrieveEdEnrollAtch(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edEnrollAtchService.retrieveEdEnrollAtchListCnt(searchVO);
		assertFalse(edEnrollAtchService.retrieveEdEnrollAtchList(searchVO).isEmpty());
		edEnrollAtchService.removeEdEnrollAtch(vo);
		assertEquals(before - 1, edEnrollAtchService.retrieveEdEnrollAtchListCnt(searchVO));
	}
}
