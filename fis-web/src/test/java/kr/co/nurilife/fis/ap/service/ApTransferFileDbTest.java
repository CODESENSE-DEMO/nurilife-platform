package kr.co.nurilife.fis.ap.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.batch.ApTransferFileBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.fis.DbTestBase;

import org.junit.Test;

/** 이체파일 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class ApTransferFileDbTest extends DbTestBase {

	@Resource(name = "apTransferFileService")
	private ApTransferFileService apTransferFileService;

	@Resource(name = "apTransferFileProcService")
	private ApTransferFileProcService apTransferFileProcService;

	@Resource(name = "apTransferFileBatchJob")
	private ApTransferFileBatchJob apTransferFileBatchJob;

	@Resource(name = "apTransferFileHistService")
	private ApTransferFileHistService apTransferFileHistService;

	@Resource(name = "apTransferFileReconService")
	private ApTransferFileReconService apTransferFileReconService;

	@Resource(name = "apTransferFileErrService")
	private ApTransferFileErrService apTransferFileErrService;

	@Resource(name = "apTransferFileNotiService")
	private ApTransferFileNotiService apTransferFileNotiService;

	private static final String NO = "TATF0000202400";

	private ApTransferFileVO sample() {
		ApTransferFileVO vo = new ApTransferFileVO();
		vo.setTransferDt("20220310");
		vo.setBankCd("359");
		vo.setFileNm("파일명 1");
		vo.setTotCnt("628");
		vo.setTotAmt("1000000");
		vo.setNormCnt("185");
		vo.setNormAmt("500000");
		vo.setErrCnt("443");
		vo.setSendYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setTransferNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		apTransferFileService.insertApTransferFile(sample());
		apTransferFileProcService.requestAprv(NO, user("user01"), "정상 처리");
		apTransferFileProcService.approve(NO, user("user02"), "정상 처리");
		apTransferFileProcService.post(NO, user("user01"), "정상 처리");
		assertEquals("04", apTransferFileService.selectApTransferFile(sample()).getStatCd());
		assertEquals(3, apTransferFileProcService.retrieveHistory(NO).size());
		try {
			apTransferFileProcService.post(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("전기완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		ApTransferFileVO vo = sample();
		vo.setStatCd("04");
		apTransferFileService.insertApTransferFile(vo);
		assertEquals("01", apTransferFileService.selectApTransferFile(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		apTransferFileService.insertApTransferFile(sample());
		apTransferFileService.updateApTransferFile(sample());
		apTransferFileProcService.requestAprv(NO, user("user01"), "정상 처리");
		try {
			apTransferFileService.updateApTransferFile(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			apTransferFileService.deleteApTransferFile(sample());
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
		assertEquals(10, apTransferFileService.selectApTransferFileList(searchVO).size());
		assertTrue(apTransferFileService.selectApTransferFileListTotCnt(searchVO) >= 15);
		assertFalse(apTransferFileProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(apTransferFileProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		apTransferFileService.insertApTransferFile(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = apTransferFileBatchJob.exportFile("20220310", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = apTransferFileBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test(expected = BizRuleException.class)
	public void 본인_요청건은_본인이_승인할_수_없다() throws Exception {
		apTransferFileService.insertApTransferFile(sample());
		apTransferFileProcService.requestAprv(NO, user("user01"), null);
		apTransferFileProcService.approve(NO, user("user01"), null);
	}

	@Test
	public void 원천파일과_대사한다() throws Exception {
		apTransferFileService.insertApTransferFile(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		apTransferFileBatchJob.exportFile("20220310", out);
		assertEquals(0, apTransferFileBatchJob.reconcileFile("20220310", "NBS", new ByteArrayInputStream(out.toByteArray())).getFailCnt());
		assertFalse(apTransferFileProcService.reconcile("20220310", "NBS", 0, BigDecimal.ZERO, user("user01")));
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		ApTransferFileHistVO vo = new ApTransferFileHistVO();
		vo.setTransferNo("ATF00002024001");
		vo.setHistSeq("99");
		vo.setFileNm("파일명 1");
		vo.setTotAmt("100000");
		vo.setChgTypeCd("05");
		vo.setBefStatCd("01");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220316100300");
		vo.setChgIp("10.20.7.7");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apTransferFileHistService.insertApTransferFileHist(vo);
		vo.setFileNm("수정");
		apTransferFileHistService.updateApTransferFileHist(vo);
		assertEquals("수정", apTransferFileHistService.selectApTransferFileHist(vo).getFileNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apTransferFileHistService.selectApTransferFileHistListTotCnt(searchVO);
		assertFalse(apTransferFileHistService.selectApTransferFileHistList(searchVO).isEmpty());
		apTransferFileHistService.deleteApTransferFileHist(vo);
		assertEquals(before - 1, apTransferFileHistService.selectApTransferFileHistListTotCnt(searchVO));
	}

	@Test
	public void 대사_등록_수정_삭제() throws Exception {
		ApTransferFileReconVO vo = new ApTransferFileReconVO();
		vo.setReconDt("20301231");
		vo.setReconSeq("99");
		vo.setSrcSysCd("SR5476");
		vo.setSrcCnt("435");
		vo.setSrcAmt("500000");
		vo.setTgtCnt("345");
		vo.setTgtAmt("100000");
		vo.setDiffCnt("248");
		vo.setDiffAmt("500000");
		vo.setReconStatCd("03");
		vo.setDiffReasonCn("차이사유 1");
		vo.setReconUserId("user01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apTransferFileReconService.insertApTransferFileRecon(vo);
		vo.setDiffReasonCn("수정");
		apTransferFileReconService.updateApTransferFileRecon(vo);
		assertEquals("수정", apTransferFileReconService.selectApTransferFileRecon(vo).getDiffReasonCn());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apTransferFileReconService.selectApTransferFileReconListTotCnt(searchVO);
		assertFalse(apTransferFileReconService.selectApTransferFileReconList(searchVO).isEmpty());
		apTransferFileReconService.deleteApTransferFileRecon(vo);
		assertEquals(before - 1, apTransferFileReconService.selectApTransferFileReconListTotCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		ApTransferFileErrVO vo = new ApTransferFileErrVO();
		vo.setTransferNo("ATF00002024001");
		vo.setErrSeq("99");
		vo.setFileNm("파일명 1");
		vo.setTotAmt("500000");
		vo.setErrCd("ER00003435");
		vo.setErrStepCd("01");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20241108104300");
		vo.setRetryCnt("81");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20241126");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apTransferFileErrService.insertApTransferFileErr(vo);
		vo.setFileNm("수정");
		apTransferFileErrService.updateApTransferFileErr(vo);
		assertEquals("수정", apTransferFileErrService.selectApTransferFileErr(vo).getFileNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apTransferFileErrService.selectApTransferFileErrListTotCnt(searchVO);
		assertFalse(apTransferFileErrService.selectApTransferFileErrList(searchVO).isEmpty());
		apTransferFileErrService.deleteApTransferFileErr(vo);
		assertEquals(before - 1, apTransferFileErrService.selectApTransferFileErrListTotCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		ApTransferFileNotiVO vo = new ApTransferFileNotiVO();
		vo.setTransferNo("ATF00002024001");
		vo.setNotiSeq("99");
		vo.setFileNm("파일명 1");
		vo.setTotAmt("100000");
		vo.setNotiChannelCd("05");
		vo.setNotiTypeCd("03");
		vo.setRecvUserId("user01");
		vo.setRecvNm("최지우");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240503152200");
		vo.setReadYn("N");
		vo.setSendResultCd("01");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		apTransferFileNotiService.insertApTransferFileNoti(vo);
		vo.setFileNm("수정");
		apTransferFileNotiService.updateApTransferFileNoti(vo);
		assertEquals("수정", apTransferFileNotiService.selectApTransferFileNoti(vo).getFileNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = apTransferFileNotiService.selectApTransferFileNotiListTotCnt(searchVO);
		assertFalse(apTransferFileNotiService.selectApTransferFileNotiList(searchVO).isEmpty());
		apTransferFileNotiService.deleteApTransferFileNoti(vo);
		assertEquals(before - 1, apTransferFileNotiService.selectApTransferFileNotiListTotCnt(searchVO));
	}
}
