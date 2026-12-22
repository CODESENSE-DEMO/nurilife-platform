package kr.co.nurilife.dws.dq.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.batch.DqQualityResultBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 품질점검결과 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class DqQualityResultDbTest extends DbTestBase {

	@Resource(name = "dqQualityResultService")
	private DqQualityResultService dqQualityResultService;

	@Resource(name = "dqQualityResultProcService")
	private DqQualityResultProcService dqQualityResultProcService;

	@Resource(name = "dqQualityResultBatchJob")
	private DqQualityResultBatchJob dqQualityResultBatchJob;

	@Resource(name = "dqQualityResultHistService")
	private DqQualityResultHistService dqQualityResultHistService;

	@Resource(name = "dqQualityResultNotiService")
	private DqQualityResultNotiService dqQualityResultNotiService;

	@Resource(name = "dqQualityResultAtchService")
	private DqQualityResultAtchService dqQualityResultAtchService;

	@Resource(name = "dqQualityResultErrService")
	private DqQualityResultErrService dqQualityResultErrService;

	private static final String NO = "TDQR0000202400";

	private DqQualityResultVO sample() {
		DqQualityResultVO vo = new DqQualityResultVO();
		vo.setDqRuleNo("DQR00002024001");
		vo.setCheckNm("점검명 1");
		vo.setCheckDt("20240410");
		vo.setTotalCnt("114");
		vo.setErrorCnt("57");
		vo.setErrorRate("50");
		vo.setElapsedSec("15");
		vo.setPassYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setDqResultNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		dqQualityResultService.registDqQualityResult(sample());
		dqQualityResultProcService.extract(NO, user("user01"), "정상 처리");
		dqQualityResultProcService.cleanse(NO, user("user01"), "정상 처리");
		dqQualityResultProcService.load(NO, user("user01"), "정상 처리");
		dqQualityResultProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", dqQualityResultService.retrieveDqQualityResult(sample()).getStatCd());
		assertEquals(4, dqQualityResultProcService.retrieveHistory(NO).size());
		try {
			dqQualityResultProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		DqQualityResultVO vo = sample();
		vo.setStatCd("05");
		dqQualityResultService.registDqQualityResult(vo);
		assertEquals("01", dqQualityResultService.retrieveDqQualityResult(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		dqQualityResultService.registDqQualityResult(sample());
		dqQualityResultService.modifyDqQualityResult(sample());
		dqQualityResultProcService.extract(NO, user("user01"), "정상 처리");
		try {
			dqQualityResultService.modifyDqQualityResult(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			dqQualityResultService.removeDqQualityResult(sample());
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
		assertEquals(10, dqQualityResultService.retrieveDqQualityResultList(searchVO).size());
		assertTrue(dqQualityResultService.retrieveDqQualityResultListCnt(searchVO) >= 15);
		assertFalse(dqQualityResultProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(dqQualityResultProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		dqQualityResultService.registDqQualityResult(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = dqQualityResultBatchJob.exportFile("20240410", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = dqQualityResultBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		DqQualityResultHistVO vo = new DqQualityResultHistVO();
		vo.setDqResultNo("DQR00002024001");
		vo.setHistSeq("99");
		vo.setCheckNm("점검명 1");
		vo.setCheckDt("20231027");
		vo.setChgTypeCd("04");
		vo.setBefStatCd("01");
		vo.setAftStatCd("02");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20231002181200");
		vo.setChgIp("10.20.23.178");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dqQualityResultHistService.registDqQualityResultHist(vo);
		vo.setCheckNm("수정");
		dqQualityResultHistService.modifyDqQualityResultHist(vo);
		assertEquals("수정", dqQualityResultHistService.retrieveDqQualityResultHist(vo).getCheckNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dqQualityResultHistService.retrieveDqQualityResultHistListCnt(searchVO);
		assertFalse(dqQualityResultHistService.retrieveDqQualityResultHistList(searchVO).isEmpty());
		dqQualityResultHistService.removeDqQualityResultHist(vo);
		assertEquals(before - 1, dqQualityResultHistService.retrieveDqQualityResultHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		DqQualityResultNotiVO vo = new DqQualityResultNotiVO();
		vo.setDqResultNo("DQR00002024001");
		vo.setNotiSeq("99");
		vo.setCheckNm("점검명 1");
		vo.setCheckDt("20240828");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("05");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240812125000");
		vo.setReadYn("N");
		vo.setSendResultCd("04");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dqQualityResultNotiService.registDqQualityResultNoti(vo);
		vo.setCheckNm("수정");
		dqQualityResultNotiService.modifyDqQualityResultNoti(vo);
		assertEquals("수정", dqQualityResultNotiService.retrieveDqQualityResultNoti(vo).getCheckNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dqQualityResultNotiService.retrieveDqQualityResultNotiListCnt(searchVO);
		assertFalse(dqQualityResultNotiService.retrieveDqQualityResultNotiList(searchVO).isEmpty());
		dqQualityResultNotiService.removeDqQualityResultNoti(vo);
		assertEquals(before - 1, dqQualityResultNotiService.retrieveDqQualityResultNotiListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		DqQualityResultAtchVO vo = new DqQualityResultAtchVO();
		vo.setDqResultNo("DQR00002024001");
		vo.setAtchSeq("99");
		vo.setCheckNm("점검명 1");
		vo.setCheckDt("20220321");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00000257");
		vo.setFileSize("19");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220309");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dqQualityResultAtchService.registDqQualityResultAtch(vo);
		vo.setCheckNm("수정");
		dqQualityResultAtchService.modifyDqQualityResultAtch(vo);
		assertEquals("수정", dqQualityResultAtchService.retrieveDqQualityResultAtch(vo).getCheckNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dqQualityResultAtchService.retrieveDqQualityResultAtchListCnt(searchVO);
		assertFalse(dqQualityResultAtchService.retrieveDqQualityResultAtchList(searchVO).isEmpty());
		dqQualityResultAtchService.removeDqQualityResultAtch(vo);
		assertEquals(before - 1, dqQualityResultAtchService.retrieveDqQualityResultAtchListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		DqQualityResultErrVO vo = new DqQualityResultErrVO();
		vo.setDqResultNo("DQR00002024001");
		vo.setErrSeq("99");
		vo.setCheckNm("점검명 1");
		vo.setCheckDt("20241215");
		vo.setErrCd("ER00003824");
		vo.setErrStepCd("03");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20241205114100");
		vo.setRetryCnt("113");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20241219");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		dqQualityResultErrService.registDqQualityResultErr(vo);
		vo.setCheckNm("수정");
		dqQualityResultErrService.modifyDqQualityResultErr(vo);
		assertEquals("수정", dqQualityResultErrService.retrieveDqQualityResultErr(vo).getCheckNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = dqQualityResultErrService.retrieveDqQualityResultErrListCnt(searchVO);
		assertFalse(dqQualityResultErrService.retrieveDqQualityResultErrList(searchVO).isEmpty());
		dqQualityResultErrService.removeDqQualityResultErr(vo);
		assertEquals(before - 1, dqQualityResultErrService.retrieveDqQualityResultErrListCnt(searchVO));
	}
}
