package kr.co.nurilife.cpt.mb.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 등록기기 : 검증, 산식, 연계파일, 상태 전이 */
public class MbDeviceRuleTest {

	private static MbDeviceVO sample() {
		MbDeviceVO vo = new MbDeviceVO();
		vo.setDeviceNo("MD000002024001");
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
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), MbDeviceValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		MbDeviceVO vo = sample();
		vo.setDeviceNo("");
		assertEquals(1, MbDeviceValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		MbDeviceVO vo = sample();
		vo.setRegistDt("20230230");
		assertFalse(MbDeviceValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_registDt_lastUseDt() {
		MbDeviceVO vo = sample();
		vo.setRegistDt(DtUtil.addDays(vo.getLastUseDt(), 1));
		assertFalse(MbDeviceValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		MbDeviceIfRecord record = new MbDeviceIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<MbDeviceVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(MbDeviceIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getDeviceNo(), list.get(0).getDeviceNo());
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getDeviceNm(), list.get(0).getDeviceNm());
		assertEquals(sample().getOsTypeCd(), list.get(0).getOsTypeCd());
		assertEquals(sample().getAppVer(), list.get(0).getAppVer());
		assertEquals(sample().getRegistDt(), list.get(0).getRegistDt());
		assertEquals(sample().getLastUseDt(), list.get(0).getLastUseDt());
		assertEquals(sample().getPushYn(), list.get(0).getPushYn());
		assertEquals(sample().getBioYn(), list.get(0).getBioYn());
		assertEquals(sample().getFailCnt(), list.get(0).getFailCnt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new MbDeviceIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new MbDeviceIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (MbDeviceIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = MbDeviceFlow.INIT;
		state = MbDeviceFlow.RULE.next("verify", state);
		state = MbDeviceFlow.RULE.next("receive", state);
		state = MbDeviceFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		MbDeviceFlow.RULE.next("complete", MbDeviceFlow.INIT);
	}
}
