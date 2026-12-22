package kr.co.nurilife.sfa.cm.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.batch.CmEventBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 고객이벤트 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class CmEventDbTest extends DbTestBase {

	@Resource(name = "cmEventService")
	private CmEventService cmEventService;

	@Resource(name = "cmEventProcService")
	private CmEventProcService cmEventProcService;

	@Resource(name = "cmEventBatchJob")
	private CmEventBatchJob cmEventBatchJob;

	@Resource(name = "cmEventHistService")
	private CmEventHistService cmEventHistService;

	@Resource(name = "cmEventTrgtService")
	private CmEventTrgtService cmEventTrgtService;

	@Resource(name = "cmEventNotiService")
	private CmEventNotiService cmEventNotiService;

	@Resource(name = "cmEventAtchService")
	private CmEventAtchService cmEventAtchService;

	private static final String NO = "TCE00000202400";

	private CmEventVO sample() {
		CmEventVO vo = new CmEventVO();
		vo.setEventNm("이벤트명 1");
		vo.setStartDt("20220309");
		vo.setEndDt("20220313");
		vo.setWinnerCnt("176");
		vo.setGiftNm("경품명 1");
		vo.setGiftAmt("2500000");
		vo.setApplyCnt("352");
		vo.setAnnounceDt("20220320");
		vo.setTaxYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setEventNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		cmEventService.registCmEvent(sample());
		cmEventProcService.assign(NO, user("user01"), "정상 처리");
		cmEventProcService.start(NO, user("user01"), "정상 처리");
		cmEventProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", cmEventService.retrieveCmEvent(sample()).getStatCd());
		assertEquals(3, cmEventProcService.retrieveHistory(NO).size());
		try {
			cmEventProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		CmEventVO vo = sample();
		vo.setStatCd("04");
		cmEventService.registCmEvent(vo);
		assertEquals("01", cmEventService.retrieveCmEvent(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		cmEventService.registCmEvent(sample());
		cmEventService.modifyCmEvent(sample());
		cmEventProcService.assign(NO, user("user01"), "정상 처리");
		try {
			cmEventService.modifyCmEvent(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			cmEventService.removeCmEvent(sample());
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
		assertEquals(10, cmEventService.retrieveCmEventList(searchVO).size());
		assertTrue(cmEventService.retrieveCmEventListCnt(searchVO) >= 15);
		assertFalse(cmEventProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(cmEventProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		cmEventService.registCmEvent(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = cmEventBatchJob.exportFile("20220309", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = cmEventBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		cmEventService.registCmEvent(sample());
		BatchResult result = cmEventBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", cmEventService.retrieveCmEvent(sample()).getStatCd());
		assertEquals(result.getFailCnt(), cmEventProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		CmEventHistVO vo = new CmEventHistVO();
		vo.setEventNo("CE000002024001");
		vo.setHistSeq("99");
		vo.setEventNm("이벤트명 1");
		vo.setGiftAmt("100000");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("05");
		vo.setAftStatCd("01");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220223160800");
		vo.setChgIp("10.20.5.183");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmEventHistService.registCmEventHist(vo);
		vo.setEventNm("수정");
		cmEventHistService.modifyCmEventHist(vo);
		assertEquals("수정", cmEventHistService.retrieveCmEventHist(vo).getEventNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmEventHistService.retrieveCmEventHistListCnt(searchVO);
		assertFalse(cmEventHistService.retrieveCmEventHistList(searchVO).isEmpty());
		cmEventHistService.removeCmEventHist(vo);
		assertEquals(before - 1, cmEventHistService.retrieveCmEventHistListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		CmEventTrgtVO vo = new CmEventTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("02");
		vo.setTrgtNo("TR00004309");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("3000000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20231217");
		vo.setProcResultCd("02");
		vo.setRetryCnt("488");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmEventTrgtService.registCmEventTrgt(vo);
		vo.setTrgtNo("수정");
		cmEventTrgtService.modifyCmEventTrgt(vo);
		assertEquals("수정", cmEventTrgtService.retrieveCmEventTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmEventTrgtService.retrieveCmEventTrgtListCnt(searchVO);
		assertFalse(cmEventTrgtService.retrieveCmEventTrgtList(searchVO).isEmpty());
		cmEventTrgtService.removeCmEventTrgt(vo);
		assertEquals(before - 1, cmEventTrgtService.retrieveCmEventTrgtListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		CmEventNotiVO vo = new CmEventNotiVO();
		vo.setEventNo("CE000002024001");
		vo.setNotiSeq("99");
		vo.setEventNm("이벤트명 1");
		vo.setGiftAmt("300000");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("05");
		vo.setRecvUserId("user01");
		vo.setRecvNm("김민준");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240208183400");
		vo.setReadYn("Y");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmEventNotiService.registCmEventNoti(vo);
		vo.setEventNm("수정");
		cmEventNotiService.modifyCmEventNoti(vo);
		assertEquals("수정", cmEventNotiService.retrieveCmEventNoti(vo).getEventNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmEventNotiService.retrieveCmEventNotiListCnt(searchVO);
		assertFalse(cmEventNotiService.retrieveCmEventNotiList(searchVO).isEmpty());
		cmEventNotiService.removeCmEventNoti(vo);
		assertEquals(before - 1, cmEventNotiService.retrieveCmEventNotiListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		CmEventAtchVO vo = new CmEventAtchVO();
		vo.setEventNo("CE000002024001");
		vo.setAtchSeq("99");
		vo.setEventNm("이벤트명 1");
		vo.setGiftAmt("100000");
		vo.setAtchTypeCd("02");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00002238");
		vo.setFileSize("14");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20240728");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		cmEventAtchService.registCmEventAtch(vo);
		vo.setEventNm("수정");
		cmEventAtchService.modifyCmEventAtch(vo);
		assertEquals("수정", cmEventAtchService.retrieveCmEventAtch(vo).getEventNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = cmEventAtchService.retrieveCmEventAtchListCnt(searchVO);
		assertFalse(cmEventAtchService.retrieveCmEventAtchList(searchVO).isEmpty());
		cmEventAtchService.removeCmEventAtch(vo);
		assertEquals(before - 1, cmEventAtchService.retrieveCmEventAtchListCnt(searchVO));
	}
}
