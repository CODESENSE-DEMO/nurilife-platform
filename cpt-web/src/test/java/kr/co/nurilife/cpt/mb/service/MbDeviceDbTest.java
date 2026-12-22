package kr.co.nurilife.cpt.mb.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.batch.MbDeviceBatchJob;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.cpt.DbTestBase;

import org.junit.Test;

/** 등록기기 : H2 로 등록/처리/집계 SQL 확인 (테스트마다 롤백) */
public class MbDeviceDbTest extends DbTestBase {

	@Resource(name = "mbDeviceService")
	private MbDeviceService mbDeviceService;

	@Resource(name = "mbDeviceProcService")
	private MbDeviceProcService mbDeviceProcService;

	@Resource(name = "mbDeviceBatchJob")
	private MbDeviceBatchJob mbDeviceBatchJob;

	@Resource(name = "mbDeviceHistService")
	private MbDeviceHistService mbDeviceHistService;

	@Resource(name = "mbDeviceNotiService")
	private MbDeviceNotiService mbDeviceNotiService;

	@Resource(name = "mbDeviceErrService")
	private MbDeviceErrService mbDeviceErrService;

	@Resource(name = "mbDeviceTrgtService")
	private MbDeviceTrgtService mbDeviceTrgtService;

	private static final String NO = "TMD000002024001";

	private MbDeviceVO sample() {
		MbDeviceVO vo = new MbDeviceVO();
		vo.setMemberNo("MM000002024001");
		vo.setDeviceNm("기기명 1");
		vo.setOsTypeCd("03");
		vo.setAppVer("AP00009163");
		vo.setRegistDt("20221102");
		vo.setLastUseDt("20221103");
		vo.setPushYn("Y");
		vo.setBioYn("Y");
		vo.setFailCnt("248");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		vo.setDeviceNo(NO);
		vo.setRegId("user01");
		vo.setUpdId("user01");
		return vo;
	}

	@Test
	public void 등록부터_마지막_단계까지() throws Exception {
		mbDeviceService.registMbDevice(sample());
		mbDeviceProcService.verify(NO, user("user01"), "정상 처리");
		mbDeviceProcService.receive(NO, user("user01"), "정상 처리");
		mbDeviceProcService.complete(NO, user("user01"), "정상 처리");
		assertEquals("04", mbDeviceService.retrieveMbDevice(sample()).getStatCd());
		assertEquals(3, mbDeviceProcService.retrieveHistory(NO).size());
		try {
			mbDeviceProcService.complete(NO, user("user01"), "중복");
			fail("이미 끝난 건은 다시 처리할 수 없다");
		} catch (FlowException e) {
			assertTrue(e.getMessage().contains("처리완료"));
		}
	}

	@Test
	public void 최초상태는_화면값과_무관하게_01() throws Exception {
		MbDeviceVO vo = sample();
		vo.setStatCd("04");
		mbDeviceService.registMbDevice(vo);
		assertEquals("01", mbDeviceService.retrieveMbDevice(sample()).getStatCd());
	}

	@Test
	public void 처리가_시작되면_수정과_삭제를_막는다() throws Exception {
		mbDeviceService.registMbDevice(sample());
		mbDeviceService.modifyMbDevice(sample());
		mbDeviceProcService.verify(NO, user("user01"), "정상 처리");
		try {
			mbDeviceService.modifyMbDevice(sample());
			fail("수정되면 안 된다");
		} catch (BizRuleException e) {
			assertTrue(e.getMessage().contains("수정할 수 없습니다"));
		}
		try {
			mbDeviceService.removeMbDevice(sample());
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
		assertEquals(10, mbDeviceService.retrieveMbDeviceList(searchVO).size());
		assertTrue(mbDeviceService.retrieveMbDeviceListCnt(searchVO) >= 15);
		assertFalse(mbDeviceProcService.retrieveStatusSummary(searchVO).isEmpty());
		assertFalse(mbDeviceProcService.retrieveOverdue("20301231").isEmpty());
	}

	@Test
	public void 내보낸_파일을_다시_등록하면_중복으로_실패한다() throws Exception {
		mbDeviceService.registMbDevice(sample());
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		int count = mbDeviceBatchJob.exportFile("20221102", out).getSuccessCnt();
		assertTrue(count >= 1);
		BatchResult result = mbDeviceBatchJob.importFile(new ByteArrayInputStream(out.toByteArray()));
		assertEquals(count, result.getFailCnt());
	}

	@Test
	public void 대상을_뽑아_일괄처리한다() throws Exception {
		mbDeviceService.registMbDevice(sample());
		BatchResult result = mbDeviceBatchJob.processTarget("20301231");
		assertTrue(result.getSuccessCnt() >= 1);
		assertEquals("02", mbDeviceService.retrieveMbDevice(sample()).getStatCd());
		assertEquals(result.getFailCnt(), mbDeviceProcService.retrieveOpenTarget("20301231").size());
	}

	@Test
	public void 변경이력_등록_수정_삭제() throws Exception {
		MbDeviceHistVO vo = new MbDeviceHistVO();
		vo.setDeviceNo("MD000002024001");
		vo.setHistSeq("99");
		vo.setDeviceNm("기기명 1");
		vo.setRegistDt("20241121");
		vo.setChgTypeCd("02");
		vo.setBefStatCd("04");
		vo.setAftStatCd("04");
		vo.setBefValueCn("변경전값 1");
		vo.setAftValueCn("변경후값 1");
		vo.setChgReasonCn("변경사유 1");
		vo.setChgUserId("user01");
		vo.setChgDt("20241101130000");
		vo.setChgIp("10.20.27.36");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbDeviceHistService.registMbDeviceHist(vo);
		vo.setDeviceNm("수정");
		mbDeviceHistService.modifyMbDeviceHist(vo);
		assertEquals("수정", mbDeviceHistService.retrieveMbDeviceHist(vo).getDeviceNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbDeviceHistService.retrieveMbDeviceHistListCnt(searchVO);
		assertFalse(mbDeviceHistService.retrieveMbDeviceHistList(searchVO).isEmpty());
		mbDeviceHistService.removeMbDeviceHist(vo);
		assertEquals(before - 1, mbDeviceHistService.retrieveMbDeviceHistListCnt(searchVO));
	}

	@Test
	public void 통지_등록_수정_삭제() throws Exception {
		MbDeviceNotiVO vo = new MbDeviceNotiVO();
		vo.setDeviceNo("MD000002024001");
		vo.setNotiSeq("99");
		vo.setDeviceNm("기기명 1");
		vo.setRegistDt("20220724");
		vo.setNotiChannelCd("04");
		vo.setNotiTypeCd("04");
		vo.setRecvUserId("user01");
		vo.setRecvNm("이서연");
		vo.setRecvAddr("수신주소 1");
		vo.setNotiTitleNm("통지제목 1");
		vo.setNotiCn("통지내용 1");
		vo.setSendDt("20220717165900");
		vo.setReadYn("Y");
		vo.setSendResultCd("03");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbDeviceNotiService.registMbDeviceNoti(vo);
		vo.setDeviceNm("수정");
		mbDeviceNotiService.modifyMbDeviceNoti(vo);
		assertEquals("수정", mbDeviceNotiService.retrieveMbDeviceNoti(vo).getDeviceNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbDeviceNotiService.retrieveMbDeviceNotiListCnt(searchVO);
		assertFalse(mbDeviceNotiService.retrieveMbDeviceNotiList(searchVO).isEmpty());
		mbDeviceNotiService.removeMbDeviceNoti(vo);
		assertEquals(before - 1, mbDeviceNotiService.retrieveMbDeviceNotiListCnt(searchVO));
	}

	@Test
	public void 오류_등록_수정_삭제() throws Exception {
		MbDeviceErrVO vo = new MbDeviceErrVO();
		vo.setDeviceNo("MD000002024001");
		vo.setErrSeq("99");
		vo.setDeviceNm("기기명 1");
		vo.setRegistDt("20220627");
		vo.setErrCd("ER00008470");
		vo.setErrStepCd("02");
		vo.setErrNm("오류명 1");
		vo.setErrCn("오류내용 1");
		vo.setErrDt("20220603095900");
		vo.setRetryCnt("28");
		vo.setResolveYn("Y");
		vo.setResolveUserId("user01");
		vo.setResolveCn("조치내용 1");
		vo.setResolveDt("20220615");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbDeviceErrService.registMbDeviceErr(vo);
		vo.setDeviceNm("수정");
		mbDeviceErrService.modifyMbDeviceErr(vo);
		assertEquals("수정", mbDeviceErrService.retrieveMbDeviceErr(vo).getDeviceNm());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbDeviceErrService.retrieveMbDeviceErrListCnt(searchVO);
		assertFalse(mbDeviceErrService.retrieveMbDeviceErrList(searchVO).isEmpty());
		mbDeviceErrService.removeMbDeviceErr(vo);
		assertEquals(before - 1, mbDeviceErrService.retrieveMbDeviceErrListCnt(searchVO));
	}

	@Test
	public void 처리대상_등록_수정_삭제() throws Exception {
		MbDeviceTrgtVO vo = new MbDeviceTrgtVO();
		vo.setExtrDt("20301231");
		vo.setTrgtSeq("99");
		vo.setExtrCondCd("03");
		vo.setTrgtNo("TR00009837");
		vo.setTrgtNm("대상명 1");
		vo.setTrgtAmt("100000");
		vo.setProcYn("Y");
		vo.setTrgtProcDt("20231007");
		vo.setProcResultCd("02");
		vo.setRetryCnt("404");
		vo.setExcludeYn("Y");
		vo.setExcludeReasonCn("제외사유 1");
		vo.setRegId("user01");
		vo.setUpdId("user01");
		mbDeviceTrgtService.registMbDeviceTrgt(vo);
		vo.setTrgtNo("수정");
		mbDeviceTrgtService.modifyMbDeviceTrgt(vo);
		assertEquals("수정", mbDeviceTrgtService.retrieveMbDeviceTrgt(vo).getTrgtNo());
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(5);
		int before = mbDeviceTrgtService.retrieveMbDeviceTrgtListCnt(searchVO);
		assertFalse(mbDeviceTrgtService.retrieveMbDeviceTrgtList(searchVO).isEmpty());
		mbDeviceTrgtService.removeMbDeviceTrgt(vo);
		assertEquals(before - 1, mbDeviceTrgtService.retrieveMbDeviceTrgtListCnt(searchVO));
	}
}
