package kr.co.nurilife.sfa.ld.service;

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

/** DB구매 : 검증, 산식, 연계파일, 상태 전이 */
public class LdDbPurchaseRuleTest {

	private static LdDbPurchaseVO sample() {
		LdDbPurchaseVO vo = new LdDbPurchaseVO();
		vo.setPurchaseNo("LDP00002024001");
		vo.setSupplierNm("공급업체명 1");
		vo.setPurchaseDt("20231123");
		vo.setDbTypeCd("05");
		vo.setPurchaseCnt("415");
		vo.setValidCnt("206");
		vo.setUnitPrice("901");
		vo.setPurchaseAmt("373915");
		vo.setExpireDt("20231125");
		vo.setReturnYn("Y");
		vo.setStatCd("01");
		vo.setProcUserId("user01");
		vo.setRmkCn("비고 1");
		return vo;
	}

	@Test
	public void 정상건은_오류가_없다() {
		assertEquals(Collections.emptyList(), LdDbPurchaseValidator.validate(sample()));
	}

	@Test
	public void 번호가_없으면_오류() {
		LdDbPurchaseVO vo = sample();
		vo.setPurchaseNo("");
		assertEquals(1, LdDbPurchaseValidator.validate(vo).size());
	}

	@Test
	public void 없는_일자는_오류() {
		LdDbPurchaseVO vo = sample();
		vo.setPurchaseDt("20230230");
		assertFalse(LdDbPurchaseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_validCnt_purchaseCnt() {
		LdDbPurchaseVO vo = sample();
		vo.setValidCnt(AmtUtil.toStr(AmtUtil.toDec(vo.getPurchaseCnt()).add(BigDecimal.ONE)));
		assertFalse(LdDbPurchaseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_purchaseAmt_purchaseCnt() {
		LdDbPurchaseVO vo = sample();
		vo.setPurchaseAmt(AmtUtil.toStr(AmtUtil.toDec(vo.getPurchaseCnt()).multiply(AmtUtil.toDec(vo.getUnitPrice())).add(BigDecimal.ONE)));
		assertFalse(LdDbPurchaseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 산식계산_purchaseAmt() {
		LdDbPurchaseVO vo = sample();
		vo.setPurchaseAmt("0");
		LdDbPurchaseValidator.calculate(vo);
		assertEquals("373915", vo.getPurchaseAmt());
		assertTrue(LdDbPurchaseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 규칙위반_purchaseDt_expireDt() {
		LdDbPurchaseVO vo = sample();
		vo.setPurchaseDt(DtUtil.addDays(vo.getExpireDt(), 1));
		assertFalse(LdDbPurchaseValidator.validate(vo).isEmpty());
	}

	@Test
	public void 연계파일을_쓰고_읽으면_같다() throws Exception {
		LdDbPurchaseIfRecord record = new LdDbPurchaseIfRecord();
		byte[] file = record.toFile(Arrays.asList(sample(), sample()), "20240102");
		List<LdDbPurchaseVO> list = record.read(new ByteArrayInputStream(file));
		assertEquals(2, list.size());
		assertEquals(LdDbPurchaseIfRecord.LENGTH, record.format(sample()).length);
		assertEquals(sample().getPurchaseNo(), list.get(0).getPurchaseNo());
		assertEquals(sample().getSupplierNm(), list.get(0).getSupplierNm());
		assertEquals(sample().getPurchaseDt(), list.get(0).getPurchaseDt());
		assertEquals(sample().getDbTypeCd(), list.get(0).getDbTypeCd());
		assertEquals(sample().getPurchaseCnt(), list.get(0).getPurchaseCnt());
		assertEquals(sample().getValidCnt(), list.get(0).getValidCnt());
		assertEquals(sample().getUnitPrice(), list.get(0).getUnitPrice());
		assertEquals(sample().getPurchaseAmt(), list.get(0).getPurchaseAmt());
		assertEquals(sample().getExpireDt(), list.get(0).getExpireDt());
		assertEquals(sample().getReturnYn(), list.get(0).getReturnYn());
		assertEquals(sample().getStatCd(), list.get(0).getStatCd());
		assertEquals(sample().getProcUserId(), list.get(0).getProcUserId());
		assertEquals(sample().getRmkCn(), list.get(0).getRmkCn());
	}

	@Test(expected = IOException.class)
	public void 트레일러가_없는_파일은_거부한다() throws Exception {
		byte[] file = new LdDbPurchaseIfRecord().toFile(Collections.singletonList(sample()), "20240102");
		new LdDbPurchaseIfRecord().read(new ByteArrayInputStream(Arrays.copyOf(file, (LdDbPurchaseIfRecord.LENGTH + 1) * 2)));
	}

	@Test
	public void 정상_흐름() {
		String state = LdDbPurchaseFlow.INIT;
		state = LdDbPurchaseFlow.RULE.next("assign", state);
		state = LdDbPurchaseFlow.RULE.next("start", state);
		state = LdDbPurchaseFlow.RULE.next("complete", state);
		assertEquals("04", state);
	}

	@Test(expected = FlowException.class)
	public void 처음부터_마지막_단계로_갈_수_없다() {
		LdDbPurchaseFlow.RULE.next("complete", LdDbPurchaseFlow.INIT);
	}
}
