package kr.co.nurilife.cpt.rq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.batch.RqInquiryBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 온라인문의 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class RqInquiryDbTest extends DbTestBase {

	@Resource(name = "rqInquiryService")
	private RqInquiryService rqInquiryService;

	@Resource(name = "rqInquiryProcService")
	private RqInquiryProcService rqInquiryProcService;

	@Resource(name = "rqInquiryBatchJob")
	private RqInquiryBatchJob rqInquiryBatchJob;

	@Resource(name = "rqInquiryHistService")
	private RqInquiryHistService rqInquiryHistService;

	@Resource(name = "rqInquiryAtchService")
	private RqInquiryAtchService rqInquiryAtchService;

	@Resource(name = "rqInquiryNotiService")
	private RqInquiryNotiService rqInquiryNotiService;

	@Resource(name = "rqInquiryErrService")
	private RqInquiryErrService rqInquiryErrService;

	private static final String NO = "TRI00000202400";

	private RqInquiryVO sample() {
		RqInquiryVO vo = new RqInquiryVO();
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("최지우");
		vo.setInquiryTypeCd("05");
		vo.setInquiryNm("문의제목 1");
		vo.setInquiryCn("문의내용 1");
		vo.setInquiryDt("20240813");
		vo.setAnswerDt("20240828");
		vo.setAnswerCn("답변내용 1");
		vo.setSatisfyScore("13");
		vo.setSecretYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setInquiryNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		rqInquiryService.registRqInquiry(sample());
		rqInquiryProcService.verify(NO, user("user01"), "정상 처리");
		rqInquiryProcService.receive(NO, user("user01"), "정상 처리");
		rqInquiryProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", rqInquiryService.retrieveRqInquiry(sample()).getStatCd());
		assertEquals(3, rqInquiryProcService.retrieveHistory(NO).size());
		try {
			rqInquiryProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		RqInquiryVO vo = sample();
		vo.setStatCd("04");
		rqInquiryService.registRqInquiry(vo);
		assertEquals("01", rqInquiryService.retrieveRqInquiry(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		rqInquiryService.registRqInquiry(sample());
		rqInquiryService.modifyRqInquiry(sample());
		rqInquiryProcService.verify(NO, user("user01"), "정상 처리");
		try {
			rqInquiryService.modifyRqInquiry(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			rqInquiryService.removeRqInquiry(sample());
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
		assertEquals(10, rqInquiryService.retrieveRqInquiryList(searchVO).size());
		assertTrue(rqInquiryService.retrieveRqInquiryListCnt(searchVO) >= 15);
		assertFalse(rqInquiryProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(rqInquiryProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		rqInquiryService.registRqInquiry(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = rqInquiryBatchJob.exportFile("20240813", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = rqInquiryBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		RqInquiryHistVO vo = new RqInquiryHistVO();
		vo.setInquiryNo("RI000002024001");
		vo.setHistSeq("99");
		vo.setMemberNm("최지우");
		vo.setInquiryDt("20220511");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("01");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220511131800");
		vo.setChgIp("10.20.18.194");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqInquiryHistService.registRqInquiryHist(vo);
		vo.setMemberNm("수정");
		rqInquiryHistService.modifyRqInquiryHist(vo);
		assertEquals("수정", rqInquiryHistService.retrieveRqInquiryHist(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqInquiryHistService.retrieveRqInquiryHistListCnt(searchVO);
		assertFalse(rqInquiryHistService.retrieveRqInquiryHistList(searchVO).isEmpty());
		rqInquiryHistService.removeRqInquiryHist(vo);
		assertEquals(before - 1, rqInquiryHistService.retrieveRqInquiryHistListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		RqInquiryAtchVO vo = new RqInquiryAtchVO();
		vo.setInquiryNo("RI000002024001");
		vo.setAtchSeq("99");
		vo.setMemberNm("김민준");
		vo.setInquiryDt("20230604");
		vo.setAtchTypeCd("04");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00002335");
		vo.setFileSize("3");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230625");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqInquiryAtchService.registRqInquiryAtch(vo);
		vo.setMemberNm("수정");
		rqInquiryAtchService.modifyRqInquiryAtch(vo);
		assertEquals("수정", rqInquiryAtchService.retrieveRqInquiryAtch(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqInquiryAtchService.retrieveRqInquiryAtchListCnt(searchVO);
		assertFalse(rqInquiryAtchService.retrieveRqInquiryAtchList(searchVO).isEmpty());
		rqInquiryAtchService.removeRqInquiryAtch(vo);
		assertEquals(before - 1, rqInquiryAtchService.retrieveRqInquiryAtchListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		RqInquiryNotiVO vo = new RqInquiryNotiVO();
		vo.setInquiryNo("RI000002024001");
		vo.setNotiSeq("99");
		vo.setMemberNm("김민준");
		vo.setInquiryDt("20220210");
		vo.setNotiChannelCd("02");
		vo.setNotiTypeCd("04");
		vo.setRecvUserId("user01");
		vo.setRecvNm("김민준");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20220226094600");
		vo.setReadYn("N");
		vo.setSendResultCd("03");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqInquiryNotiService.registRqInquiryNoti(vo);
		vo.setMemberNm("수정");
		rqInquiryNotiService.modifyRqInquiryNoti(vo);
		assertEquals("수정", rqInquiryNotiService.retrieveRqInquiryNoti(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqInquiryNotiService.retrieveRqInquiryNotiListCnt(searchVO);
		assertFalse(rqInquiryNotiService.retrieveRqInquiryNotiList(searchVO).isEmpty());
		rqInquiryNotiService.removeRqInquiryNoti(vo);
		assertEquals(before - 1, rqInquiryNotiService.retrieveRqInquiryNotiListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		RqInquiryErrVO vo = new RqInquiryErrVO();
		vo.setInquiryNo("RI000002024001");
		vo.setErrSeq("99");
		vo.setMemberNm("김민준");
		vo.setInquiryDt("20220411");
		vo.setErrCd("ER00006889");
		vo.setErrStepCd("02");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20220420115000");
		vo.setRetryCnt("460");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20220412");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		rqInquiryErrService.registRqInquiryErr(vo);
		vo.setMemberNm("수정");
		rqInquiryErrService.modifyRqInquiryErr(vo);
		assertEquals("수정", rqInquiryErrService.retrieveRqInquiryErr(vo).getMemberNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = rqInquiryErrService.retrieveRqInquiryErrListCnt(searchVO);
		assertFalse(rqInquiryErrService.retrieveRqInquiryErrList(searchVO).isEmpty());
		rqInquiryErrService.removeRqInquiryErr(vo);
		assertEquals(before - 1, rqInquiryErrService.retrieveRqInquiryErrListCnt(searchVO));
	}
}
