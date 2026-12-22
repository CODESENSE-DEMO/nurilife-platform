package kr.co.nurilife.dws.kp.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.batch.KpRiskIndexBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 리스크지표 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class KpRiskIndexDbTest extends DbTestBase {

	@Resource(name = "kpRiskIndexService")
	private KpRiskIndexService kpRiskIndexService;

	@Resource(name = "kpRiskIndexProcService")
	private KpRiskIndexProcService kpRiskIndexProcService;

	@Resource(name = "kpRiskIndexBatchJob")
	private KpRiskIndexBatchJob kpRiskIndexBatchJob;

	@Resource(name = "kpRiskIndexHistService")
	private KpRiskIndexHistService kpRiskIndexHistService;

	@Resource(name = "kpRiskIndexNotiService")
	private KpRiskIndexNotiService kpRiskIndexNotiService;

	@Resource(name = "kpRiskIndexMonClsService")
	private KpRiskIndexMonClsService kpRiskIndexMonClsService;

	@Resource(name = "kpRiskIndexErrService")
	private KpRiskIndexErrService kpRiskIndexErrService;

	private static final String NO = "TKRI0000202400";

	private KpRiskIndexVO sample() {
		KpRiskIndexVO vo = new KpRiskIndexVO();
		vo.setRiskNm("리스크명 1");
		vo.setRiskTypeCd("03");
		vo.setBaseDt("20220718");
		vo.setExposureAmt("100000");
		vo.setRiskAmt("50000");
		vo.setLimitAmt("3000000");
		vo.setUsageRate("3.333");
		vo.setConfidenceRate("11.2");
		vo.setBreachYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setRiskNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		kpRiskIndexService.registKpRiskIndex(sample());
		kpRiskIndexProcService.extract(NO, user("user01"), "정상 처리");
		kpRiskIndexProcService.cleanse(NO, user("user01"), "정상 처리");
		kpRiskIndexProcService.load(NO, user("user01"), "정상 처리");
		kpRiskIndexProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", kpRiskIndexService.retrieveKpRiskIndex(sample()).getStatCd());
		assertEquals(4, kpRiskIndexProcService.retrieveHistory(NO).size());
		try {
			kpRiskIndexProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		KpRiskIndexVO vo = sample();
		vo.setStatCd("05");
		kpRiskIndexService.registKpRiskIndex(vo);
		assertEquals("01", kpRiskIndexService.retrieveKpRiskIndex(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		kpRiskIndexService.registKpRiskIndex(sample());
		kpRiskIndexService.modifyKpRiskIndex(sample());
		kpRiskIndexProcService.extract(NO, user("user01"), "정상 처리");
		try {
			kpRiskIndexService.modifyKpRiskIndex(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			kpRiskIndexService.removeKpRiskIndex(sample());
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
		assertEquals(10, kpRiskIndexService.retrieveKpRiskIndexList(searchVO).size());
		assertTrue(kpRiskIndexService.retrieveKpRiskIndexListCnt(searchVO) >= 15);
		assertFalse(kpRiskIndexProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(kpRiskIndexProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		kpRiskIndexService.registKpRiskIndex(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = kpRiskIndexBatchJob.exportFile("20220718", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = kpRiskIndexBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 월마감과_해제() throws Exception {
		kpRiskIndexService.registKpRiskIndex(sample());
		int rows = kpRiskIndexProcService.closeMonth("202207", user("user01"));
		assertTrue(rows >= 1);
		// 다음 달은 발생이 없어도 기말이 이월된다
		assertTrue(kpRiskIndexProcService.closeMonth(DtUtil.addYm("202207", 1), user("user01")) >= rows);
		try {
			kpRiskIndexProcService.reopenMonth("202207", user("user01"));
			fail("다음 월이 마감된 상태에서는 풀 수 없다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("다음 월"));
		}
		kpRiskIndexProcService.reopenMonth(DtUtil.addYm("202207", 1), user("user01"));
		kpRiskIndexProcService.reopenMonth("202207", user("user01"));
		assertEquals(rows, kpRiskIndexProcService.closeMonth("202207", user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		KpRiskIndexHistVO vo = new KpRiskIndexHistVO();
		vo.setRiskNo("KRI00002024001");
		vo.setHistSeq("99");
		vo.setRiskNm("리스크명 1");
		vo.setExposureAmt("300000");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("01");
		vo.setAftStatCd("03");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20240606130000");
		vo.setChgIp("10.20.13.230");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpRiskIndexHistService.registKpRiskIndexHist(vo);
		vo.setRiskNm("수정");
		kpRiskIndexHistService.modifyKpRiskIndexHist(vo);
		assertEquals("수정", kpRiskIndexHistService.retrieveKpRiskIndexHist(vo).getRiskNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpRiskIndexHistService.retrieveKpRiskIndexHistListCnt(searchVO);
		assertFalse(kpRiskIndexHistService.retrieveKpRiskIndexHistList(searchVO).isEmpty());
		kpRiskIndexHistService.removeKpRiskIndexHist(vo);
		assertEquals(before - 1, kpRiskIndexHistService.retrieveKpRiskIndexHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		KpRiskIndexNotiVO vo = new KpRiskIndexNotiVO();
		vo.setRiskNo("KRI00002024001");
		vo.setNotiSeq("99");
		vo.setRiskNm("리스크명 1");
		vo.setExposureAmt("300000");
		vo.setNotiChannelCd("02");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20230128105300");
		vo.setReadYn("N");
		vo.setSendResultCd("05");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpRiskIndexNotiService.registKpRiskIndexNoti(vo);
		vo.setRiskNm("수정");
		kpRiskIndexNotiService.modifyKpRiskIndexNoti(vo);
		assertEquals("수정", kpRiskIndexNotiService.retrieveKpRiskIndexNoti(vo).getRiskNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpRiskIndexNotiService.retrieveKpRiskIndexNotiListCnt(searchVO);
		assertFalse(kpRiskIndexNotiService.retrieveKpRiskIndexNotiList(searchVO).isEmpty());
		kpRiskIndexNotiService.removeKpRiskIndexNoti(vo);
		assertEquals(before - 1, kpRiskIndexNotiService.retrieveKpRiskIndexNotiListCnt(searchVO));
	}

	@Test
	public void 월마감_등록_수정_삭제() throws Exception {
		KpRiskIndexMonClsVO vo = new KpRiskIndexMonClsVO();
		vo.setCloseYm("203012");
		vo.setCloseOrgCd("CL00009624");
		vo.setRiskTypeCd("05");
		vo.setOpenCnt("449");
		vo.setOpenAmt("300000");
		vo.setIncAmt("3000000");
		vo.setDecAmt("3000000");
		vo.setCloseCnt("303");
		vo.setCloseAmt("3000000");
		vo.setCloseUserId("user01");
		vo.setCloseDt("20230818");
		vo.setCloseYn("Y");
		vo.setReopenCnt("238");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpRiskIndexMonClsService.registKpRiskIndexMonCls(vo);
		vo.setCloseUserId("수정");
		kpRiskIndexMonClsService.modifyKpRiskIndexMonCls(vo);
		assertEquals("수정", kpRiskIndexMonClsService.retrieveKpRiskIndexMonCls(vo).getCloseUserId());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpRiskIndexMonClsService.retrieveKpRiskIndexMonClsListCnt(searchVO);
		assertFalse(kpRiskIndexMonClsService.retrieveKpRiskIndexMonClsList(searchVO).isEmpty());
		kpRiskIndexMonClsService.removeKpRiskIndexMonCls(vo);
		assertEquals(before - 1, kpRiskIndexMonClsService.retrieveKpRiskIndexMonClsListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		KpRiskIndexErrVO vo = new KpRiskIndexErrVO();
		vo.setRiskNo("KRI00002024001");
		vo.setErrSeq("99");
		vo.setRiskNm("리스크명 1");
		vo.setExposureAmt("1000000");
		vo.setErrCd("ER00008070");
		vo.setErrStepCd("03");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230517145900");
		vo.setRetryCnt("353");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230518");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		kpRiskIndexErrService.registKpRiskIndexErr(vo);
		vo.setRiskNm("수정");
		kpRiskIndexErrService.modifyKpRiskIndexErr(vo);
		assertEquals("수정", kpRiskIndexErrService.retrieveKpRiskIndexErr(vo).getRiskNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = kpRiskIndexErrService.retrieveKpRiskIndexErrListCnt(searchVO);
		assertFalse(kpRiskIndexErrService.retrieveKpRiskIndexErrList(searchVO).isEmpty());
		kpRiskIndexErrService.removeKpRiskIndexErr(vo);
		assertEquals(before - 1, kpRiskIndexErrService.retrieveKpRiskIndexErrListCnt(searchVO));
	}
}
