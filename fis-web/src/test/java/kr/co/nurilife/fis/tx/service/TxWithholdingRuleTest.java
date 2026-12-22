package kr.co.nurilife.fis.tx.service;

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

/** 원천세 : 검증, 산식, 연계파일, 상태 전이 */
public class TxWithholdingRuleTest {

	private static TxWithholdingVO sample() {
		TxWithholdingVO vo = new TxWithholdingVO();
		vo.setWithholdNo("TW000002024001");
		vo.setPayYm("202208");
		vo.setIncomeTypeCd("02");
		vo.setEarnerNo("EA00002258");
		vo.setEarnerNm("김민준");
		vo.setIncomeAmt("3000000");
		vo.setTaxRate("7.5");
		vo.setIncomeTaxAmt("225000");
		vo.setLocalTaxAmt("22500");
		vo.setReportDt("20220814");
		vo.setResidentYn("N");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), TxWithholdingValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		TxWithholdingVO vo = sample();
		vo.setWithholdNo("");
		assertEquals(1, TxWithholdingValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		TxWithholdingVO vo = sample();
		vo.setReportDt("20230230");
		assertFalse(TxWithholdingValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_incomeTaxAmt_incomeAmt() {
		TxWithholdingVO vo = sample();
		vo.setIncomeTaxAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getIncomeAmt()).multiply(AmtUtil.toDec(vo.getTaxRate())), new BigDecimal("100"), 0).add(BigDecimal.ONE)));
		assertFalse(TxWithholdingValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_incomeTaxAmt() {
		TxWithholdingVO vo = sample();
		vo.setIncomeTaxAmt("0");
		TxWithholdingValidator.calculate(vo);
		assertEquals("225000", vo.getIncomeTaxAmt());
		assertTrue(TxWithholdingValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_localTaxAmt_incomeTaxAmt() {
		TxWithholdingVO vo = sample();
		vo.setLocalTaxAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getIncomeTaxAmt()), new BigDecimal("10"), 0).add(BigDecimal.ONE)));
		assertFalse(TxWithholdingValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_localTaxAmt() {
		TxWithholdingVO vo = sample();
		vo.setLocalTaxAmt("0");
		TxWithholdingValidator.calculate(vo);
		assertEquals("22500", vo.getLocalTaxAmt());
		assertTrue(TxWithholdingValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		TxWithholdingIfRecord record = new TxWithholdingIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<TxWithholdingVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(TxWithholdingIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getWithholdNo(), list.get(0).getWithholdNo());
		assertEquals(sample().getPayYm(), list.get(0).getPayYm());
		assertEquals(sample().getIncomeTypeCd(), list.get(0).getIncomeTypeCd());
		assertEquals(sample().getEarnerNo(), list.get(0).getEarnerNo());
		assertEquals(sample().getEarnerNm(), list.get(0).getEarnerNm());
		assertEquals(sample().getIncomeAmt(), list.get(0).getIncomeAmt());
		assertEquals(sample().getTaxRate(), list.get(0).getTaxRate());
		assertEquals(sample().getIncomeTaxAmt(), list.get(0).getIncomeTaxAmt());
		assertEquals(sample().getLocalTaxAmt(), list.get(0).getLocalTaxAmt());
		assertEquals(sample().getReportDt(), list.get(0).getReportDt());
		assertEquals(sample().getResidentYn(), list.get(0).getResidentYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new TxWithholdingIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new TxWithholdingIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (TxWithholdingIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = TxWithholdingFlow.INIT;
		state = TxWithholdingFlow.RULE.next("requestAprv", state);
		state = TxWithholdingFlow.RULE.next("approve", state);
		state = TxWithholdingFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		TxWithholdingFlow.RULE.next("post", TxWithholdingFlow.INIT);
	}
}
