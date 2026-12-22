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

/** 부가세신고 : 검증, 산식, 연계파일, 상태 전이 */
public class TxVatReportRuleTest {

	private static TxVatReportVO sample() {
		TxVatReportVO vo = new TxVatReportVO();
		vo.setVatReportNo("TVR00002024001");
		vo.setVatYy("2022");
		vo.setVatTermCd("1");
		vo.setReportDt("20220610");
		vo.setSalesAmt("300000");
		vo.setPurchaseAmt("1000000");
		vo.setSalesTaxAmt("2500000");
		vo.setPurchaseTaxAmt("1000000");
		vo.setPayTaxAmt("1500000");
		vo.setTaxOfficeNm("관할세무서명 1");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), TxVatReportValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		TxVatReportVO vo = sample();
		vo.setVatReportNo("");
		assertEquals(1, TxVatReportValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		TxVatReportVO vo = sample();
		vo.setReportDt("20230230");
		assertFalse(TxVatReportValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_payTaxAmt_salesTaxAmt() {
		TxVatReportVO vo = sample();
		vo.setPayTaxAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getSalesTaxAmt()).subtract(AmtUtil.toDec(vo.getPurchaseTaxAmt())).add(BigDecimal.ONE)));
		assertFalse(TxVatReportValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_payTaxAmt() {
		TxVatReportVO vo = sample();
		vo.setPayTaxAmt("0");
		TxVatReportValidator.calculate(vo);
		assertEquals("1500000", vo.getPayTaxAmt());
		assertTrue(TxVatReportValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		TxVatReportIfRecord record = new TxVatReportIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<TxVatReportVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(TxVatReportIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getVatReportNo(), list.get(0).getVatReportNo());
		assertEquals(sample().getVatYy(), list.get(0).getVatYy());
		assertEquals(sample().getVatTermCd(), list.get(0).getVatTermCd());
		assertEquals(sample().getReportDt(), list.get(0).getReportDt());
		assertEquals(sample().getSalesAmt(), list.get(0).getSalesAmt());
		assertEquals(sample().getPurchaseAmt(), list.get(0).getPurchaseAmt());
		assertEquals(sample().getSalesTaxAmt(), list.get(0).getSalesTaxAmt());
		assertEquals(sample().getPurchaseTaxAmt(), list.get(0).getPurchaseTaxAmt());
		assertEquals(sample().getPayTaxAmt(), list.get(0).getPayTaxAmt());
		assertEquals(sample().getTaxOfficeNm(), list.get(0).getTaxOfficeNm());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new TxVatReportIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new TxVatReportIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (TxVatReportIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = TxVatReportFlow.INIT;
		state = TxVatReportFlow.RULE.next("requestAprv", state);
		state = TxVatReportFlow.RULE.next("approve", state);
		state = TxVatReportFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		TxVatReportFlow.RULE.next("post", TxVatReportFlow.INIT);
	}
}
