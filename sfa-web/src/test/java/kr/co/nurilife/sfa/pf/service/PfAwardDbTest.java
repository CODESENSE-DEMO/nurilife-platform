package kr.co.nurilife.sfa.pf.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.batch.PfAwardBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 시상 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class PfAwardDbTest extends DbTestBase {

	@Resource(name = "pfAwardService")
	private PfAwardService pfAwardService;

	@Resource(name = "pfAwardProcService")
	private PfAwardProcService pfAwardProcService;

	@Resource(name = "pfAwardBatchJob")
	private PfAwardBatchJob pfAwardBatchJob;

	@Resource(name = "pfAwardHistService")
	private PfAwardHistService pfAwardHistService;

	@Resource(name = "pfAwardAprvService")
	private PfAwardAprvService pfAwardAprvService;

	@Resource(name = "pfAwardNotiService")
	private PfAwardNotiService pfAwardNotiService;

	@Resource(name = "pfAwardAtchService")
	private PfAwardAtchService pfAwardAtchService;

	private static final String NO = "TPA00000202400";

	private PfAwardVO sample() {
		PfAwardVO vo = new PfAwardVO();
		vo.setAwardNm("시상명 1");
		vo.setAgentCd("AG009536");
		vo.setAgentNm("최지우");
		vo.setPromoNo("CP000002024001");
		vo.setAwardDt("20231014");
		vo.setAwardTypeCd("01");
		vo.setAwardAmt("300000");
		vo.setTaxAmt("100000");
		vo.setReceiveYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setAwardNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		pfAwardService.registPfAward(sample());
		pfAwardProcService.assign(NO, user("user01"), "정상 처리");
		pfAwardProcService.start(NO, user("user01"), "정상 처리");
		pfAwardProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", pfAwardService.retrievePfAward(sample()).getStatCd());
		assertEquals(3, pfAwardProcService.retrieveHistory(NO).size());
		try {
			pfAwardProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		PfAwardVO vo = sample();
		vo.setStatCd("04");
		pfAwardService.registPfAward(vo);
		assertEquals("01", pfAwardService.retrievePfAward(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		pfAwardService.registPfAward(sample());
		pfAwardService.modifyPfAward(sample());
		pfAwardProcService.assign(NO, user("user01"), "정상 처리");
		try {
			pfAwardService.modifyPfAward(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			pfAwardService.removePfAward(sample());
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
		assertEquals(10, pfAwardService.retrievePfAwardList(searchVO).size());
		assertTrue(pfAwardService.retrievePfAwardListCnt(searchVO) >= 15);
		assertFalse(pfAwardProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(pfAwardProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		pfAwardService.registPfAward(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = pfAwardBatchJob.exportFile("20231014", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = pfAwardBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 결재는_다른_사람이_한다() throws Exception {
		pfAwardService.registPfAward(sample());
		pfAwardProcService.requestApproval(NO, user("user01"), "검토 요청");
		try {
			pfAwardProcService.decideApproval(NO, true, user("user01"), null);
			fail("본인 결재 불가");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("본인"));
		}
		pfAwardProcService.decideApproval(NO, true, user("user02"), "승인");
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		PfAwardHistVO vo = new PfAwardHistVO();
		vo.setAwardNo("PA000002024001");
		vo.setHistSeq("99");
		vo.setAwardNm("시상명 1");
		vo.setAwardAmt("2500000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("05");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20230505112300");
		vo.setChgIp("10.20.21.109");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfAwardHistService.registPfAwardHist(vo);
		vo.setAwardNm("수정");
		pfAwardHistService.modifyPfAwardHist(vo);
		assertEquals("수정", pfAwardHistService.retrievePfAwardHist(vo).getAwardNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfAwardHistService.retrievePfAwardHistListCnt(searchVO);
		assertFalse(pfAwardHistService.retrievePfAwardHistList(searchVO).isEmpty());
		pfAwardHistService.removePfAwardHist(vo);
		assertEquals(before - 1, pfAwardHistService.retrievePfAwardHistListCnt(searchVO));
	}

	@Test
	public void 결재_등록_수정_삭제() throws Exception {
		PfAwardAprvVO vo = new PfAwardAprvVO();
		vo.setAwardNo("PA000002024001");
		vo.setAprvSeq("99");
		vo.setAwardNm("시상명 1");
		vo.setAwardAmt("100000");
		vo.setAprvStepCd("01");
		vo.setAprvUserId("user01");
		vo.setAprvUserNm("이서연");
		vo.setReqUserId("user01");
		vo.setReqDt("20240214");
		vo.setAprvDt("20240220111700");
		vo.setAprvStatCd("01");
		vo.setAprvOpinionCn("결재의견 1");
		vo.setDeputyYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfAwardAprvService.registPfAwardAprv(vo);
		vo.setAwardNm("수정");
		pfAwardAprvService.modifyPfAwardAprv(vo);
		assertEquals("수정", pfAwardAprvService.retrievePfAwardAprv(vo).getAwardNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfAwardAprvService.retrievePfAwardAprvListCnt(searchVO);
		assertFalse(pfAwardAprvService.retrievePfAwardAprvList(searchVO).isEmpty());
		pfAwardAprvService.removePfAwardAprv(vo);
		assertEquals(before - 1, pfAwardAprvService.retrievePfAwardAprvListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		PfAwardNotiVO vo = new PfAwardNotiVO();
		vo.setAwardNo("PA000002024001");
		vo.setNotiSeq("99");
		vo.setAwardNm("시상명 1");
		vo.setAwardAmt("2500000");
		vo.setNotiChannelCd("05");
		vo.setNotiTypeCd("04");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20221214111800");
		vo.setReadYn("Y");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfAwardNotiService.registPfAwardNoti(vo);
		vo.setAwardNm("수정");
		pfAwardNotiService.modifyPfAwardNoti(vo);
		assertEquals("수정", pfAwardNotiService.retrievePfAwardNoti(vo).getAwardNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfAwardNotiService.retrievePfAwardNotiListCnt(searchVO);
		assertFalse(pfAwardNotiService.retrievePfAwardNotiList(searchVO).isEmpty());
		pfAwardNotiService.removePfAwardNoti(vo);
		assertEquals(before - 1, pfAwardNotiService.retrievePfAwardNotiListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		PfAwardAtchVO vo = new PfAwardAtchVO();
		vo.setAwardNo("PA000002024001");
		vo.setAtchSeq("99");
		vo.setAwardNm("시상명 1");
		vo.setAwardAmt("500000");
		vo.setAtchTypeCd("01");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00008695");
		vo.setFileSize("14");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220506");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		pfAwardAtchService.registPfAwardAtch(vo);
		vo.setAwardNm("수정");
		pfAwardAtchService.modifyPfAwardAtch(vo);
		assertEquals("수정", pfAwardAtchService.retrievePfAwardAtch(vo).getAwardNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = pfAwardAtchService.retrievePfAwardAtchListCnt(searchVO);
		assertFalse(pfAwardAtchService.retrievePfAwardAtchList(searchVO).isEmpty());
		pfAwardAtchService.removePfAwardAtch(vo);
		assertEquals(before - 1, pfAwardAtchService.retrievePfAwardAtchListCnt(searchVO));
	}
}
