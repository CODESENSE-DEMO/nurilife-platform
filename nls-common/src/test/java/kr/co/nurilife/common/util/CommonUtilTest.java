package kr.co.nurilife.common.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;
import java.util.Collections;

import org.junit.Test;

public class CommonUtilTest {

	@Test
	public void 금액_변환과_절사() {
		assertEquals(new BigDecimal("1234567"), AmtUtil.toDec("1,234,567"));
		assertEquals(BigDecimal.ZERO, AmtUtil.toDec(" "));
		assertEquals("12340", AmtUtil.floorTenWon(new BigDecimal("12349")).toPlainString());
		assertEquals("33", AmtUtil.applyRate(new BigDecimal("1001"), new BigDecimal("3.3")).toPlainString());
		assertEquals("0.00", AmtUtil.percent(BigDecimal.TEN, BigDecimal.ZERO, 2).toPlainString());
		assertEquals("1000", AmtUtil.toStr(new BigDecimal("1E+3")));
		assertFalse(AmtUtil.isNumber("12A"));
	}

	@Test
	public void 일자_검증과_가산() {
		assertTrue(DtUtil.isDate("20240229"));
		assertFalse(DtUtil.isDate("20230229"));
		assertEquals("20230228", DtUtil.addMonths("20230131", 1));
		assertEquals("202401", DtUtil.addYm("202312", 1));
		assertEquals("20240229", DtUtil.lastDay("202402"));
		assertFalse(DtUtil.isYm("202413"));
		assertFalse(DtUtil.isTime("2460"));
	}

	@Test
	public void 영업일_계산은_주말과_휴일을_건너뛴다() {
		// 2024.05.03(금) 다음 영업일은 05.06(월) 이 대체공휴일이라 05.07(화)
		assertEquals("20240507", DtUtil.addBusinessDays("20240503", 1, Collections.singleton("20240506")));
		assertEquals("20240507", DtUtil.nextBusinessDay("20240504", Collections.singleton("20240506")));
	}

	@Test
	public void 입력값_검증() {
		assertTrue(ValidUtil.isBizNo("123-45-67891"));
		assertFalse(ValidUtil.isBizNo("123-45-67890"));
		assertTrue(ValidUtil.isTelNo("010-1234-5678"));
		assertTrue(ValidUtil.isTelNo("1588-0000"));
		assertFalse(ValidUtil.isTelNo("1234"));
		assertEquals(7, ValidUtil.byteLen("보험A료"));
	}

	@Test
	public void 마스킹() {
		assertEquals("홍*동", MaskUtil.name("홍길동"));
		assertEquals("이*", MaskUtil.name("이산"));
		assertEquals("010-****-5678", MaskUtil.telNo("01012345678"));
		assertEquals("********1234", MaskUtil.acctNo("110-22331234"));
		assertEquals("ab****@x.com", MaskUtil.email("abcdef@x.com"));
		assertEquals("*@x.com", MaskUtil.email("a@x.com"));
	}

	@Test
	public void 비밀번호_해시() {
		String stored = PasswordUtil.hash("nls1234!");
		assertTrue(PasswordUtil.matches("nls1234!", stored));
		assertFalse(PasswordUtil.matches("nls1234", stored));
		assertFalse(PasswordUtil.matches("x", "broken"));
	}
}
