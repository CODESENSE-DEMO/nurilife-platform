package kr.co.nurilife.dws.gv.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.batch.GvAccessGrantBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 데이터권한 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class GvAccessGrantDbTest extends DbTestBase {

	@Resource(name = "gvAccessGrantService")
	private GvAccessGrantService gvAccessGrantService;

	@Resource(name = "gvAccessGrantProcService")
	private GvAccessGrantProcService gvAccessGrantProcService;

	@Resource(name = "gvAccessGrantBatchJob")
	private GvAccessGrantBatchJob gvAccessGrantBatchJob;

	@Resource(name = "gvAccessGrantHistService")
	private GvAccessGrantHistService gvAccessGrantHistService;

	@Resource(name = "gvAccessGrantAprvService")
	private GvAccessGrantAprvService gvAccessGrantAprvService;

	@Resource(name = "gvAccessGrantNotiService")
	private GvAccessGrantNotiService gvAccessGrantNotiService;

	@Resource(name = "gvAccessGrantTrgtService")
	private GvAccessGrantTrgtService gvAccessGrantTrgtService;

	private static final String NO = "TGAG0000202400";

	private GvAccessGrantVO sample() {
		GvAccessGrantVO vo = new GvAccessGrantVO();
		vo.setUserId("user01");
		vo.setUserNm("박도윤");
		vo.setTableNm("테이블명 1");
		vo.setGrantTypeCd("03");
		vo.setReqDt("20220211");
		vo.setGrantStartDt("20220213");
		vo.setGrantEndDt("20220221");
		vo.setPurposeCn("사용목적 1");
		vo.setRowLimitCnt("307");
		vo.setMaskYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setGrantNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		gvAccessGrantService.registGvAccessGrant(sample());
		gvAccessGrantProcService.extract(NO, user("user01"), "정상 처리");
		gvAccessGrantProcService.cleanse(NO, user("user01"), "정상 처리");
		gvAccessGrantProcService.load(NO, user("user01"), "정상 처리");
		gvAccessGrantProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", gvAccessGrantService.retrieveGvAccessGrant(sample()).getStatCd());
		assertEquals(4, gvAccessGrantProcService.retrieveHistory(NO).size());
		try {
			gvAccessGrantProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		GvAccessGrantVO vo = sample();
		vo.setStatCd("05");
		gvAccessGrantService.registGvAccessGrant(vo);
		assertEquals("01", gvAccessGrantService.retrieveGvAccessGrant(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		gvAccessGrantService.registGvAccessGrant(sample());
		gvAccessGrantService.modifyGvAccessGrant(sample());
		gvAccessGrantProcService.extract(NO, user("user01"), "정상 처리");
		try {
			gvAccessGrantService.modifyGvAccessGrant(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			gvAccessGrantService.removeGvAccessGrant(sample());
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
		assertEquals(10, gvAccessGrantService.retrieveGvAccessGrantList(searchVO).size());
		assertTrue(gvAccessGrantService.retrieveGvAccessGrantListCnt(searchVO) >= 15);
		assertFalse(gvAccessGrantProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(gvAccessGrantProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		gvAccessGrantService.registGvAccessGrant(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = gvAccessGrantBatchJob.exportFile("20220211", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = gvAccessGrantBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		gvAccessGrantService.registGvAccessGrant(sample());
		BatchResult result = gvAccessGrantBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", gvAccessGrantService.retrieveGvAccessGrant(sample()).getStatCd());
		assertEquals(result.getFailCnt(), gvAccessGrantProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		gvAccessGrantService.registGvAccessGrant(sample());
		gvAccessGrantProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			gvAccessGrantProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		gvAccessGrantProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		GvAccessGrantHistVO vo = new GvAccessGrantHistVO();
		vo.setGrantNo("GAG00002024001");
		vo.setHistSeq("99");
		vo.setUserNm("김민준");
		vo.setReqDt("20240202");
		vo.setChgTypeCd("03");
		vo.setBefStatCd("02");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240204171700");
		vo.setChgIp("10.20.24.95");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		gvAccessGrantHistService.registGvAccessGrantHist(vo);
		vo.setUserNm("수정");
		gvAccessGrantHistService.modifyGvAccessGrantHist(vo);
		assertEquals("수정", gvAccessGrantHistService.retrieveGvAccessGrantHist(vo).getUserNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = gvAccessGrantHistService.retrieveGvAccessGrantHistListCnt(searchVO);
		assertFalse(gvAccessGrantHistService.retrieveGvAccessGrantHistList(searchVO).isEmpty());
		gvAccessGrantHistService.removeGvAccessGrantHist(vo);
		assertEquals(before - 1, gvAccessGrantHistService.retrieveGvAccessGrantHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		GvAccessGrantAprvVO vo = new GvAccessGrantAprvVO();
		vo.setGrantNo("GAG00002024001");
		vo.setAprvSeq("99");
		vo.setUserNm("박도윤");
		vo.setAprvStepCd("04");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("김민준");
		vo.setReqUserId("user01");
		vo.setReqDt("20220126");
		vo.setAprvDt("20220101140400");
		vo.setAprvStatCd("03");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		gvAccessGrantAprvService.registGvAccessGrantAprv(vo);
		vo.setUserNm("수정");
		gvAccessGrantAprvService.modifyGvAccessGrantAprv(vo);
		assertEquals("수정", gvAccessGrantAprvService.retrieveGvAccessGrantAprv(vo).getUserNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = gvAccessGrantAprvService.retrieveGvAccessGrantAprvListCnt(searchVO);
		assertFalse(gvAccessGrantAprvService.retrieveGvAccessGrantAprvList(searchVO).isEmpty());
		gvAccessGrantAprvService.removeGvAccessGrantAprv(vo);
		assertEquals(before - 1, gvAccessGrantAprvService.retrieveGvAccessGrantAprvListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		GvAccessGrantNotiVO vo = new GvAccessGrantNotiVO();
		vo.setGrantNo("GAG00002024001");
		vo.setNotiSeq("99");
		vo.setUserNm("김민준");
		vo.setReqDt("20230602");
		vo.setNotiChannelCd("05");
		vo.setNotiTypeCd("02");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20230624175400");
		vo.setReadYn("N");
		vo.setSendResultCd("04");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		gvAccessGrantNotiService.registGvAccessGrantNoti(vo);
		vo.setUserNm("수정");
		gvAccessGrantNotiService.modifyGvAccessGrantNoti(vo);
		assertEquals("수정", gvAccessGrantNotiService.retrieveGvAccessGrantNoti(vo).getUserNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = gvAccessGrantNotiService.retrieveGvAccessGrantNotiListCnt(searchVO);
		assertFalse(gvAccessGrantNotiService.retrieveGvAccessGrantNotiList(searchVO).isEmpty());
		gvAccessGrantNotiService.removeGvAccessGrantNoti(vo);
		assertEquals(before - 1, gvAccessGrantNotiService.retrieveGvAccessGrantNotiListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		GvAccessGrantTrgtVO vo = new GvAccessGrantTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("04");
		vo.setTrgtNo("TR00007039");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("500000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20221226");
		vo.setProcResultCd("01");
		vo.setRetryCnt("495");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		gvAccessGrantTrgtService.registGvAccessGrantTrgt(vo);
		vo.setTrgtNo("수정");
		gvAccessGrantTrgtService.modifyGvAccessGrantTrgt(vo);
		assertEquals("수정", gvAccessGrantTrgtService.retrieveGvAccessGrantTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = gvAccessGrantTrgtService.retrieveGvAccessGrantTrgtListCnt(searchVO);
		assertFalse(gvAccessGrantTrgtService.retrieveGvAccessGrantTrgtList(searchVO).isEmpty());
		gvAccessGrantTrgtService.removeGvAccessGrantTrgt(vo);
		assertEquals(before - 1, gvAccessGrantTrgtService.retrieveGvAccessGrantTrgtListCnt(searchVO));
	}
}
