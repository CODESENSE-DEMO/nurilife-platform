package kr.co.nurilife.dws.st.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.batch.StSourceFileBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.dws.DbTestBase;

import org.junit.Test;

/** 원천파일 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class StSourceFileDbTest extends DbTestBase {

	@Resource(name = "stSourceFileService")
	private StSourceFileService stSourceFileService;

	@Resource(name = "stSourceFileProcService")
	private StSourceFileProcService stSourceFileProcService;

	@Resource(name = "stSourceFileBatchJob")
	private StSourceFileBatchJob stSourceFileBatchJob;

	@Resource(name = "stSourceFileHistService")
	private StSourceFileHistService stSourceFileHistService;

	@Resource(name = "stSourceFileReconService")
	private StSourceFileReconService stSourceFileReconService;

	@Resource(name = "stSourceFileErrService")
	private StSourceFileErrService stSourceFileErrService;

	@Resource(name = "stSourceFileAtchService")
	private StSourceFileAtchService stSourceFileAtchService;

	private static final String NO = "TSSF0000202400";

	private StSourceFileVO sample() {
		StSourceFileVO vo = new StSourceFileVO();
		vo.setFileNm("파일명 1");
		vo.setSrcSysCd("SR2623");
		vo.setReceiveDt("20220828");
		vo.setLineCnt("133");
		vo.setFileSize("2");
		vo.setChecksumVal("체크섬 1");
		vo.setEncodingCd("03");
		vo.setLayoutVer("LA00004361");
		vo.setCompressYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setSrcFileNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		stSourceFileService.registStSourceFile(sample());
		stSourceFileProcService.extract(NO, user("user01"), "정상 처리");
		stSourceFileProcService.cleanse(NO, user("user01"), "정상 처리");
		stSourceFileProcService.load(NO, user("user01"), "정상 처리");
		stSourceFileProcService.verify(NO, user("user01"), "정상 처리");
		assertEquals("05", stSourceFileService.retrieveStSourceFile(sample()).getStatCd());
		assertEquals(4, stSourceFileProcService.retrieveHistory(NO).size());
		try {
			stSourceFileProcService.verify(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("검증완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		StSourceFileVO vo = sample();
		vo.setStatCd("05");
		stSourceFileService.registStSourceFile(vo);
		assertEquals("01", stSourceFileService.retrieveStSourceFile(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		stSourceFileService.registStSourceFile(sample());
		stSourceFileService.modifyStSourceFile(sample());
		stSourceFileProcService.extract(NO, user("user01"), "정상 처리");
		try {
			stSourceFileService.modifyStSourceFile(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			stSourceFileService.removeStSourceFile(sample());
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
		assertEquals(10, stSourceFileService.retrieveStSourceFileList(searchVO).size());
		assertTrue(stSourceFileService.retrieveStSourceFileListCnt(searchVO) >= 15);
		assertFalse(stSourceFileProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(stSourceFileProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		stSourceFileService.registStSourceFile(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = stSourceFileBatchJob.exportFile("20220828", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = stSourceFileBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		stSourceFileService.registStSourceFile(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		stSourceFileBatchJob.exportFile("20220828", out);
		assertEquals(0, stSourceFileBatchJob.reconcileFile("20220828", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(stSourceFileProcService.reconcile("20220828", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		StSourceFileHistVO vo = new StSourceFileHistVO();
		vo.setSrcFileNo("SSF00002024001");
		vo.setHistSeq("99");
		vo.setFileNm("파일명 1");
		vo.setReceiveDt("20220910");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("03");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220925100500");
		vo.setChgIp("10.20.30.23");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stSourceFileHistService.registStSourceFileHist(vo);
		vo.setFileNm("수정");
		stSourceFileHistService.modifyStSourceFileHist(vo);
		assertEquals("수정", stSourceFileHistService.retrieveStSourceFileHist(vo).getFileNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stSourceFileHistService.retrieveStSourceFileHistListCnt(searchVO);
		assertFalse(stSourceFileHistService.retrieveStSourceFileHistList(searchVO).isEmpty());
		stSourceFileHistService.removeStSourceFileHist(vo);
		assertEquals(before - 1, stSourceFileHistService.retrieveStSourceFileHistListCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		StSourceFileReconVO vo = new StSourceFileReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR9186");
		vo.setSrcCnt("286");
		vo.setSrcAmt("100000");
		vo.setTgtCnt("98");
		vo.setTgtAmt("100000");
		vo.setDiffCnt("239");
		vo.setDiffAmt("300000");
		vo.setReconStatCd("02");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stSourceFileReconService.registStSourceFileRecon(vo);
		vo.setDiffReasonCn("수정");
		stSourceFileReconService.modifyStSourceFileRecon(vo);
		assertEquals("수정", stSourceFileReconService.retrieveStSourceFileRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stSourceFileReconService.retrieveStSourceFileReconListCnt(searchVO);
		assertFalse(stSourceFileReconService.retrieveStSourceFileReconList(searchVO).isEmpty());
		stSourceFileReconService.removeStSourceFileRecon(vo);
		assertEquals(before - 1, stSourceFileReconService.retrieveStSourceFileReconListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		StSourceFileErrVO vo = new StSourceFileErrVO();
		vo.setSrcFileNo("SSF00002024001");
		vo.setErrSeq("99");
		vo.setFileNm("파일명 1");
		vo.setReceiveDt("20230508");
		vo.setErrCd("ER00006150");
		vo.setErrStepCd("04");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20230506122600");
		vo.setRetryCnt("110");
		vo.setResolveYn("N");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20230503");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stSourceFileErrService.registStSourceFileErr(vo);
		vo.setFileNm("수정");
		stSourceFileErrService.modifyStSourceFileErr(vo);
		assertEquals("수정", stSourceFileErrService.retrieveStSourceFileErr(vo).getFileNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stSourceFileErrService.retrieveStSourceFileErrListCnt(searchVO);
		assertFalse(stSourceFileErrService.retrieveStSourceFileErrList(searchVO).isEmpty());
		stSourceFileErrService.removeStSourceFileErr(vo);
		assertEquals(before - 1, stSourceFileErrService.retrieveStSourceFileErrListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		StSourceFileAtchVO vo = new StSourceFileAtchVO();
		vo.setSrcFileNo("SSF00002024001");
		vo.setAtchSeq("99");
		vo.setFileNm("파일명 1");
		vo.setReceiveDt("20220106");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00003640");
		vo.setFileSize("22");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220122");
		vo.setDelYn("N");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		stSourceFileAtchService.registStSourceFileAtch(vo);
		vo.setFileNm("수정");
		stSourceFileAtchService.modifyStSourceFileAtch(vo);
		assertEquals("수정", stSourceFileAtchService.retrieveStSourceFileAtch(vo).getFileNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = stSourceFileAtchService.retrieveStSourceFileAtchListCnt(searchVO);
		assertFalse(stSourceFileAtchService.retrieveStSourceFileAtchList(searchVO).isEmpty());
		stSourceFileAtchService.removeStSourceFileAtch(vo);
		assertEquals(before - 1, stSourceFileAtchService.retrieveStSourceFileAtchListCnt(searchVO));
	}
}
