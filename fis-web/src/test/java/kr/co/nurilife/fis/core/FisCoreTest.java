package kr.co.nurilife.fis.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import org.junit.Test;

public class FisCoreTest {

	private static BigDecimal won(String v) {
		return new BigDecimal(v);
	}

	private static BigDecimal sum(List<BigDecimal> list) {
		BigDecimal total = BigDecimal.ZERO;
		for (BigDecimal v : list) {
			total = total.add(v);
		}
		return total;
	}

	@Test
	public void 대차가_안맞으면_차액을_알려준다() {
		List<String> errors = SlipBalance.check(Arrays.asList(new SlipLine("1010", "HQ", "D", won("1000")), new SlipLine("4010", "HQ", "C", won("900"))));
		assertEquals(1, errors.size());
		assertTrue(errors.get(0).contains("100"));
	}

	@Test
	public void 조직간_차액은_본지점_계정으로_맞춘다() {
		List<SlipLine> lines = Arrays.asList(new SlipLine("1010", "HQ", "D", won("1000")), new SlipLine("4010", "B1", "C", won("1000")));
		assertEquals(2, SlipBalance.orgGap(lines).size());
		List<SlipLine> settled = SlipBalance.settleInterOrg(lines, "1990");
		assertEquals(4, settled.size());
		assertTrue(SlipBalance.orgGap(settled).isEmpty());
		assertTrue(SlipBalance.check(settled).isEmpty());
	}

	@Test
	public void 정액법은_마지막_달에_단수를_정리한다() {
		List<BigDecimal> s = Depreciation.straightLine(won("1000000"), won("1000"), 5);
		assertEquals(60, s.size());
		assertEquals(won("16650"), s.get(0));
		assertEquals(won("999000"), sum(s));
	}

	@Test
	public void 정률법은_갈수록_줄고_잔존가에서_끝난다() {
		List<BigDecimal> s = Depreciation.decliningBalance(won("10000000"), won("500000"), 5);
		assertEquals("0.451", Depreciation.rate(won("10000000"), won("500000"), 5).toPlainString());
		assertTrue(s.get(0).compareTo(s.get(12)) > 0);
		assertEquals(won("500000"), Depreciation.bookValue(won("10000000"), s, 60));
	}

	@Test
	public void 신계약비는_최장_7년() {
		assertEquals(won("500000"), DacAmortization.accumulated(won("1000000"), 240, 42));
		assertEquals(won("1000000"), DacAmortization.accumulated(won("1000000"), 240, 84));
		assertEquals(won("100000"), DacAmortization.monthly(won("1200000"), 12, 3, false));
		assertEquals(won("1000000"), DacAmortization.monthly(won("1200000"), 12, 3, true));
	}

	@Test
	public void 진전계수로_IBNR을_추산한다() {
		ChainLadder cl = new ChainLadder(new BigDecimal[][] { { won("1000"), won("1500"), won("1650") }, { won("1100"), won("1650") }, { won("1200") } });
		assertEquals(0, won("1.5").compareTo(cl.developmentFactor(0)));
		assertEquals(0, won("1.1").compareTo(cl.developmentFactor(1)));
		assertEquals(won("1980"), cl.ultimate(2));
		// 0 + 165 + 780 - 개별추산 100
		assertEquals(won("845"), cl.ibnr(won("100")));
	}

	@Test(expected = IllegalArgumentException.class)
	public void 삼각형이_아니면_거부한다() {
		new ChainLadder(new BigDecimal[][] { { won("1") }, { won("1") } });
	}
}
