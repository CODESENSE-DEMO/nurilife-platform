package kr.co.nurilife.sfa.ed.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.batch.EdLicenseBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.sfa.DbTestBase;

import org.junit.Test;

/** 판매자격 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class EdLicenseDbTest extends DbTestBase {

	@Resource(name = "edLicenseService")
	private EdLicenseService edLicenseService;

	@Resource(name = "edLicenseProcService")
	private EdLicenseProcService edLicenseProcService;

	@Resource(name = "edLicenseBatchJob")
	private EdLicenseBatchJob edLicenseBatchJob;

	@Resource(name = "edLicenseHistService")
	private EdLicenseHistService edLicenseHistService;

	@Resource(name = "edLicenseNotiService")
	private EdLicenseNotiService edLicenseNotiService;

	@Resource(name = "edLicenseTrgtService")
	private EdLicenseTrgtService edLicenseTrgtService;

	@Resource(name = "edLicenseAtchService")
	private EdLicenseAtchService edLicenseAtchService;

	private static final String NO = "TEL000002024001";

	private EdLicenseVO sample() {
		EdLicenseVO vo = new EdLicenseVO();
		vo.setAgentCd("AG001416");
		vo.setAgentNm("박도윤");
		vo.setLicenseTypeCd("02");
		vo.setAcquireDt("20220103");
		vo.setExpireDt("20220117");
		vo.setIssueOrgNm("발급기관명 1");
		vo.setRenewCnt("27");
		vo.setVariableYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setLicenseNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		edLicenseService.registEdLicense(sample());
		edLicenseProcService.assign(NO, user("user01"), "정상 처리");
		edLicenseProcService.start(NO, user("user01"), "정상 처리");
		edLicenseProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", edLicenseService.retrieveEdLicense(sample()).getStatCd());
		assertEquals(3, edLicenseProcService.retrieveHistory(NO).size());
		try {
			edLicenseProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		EdLicenseVO vo = sample();
		vo.setStatCd("04");
		edLicenseService.registEdLicense(vo);
		assertEquals("01", edLicenseService.retrieveEdLicense(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		edLicenseService.registEdLicense(sample());
		edLicenseService.modifyEdLicense(sample());
		edLicenseProcService.assign(NO, user("user01"), "정상 처리");
		try {
			edLicenseService.modifyEdLicense(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			edLicenseService.removeEdLicense(sample());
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
		assertEquals(10, edLicenseService.retrieveEdLicenseList(searchVO).size());
		assertTrue(edLicenseService.retrieveEdLicenseListCnt(searchVO) >= 15);
		assertFalse(edLicenseProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(edLicenseProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		edLicenseService.registEdLicense(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = edLicenseBatchJob.exportFile("20220103", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = edLicenseBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		edLicenseService.registEdLicense(sample());
		BatchResult result = edLicenseBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", edLicenseService.retrieveEdLicense(sample()).getStatCd());
		assertEquals(result.getFailCnt(), edLicenseProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		EdLicenseHistVO vo = new EdLicenseHistVO();
		vo.setLicenseNo("EL000002024001");
		vo.setHistSeq("99");
		vo.setAgentNm("김민준");
		vo.setAcquireDt("20220509");
		vo.setChgTypeCd("01");
		vo.setBefStatCd("01");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20220507181100");
		vo.setChgIp("10.20.18.237");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edLicenseHistService.registEdLicenseHist(vo);
		vo.setAgentNm("수정");
		edLicenseHistService.modifyEdLicenseHist(vo);
		assertEquals("수정", edLicenseHistService.retrieveEdLicenseHist(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edLicenseHistService.retrieveEdLicenseHistListCnt(searchVO);
		assertFalse(edLicenseHistService.retrieveEdLicenseHistList(searchVO).isEmpty());
		edLicenseHistService.removeEdLicenseHist(vo);
		assertEquals(before - 1, edLicenseHistService.retrieveEdLicenseHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		EdLicenseNotiVO vo = new EdLicenseNotiVO();
		vo.setLicenseNo("EL000002024001");
		vo.setNotiSeq("99");
		vo.setAgentNm("박도윤");
		vo.setAcquireDt("20240428");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("01");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20240410181700");
		vo.setReadYn("Y");
		vo.setSendResultCd("04");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edLicenseNotiService.registEdLicenseNoti(vo);
		vo.setAgentNm("수정");
		edLicenseNotiService.modifyEdLicenseNoti(vo);
		assertEquals("수정", edLicenseNotiService.retrieveEdLicenseNoti(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edLicenseNotiService.retrieveEdLicenseNotiListCnt(searchVO);
		assertFalse(edLicenseNotiService.retrieveEdLicenseNotiList(searchVO).isEmpty());
		edLicenseNotiService.removeEdLicenseNoti(vo);
		assertEquals(before - 1, edLicenseNotiService.retrieveEdLicenseNotiListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		EdLicenseTrgtVO vo = new EdLicenseTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("02");
		vo.setTrgtNo("TR00001387");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("300000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20230519");
		vo.setProcResultCd("01");
		vo.setRetryCnt("470");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edLicenseTrgtService.registEdLicenseTrgt(vo);
		vo.setTrgtNo("수정");
		edLicenseTrgtService.modifyEdLicenseTrgt(vo);
		assertEquals("수정", edLicenseTrgtService.retrieveEdLicenseTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edLicenseTrgtService.retrieveEdLicenseTrgtListCnt(searchVO);
		assertFalse(edLicenseTrgtService.retrieveEdLicenseTrgtList(searchVO).isEmpty());
		edLicenseTrgtService.removeEdLicenseTrgt(vo);
		assertEquals(before - 1, edLicenseTrgtService.retrieveEdLicenseTrgtListCnt(searchVO));
	}

	@Test
	public void 첨부_등록_수정_삭제() throws Exception {
		EdLicenseAtchVO vo = new EdLicenseAtchVO();
		vo.setLicenseNo("EL000002024001");
		vo.setAtchSeq("99");
		vo.setAgentNm("최지우");
		vo.setAcquireDt("20220728");
		vo.setAtchTypeCd("05");
		vo.setAtchFileId("user01");
		vo.setOrignlFileNm("원파일명 1");
		vo.setFileExtsn("FI00007040");
		vo.setFileSize("25");
		vo.setUploadUserId("user01");
		vo.setUploadDt("20220708");
		vo.setDelYn("Y");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		edLicenseAtchService.registEdLicenseAtch(vo);
		vo.setAgentNm("수정");
		edLicenseAtchService.modifyEdLicenseAtch(vo);
		assertEquals("수정", edLicenseAtchService.retrieveEdLicenseAtch(vo).getAgentNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = edLicenseAtchService.retrieveEdLicenseAtchListCnt(searchVO);
		assertFalse(edLicenseAtchService.retrieveEdLicenseAtchList(searchVO).isEmpty());
		edLicenseAtchService.removeEdLicenseAtch(vo);
		assertEquals(before - 1, edLicenseAtchService.retrieveEdLicenseAtchListCnt(searchVO));
	}
}
