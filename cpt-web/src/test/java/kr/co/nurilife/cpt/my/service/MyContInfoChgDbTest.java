package kr.co.nurilife.cpt.my.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.batch.MyContInfoChgBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 계약정보변경 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class MyContInfoChgDbTest extends DbTestBase {

	@Resource(name = "myContInfoChgService")
	private MyContInfoChgService myContInfoChgService;

	@Resource(name = "myContInfoChgProcService")
	private MyContInfoChgProcService myContInfoChgProcService;

	@Resource(name = "myContInfoChgBatchJob")
	private MyContInfoChgBatchJob myContInfoChgBatchJob;

	@Resource(name = "myContInfoChgHistService")
	private MyContInfoChgHistService myContInfoChgHistService;

	@Resource(name = "myContInfoChgAtchService")
	private MyContInfoChgAtchService myContInfoChgAtchService;

	@Resource(name = "myContInfoChgNotiService")
	private MyContInfoChgNotiService myContInfoChgNotiService;

	@Resource(name = "myContInfoChgCrctService")
	private MyContInfoChgCrctService myContInfoChgCrctService;

	private static final String NO = "TMCI0000202400";

	private MyContInfoChgVO sample() {
		MyContInfoChgVO vo = new MyContInfoChgVO();
		vo.setContNo("CO00000599");
		vo.setMemberNo("MM000002024001");
		vo.setContractorNm("김민준");
		vo.setChgItemCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setReqDt("20220612");
		vo.setApplyDt("20220621");
		vo.setDocNeedYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setChgReqNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		myContInfoChgService.registMyContInfoChg(sample());
		myContInfoChgProcService.verify(NO, user("user01"), "정상 처리");
		myContInfoChgProcService.receive(NO, user("user01"), "정상 처리");
		myContInfoChgProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", myContInfoChgService.retrieveMyContInfoChg(sample()).getStatCd());
		assertEquals(3, myContInfoChgProcService.retrieveHistory(NO).size());
		try {
			myContInfoChgProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		MyContInfoChgVO vo = sample();
		vo.setStatCd("04");
		myContInfoChgService.registMyContInfoChg(vo);
		assertEquals("01", myContInfoChgService.retrieveMyContInfoChg(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		myContInfoChgService.registMyContInfoChg(sample());
		myContInfoChgService.modifyMyContInfoChg(sample());
		myContInfoChgProcService.verify(NO, user("user01"), "정상 처리");
		try {
			myContInfoChgService.modifyMyContInfoChg(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			myContInfoChgService.removeMyContInfoChg(sample());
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
		assertEquals(10, myContInfoChgService.retrieveMyContInfoChgList(searchVO).size());
		assertTrue(myContInfoChgService.retrieveMyContInfoChgListCnt(searchVO) >= 15);
		assertFalse(myContInfoChgProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(myContInfoChgProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		myContInfoChgService.registMyContInfoChg(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = myContInfoChgBatchJob.exportFile("20220612", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = myContInfoChgBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 정정하면_내역이_남는다() throws Exception {
		myContInfoChgService.registMyContInfoChg(sample());
		myContInfoChgProcService.correct(NO, "김민준", "오기 정정", user("user01"));
		try {
			myContInfoChgProcService.correct(NO, "김민준", " ", user("user01"));
			fail("정정 사유는 필수");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("사유"));
		}
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		MyContInfoChgHistVO vo = new MyContInfoChgHistVO();
		vo.setChgReqNo("MCI00002024001");
		vo.setHistSeq("99");
		vo.setContractorNm("최지우");
		vo.setReqDt("20230908");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("03");
		vo.setAftStatCd("05");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230923124900");
		vo.setChgIp("10.20.19.148");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		myContInfoChgHistService.registMyContInfoChgHist(vo);
		vo.setContractorNm("수정");
		myContInfoChgHistService.modifyMyContInfoChgHist(vo);
		assertEquals("수정", myContInfoChgHistService.retrieveMyContInfoChgHist(vo).getContractorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = myContInfoChgHistService.retrieveMyContInfoChgHistListCnt(searchVO);
		assertFalse(myContInfoChgHistService.retrieveMyContInfoChgHistList(searchVO).isEmpty());
		myContInfoChgHistService.removeMyContInfoChgHist(vo);
		assertEquals(before - 1, myContInfoChgHistService.retrieveMyContInfoChgHistListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		MyContInfoChgAtchVO vo = new MyContInfoChgAtchVO();
		vo.setChgReqNo("MCI00002024001");
		vo.setAtchSeq("99");
		vo.setContractorNm("이서연");
		vo.setReqDt("20230712");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00004108");
		vo.setFileSize("7");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20230707");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		myContInfoChgAtchService.registMyContInfoChgAtch(vo);
		vo.setContractorNm("수정");
		myContInfoChgAtchService.modifyMyContInfoChgAtch(vo);
		assertEquals("수정", myContInfoChgAtchService.retrieveMyContInfoChgAtch(vo).getContractorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = myContInfoChgAtchService.retrieveMyContInfoChgAtchListCnt(searchVO);
		assertFalse(myContInfoChgAtchService.retrieveMyContInfoChgAtchList(searchVO).isEmpty());
		myContInfoChgAtchService.removeMyContInfoChgAtch(vo);
		assertEquals(before - 1, myContInfoChgAtchService.retrieveMyContInfoChgAtchListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		MyContInfoChgNotiVO vo = new MyContInfoChgNotiVO();
		vo.setChgReqNo("MCI00002024001");
		vo.setNotiSeq("99");
		vo.setContractorNm("최지우");
		vo.setReqDt("20240218");
		vo.setNotiChannelCd("03");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("김민준");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240213091100");
		vo.setReadYn("N");
		vo.setSendResultCd("04");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		myContInfoChgNotiService.registMyContInfoChgNoti(vo);
		vo.setContractorNm("수정");
		myContInfoChgNotiService.modifyMyContInfoChgNoti(vo);
		assertEquals("수정", myContInfoChgNotiService.retrieveMyContInfoChgNoti(vo).getContractorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = myContInfoChgNotiService.retrieveMyContInfoChgNotiListCnt(searchVO);
		assertFalse(myContInfoChgNotiService.retrieveMyContInfoChgNotiList(searchVO).isEmpty());
		myContInfoChgNotiService.removeMyContInfoChgNoti(vo);
		assertEquals(before - 1, myContInfoChgNotiService.retrieveMyContInfoChgNotiListCnt(searchVO));
	}

	@Test
	public void 정정_등록_수정_삭제() throws Exception {
		MyContInfoChgCrctVO vo = new MyContInfoChgCrctVO();
		vo.setChgReqNo("MCI00002024001");
		vo.setCrctSeq("99");
		vo.setContractorNm("김민준");
		vo.setReqDt("20221220");
		vo.setCrctTypeCd("04");
		vo.setCrctItemNm("정정항목명 1");
		vo.setBefCrctCn("정정전내용 1");
		vo.setAftCrctCn("정정후내용 1");
		vo.setBefCrctAmt("500000");
		vo.setAftCrctAmt("2500000");
		vo.setCrctReasonCn("정정사유 1");
		vo.setCrctUserId("user01");
		vo.setCrctDt("20221218");
		vo.setAprvYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		myContInfoChgCrctService.registMyContInfoChgCrct(vo);
		vo.setContractorNm("수정");
		myContInfoChgCrctService.modifyMyContInfoChgCrct(vo);
		assertEquals("수정", myContInfoChgCrctService.retrieveMyContInfoChgCrct(vo).getContractorNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = myContInfoChgCrctService.retrieveMyContInfoChgCrctListCnt(searchVO);
		assertFalse(myContInfoChgCrctService.retrieveMyContInfoChgCrctList(searchVO).isEmpty());
		myContInfoChgCrctService.removeMyContInfoChgCrct(vo);
		assertEquals(before - 1, myContInfoChgCrctService.retrieveMyContInfoChgCrctListCnt(searchVO));
	}
}
