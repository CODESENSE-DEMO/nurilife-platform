package kr.co.nurilife.sfa.pf.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.util.AmtUtil;

import org.junit.Test;

/** 모집수수료 : 검증, 산식, 연계파일, 상태 전이 */
public class PfCommissionRuleTest {

	private static PfCommissionVO sample() {
		PfCommissionVO vo = new PfCommissionVO();
		vo.setCommNo("PC000002024001");
		vo.setCommYm("202410");
		vo.setAgentCd("AG009296");
		vo.setAgentNm("최지우");
		vo.setContNo("CO00003356");
		vo.setCommTypeCd("05");
		vo.setBasePremAmt("2500000");
		vo.setCommRate("3.7");
		vo.setCommAmt("92500");
		vo.setPayDt("20241021");
		vo.setClawbackYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), PfCommissionValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		PfCommissionVO vo = sample();
		vo.setCommNo("");
		assertEquals(1, PfCommissionValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		PfCommissionVO vo = sample();
		vo.setPayDt("20230230");
		assertFalse(PfCommissionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_commAmt_basePremAmt() {
		PfCommissionVO vo = sample();
		vo.setCommAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getBasePremAmt()).multiply(AmtUtil.toDec(vo.getCommRate())), new BigDecimal("100"), 0).add(BigDecimal.ONE)));
		assertFalse(PfCommissionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_commAmt() {
		PfCommissionVO vo = sample();
		vo.setCommAmt("0");
		PfCommissionValidator.calculate(vo);
		assertEquals("92500", vo.getCommAmt());
		assertTrue(PfCommissionValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		PfCommissionIfRecord record = new PfCommissionIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<PfCommissionVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(PfCommissionIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getCommNo(), list.get(0).getCommNo());
		assertEquals(sample().getCommYm(), list.get(0).getCommYm());
		assertEquals(sample().getAgentCd(), list.get(0).getAgentCd());
		assertEquals(sample().getAgentNm(), list.get(0).getAgentNm());
		assertEquals(sample().getContNo(), list.get(0).getContNo());
		assertEquals(sample().getCommTypeCd(), list.get(0).getCommTypeCd());
		assertEquals(sample().getBasePremAmt(), list.get(0).getBasePremAmt());
		assertEquals(sample().getCommRate(), list.get(0).getCommRate());
		assertEquals(sample().getCommAmt(), list.get(0).getCommAmt());
		assertEquals(sample().getPayDt(), list.get(0).getPayDt());
		assertEquals(sample().getClawbackYn(), list.get(0).getClawbackYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new PfCommissionIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new PfCommissionIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (PfCommissionIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = PfCommissionFlow.INIT;
		state = PfCommissionFlow.RULE.next("assign", state);
		state = PfCommissionFlow.RULE.next("start", state);
		state = PfCommissionFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		PfCommissionFlow.RULE.next("complete", PfCommissionFlow.INIT);
	}
}
