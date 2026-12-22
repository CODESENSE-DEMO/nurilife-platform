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
import kr.co.nurilife.common.util.DtUtil;

import org.junit.Test;

/** 세금계산서 : 검증, 산식, 연계파일, 상태 전이 */
public class TxTaxInvoiceRuleTest {

	private static TxTaxInvoiceVO sample() {
		TxTaxInvoiceVO vo = new TxTaxInvoiceVO();
		vo.setInvoiceNo("TTI00002024001");
		vo.setWriteDt("20220708");
		vo.setSendDt("20220723");
		vo.setSupplierBizNo("579-93-15087");
		vo.setBuyerBizNo("184-08-57919");
		vo.setBuyerNm("매입자명 1");
		vo.setSupplyAmt("3000000");
		vo.setTaxAmt("300000");
		vo.setInvoiceTypeCd("03");
		vo.setNtsAprvNo("NT00003685");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), TxTaxInvoiceValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		TxTaxInvoiceVO vo = sample();
		vo.setInvoiceNo("");
		assertEquals(1, TxTaxInvoiceValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		TxTaxInvoiceVO vo = sample();
		vo.setWriteDt("20230230");
		assertFalse(TxTaxInvoiceValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_taxAmt_supplyAmt() {
		TxTaxInvoiceVO vo = sample();
		vo.setTaxAmt(AmtUtil.toStr(AmtUtil.divide(AmtUtil.toDec(vo.getSupplyAmt()), new BigDecimal("10"), 0).add(BigDecimal.ONE)));
		assertFalse(TxTaxInvoiceValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_taxAmt() {
		TxTaxInvoiceVO vo = sample();
		vo.setTaxAmt("0");
		TxTaxInvoiceValidator.calculate(vo);
		assertEquals("300000", vo.getTaxAmt());
		assertTrue(TxTaxInvoiceValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_writeDt_sendDt() {
		TxTaxInvoiceVO vo = sample();
		vo.setWriteDt(DtUtil.addDays(vo.getSendDt(), 1));
		assertFalse(TxTaxInvoiceValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		TxTaxInvoiceIfRecord record = new TxTaxInvoiceIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<TxTaxInvoiceVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(TxTaxInvoiceIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getInvoiceNo(), list.get(0).getInvoiceNo());
		assertEquals(sample().getWriteDt(), list.get(0).getWriteDt());
		assertEquals(sample().getSendDt(), list.get(0).getSendDt());
		assertEquals(sample().getSupplierBizNo(), list.get(0).getSupplierBizNo());
		assertEquals(sample().getBuyerBizNo(), list.get(0).getBuyerBizNo());
		assertEquals(sample().getBuyerNm(), list.get(0).getBuyerNm());
		assertEquals(sample().getSupplyAmt(), list.get(0).getSupplyAmt());
		assertEquals(sample().getTaxAmt(), list.get(0).getTaxAmt());
		assertEquals(sample().getInvoiceTypeCd(), list.get(0).getInvoiceTypeCd());
		assertEquals(sample().getNtsAprvNo(), list.get(0).getNtsAprvNo());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new TxTaxInvoiceIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new TxTaxInvoiceIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (TxTaxInvoiceIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = TxTaxInvoiceFlow.INIT;
		state = TxTaxInvoiceFlow.RULE.next("requestAprv", state);
		state = TxTaxInvoiceFlow.RULE.next("approve", state);
		state = TxTaxInvoiceFlow.RULE.next("post", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		TxTaxInvoiceFlow.RULE.next("post", TxTaxInvoiceFlow.INIT);
	}
}
