package kr.co.nurilife.nbs.cmm.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * CmmUtil 단위 테스트 (2017 품질개선 TF 작성)
 */
public class CmmUtilTest {

	@Test
	public void testGetInsAge() {
		// 만 40세 5개월 30일 -> 40세, 만 40세 6개월 -> 41세
		assertEquals(40, CmmUtil.getInsAge("19800315", "20200914"));
		assertEquals(41, CmmUtil.getInsAge("19800315", "20200915"));
		assertEquals(0, CmmUtil.getInsAge("", "20200915"));
	}

	@Test
	public void testGetManAge() {
		assertEquals(39, CmmUtil.getManAge("19800315", "20200314"));
		assertEquals(40, CmmUtil.getManAge("19800315", "20200315"));
	}

	@Test
	public void testMaskJumin() {
		assertEquals("900101-1******", CmmUtil.maskJumin("900101-1234567"));
		assertEquals("", CmmUtil.maskJumin(null));
	}

	@Test
	public void testJumin() {
		assertTrue(CmmUtil.isValidJumin("840210-1000019"));
		assertFalse(CmmUtil.isValidJumin("840210-1234567"));
		assertEquals("19840210", CmmUtil.getBirthFromJumin("840210-1000019"));
		assertEquals("1", CmmUtil.getSexFromJumin("840210-1000019"));
	}

	@Test
	public void testNumber() {
		assertEquals(12340L, CmmUtil.truncUnit(12345L, 10));
		assertEquals("1,234,567", CmmUtil.formatMoney(1234567L));
		assertEquals("일억이천삼백사십오만", CmmUtil.numberToKorean(123450000L));
		assertEquals(0, CmmUtil.toInt("abc"));
		assertEquals(1500L, CmmUtil.toLong("1,500"));
	}

	@Test
	public void testDate() {
		assertEquals("20240301", CmmUtil.addDays("20240229", 1));
		assertEquals("20240229", CmmUtil.getLastDayOfMonth("202402"));
		assertEquals(91, CmmUtil.diffDays("20240101", "20240401"));
		assertTrue(CmmUtil.isHoliday("20240917"));
		assertEquals("20240919", CmmUtil.getNextBizDay("20240916"));
	}

	@Test
	public void testMask() {
		assertEquals("홍*동", CmmUtil.maskName("홍길동"));
		assertEquals("010-****-5678", CmmUtil.maskPhone("010-1234-5678"));
	}
}
