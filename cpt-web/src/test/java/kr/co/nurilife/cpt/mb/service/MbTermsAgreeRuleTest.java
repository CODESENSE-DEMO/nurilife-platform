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

/** 약관동의 : 검증, 산식, 연계파일, 상태 전이 */
public class MbTermsAgreeRuleTest {

	private static MbTermsAgreeVO sample() {
		MbTermsAgreeVO vo = new MbTermsAgreeVO();
		vo.setAgreeNo("MTA00002024001");
		vo.setMemberNo("MM000002024001");
		vo.setMemberNm("이서연");
		vo.setTermsCd("TE0639");
		vo.setTermsVer("TE00001479");
		vo.setAgreeDt("20230707");
		vo.setExpireDt("20230718");
		vo.setRequiredYn("N");
		vo.setAgreeYn("Y");
		vo.setChannelCd("01");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), MbTermsAgreeValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		MbTermsAgreeVO vo = sample();
		vo.setAgreeNo("");
		assertEquals(1, MbTermsAgreeValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		MbTermsAgreeVO vo = sample();
		vo.setAgreeDt("20230230");
		assertFalse(MbTermsAgreeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_agreeDt_expireDt() {
		MbTermsAgreeVO vo = sample();
		vo.setAgreeDt(DtUtil.addDays(vo.getExpireDt(), 1));
		assertFalse(MbTermsAgreeValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		MbTermsAgreeIfRecord record = new MbTermsAgreeIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<MbTermsAgreeVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(MbTermsAgreeIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getAgreeNo(), list.get(0).getAgreeNo());
		assertEquals(sample().getMemberNo(), list.get(0).getMemberNo());
		assertEquals(sample().getMemberNm(), list.get(0).getMemberNm());
		assertEquals(sample().getTermsCd(), list.get(0).getTermsCd());
		assertEquals(sample().getTermsVer(), list.get(0).getTermsVer());
		assertEquals(sample().getAgreeDt(), list.get(0).getAgreeDt());
		assertEquals(sample().getExpireDt(), list.get(0).getExpireDt());
		assertEquals(sample().getRequiredYn(), list.get(0).getRequiredYn());
		assertEquals(sample().getAgreeYn(), list.get(0).getAgreeYn());
		assertEquals(sample().getChannelCd(), list.get(0).getChannelCd());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new MbTermsAgreeIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new MbTermsAgreeIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (MbTermsAgreeIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = MbTermsAgreeFlow.INIT;
		state = MbTermsAgreeFlow.RULE.next("verify", state);
		state = MbTermsAgreeFlow.RULE.next("receive", state);
		state = MbTermsAgreeFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		MbTermsAgreeFlow.RULE.next("complete", MbTermsAgreeFlow.INIT);
	}
}
