package kr.co.nurilife.sfa.ld.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;

import org.junit.Test;

/** 가망고객 : 검증, 산식, 연계파일, 상태 전이 */
public class LdLeadRuleTest {

	private static LdLeadVO sample() {
		LdLeadVO vo = new LdLeadVO();
		vo.setLeadNo("LL000002024001");
		vo.setLeadNm("박도윤");
		vo.setMobileNo("010-4828-3777");
		vo.setBirthDt("20231108");
		vo.setSexCd("4");
		vo.setSourceCd("05");
		vo.setInterestProdCd("IN744");
		vo.setExpectPremAmt("500000");
		vo.setAgentCd("AG003292");
		vo.setAgreeYn("Y");
		vo.setAgreeExpireDt("20231124");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), LdLeadValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		LdLeadVO vo = sample();
		vo.setLeadNo("");
		assertEquals(1, LdLeadValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		LdLeadVO vo = sample();
		vo.setBirthDt("20230230");
		assertFalse(LdLeadValidator.validate(vo).isEmpty());
	}


	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		LdLeadIfRecord record = new LdLeadIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<LdLeadVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(LdLeadIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getLeadNo(), list.get(0).getLeadNo());
		assertEquals(sample().getLeadNm(), list.get(0).getLeadNm());
		assertEquals(sample().getMobileNo(), list.get(0).getMobileNo());
		assertEquals(sample().getBirthDt(), list.get(0).getBirthDt());
		assertEquals(sample().getSexCd(), list.get(0).getSexCd());
		assertEquals(sample().getSourceCd(), list.get(0).getSourceCd());
		assertEquals(sample().getInterestProdCd(), list.get(0).getInterestProdCd());
		assertEquals(sample().getExpectPremAmt(), list.get(0).getExpectPremAmt());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getAgreeYn(), list.get(0).getAgreeYn());
		assertEquals(sample().getAgreeExpireDt(), list.get(0).getAgreeExpireDt());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new LdLeadIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new LdLeadIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (LdLeadIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = LdLeadFlow.INIT;
		state = LdLeadFlow.RULE.next("assign", state);
		state = LdLeadFlow.RULE.next("start", state);
		state = LdLeadFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		LdLeadFlow.RULE.next("complete", LdLeadFlow.INIT);
	}
}
