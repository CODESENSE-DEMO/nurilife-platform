package kr.co.nurilife.sfa.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

public class SfaCoreTest {

	private static BigDecimal won(String v) {
		return new BigDecimal(v);
	}

	private static CommissionCalculator calculator() {
		Map<Integer, BigDecimal> rates = new HashMap<Integer, BigDecimal>();
		rates.put(1, won("100"));
		rates.put(6, won("70"));
		rates.put(12, won("40"));
		return new CommissionCalculator(rates);
	}

	private static BigDecimal sum(List<BigDecimal> list, int to) {
		BigDecimal total = BigDecimal.ZERO;
		for (BigDecimal v : list.subList(0, to)) {
			total = total.add(v);
		}
		return total;
	}

	@Test
	public void 분급표_합계는_총수수료와_같다() {
		List<BigDecimal> s = calculator().schedule(won("100000"), won("1000000"), won("30"), 24);
		assertEquals(24, s.size());
		assertEquals(won("300000"), s.get(0));
		assertEquals(won("1000000"), sum(s, 24));
	}

	@Test
	public void 초년도_한도를_넘으면_2차년도로_넘긴다() {
		List<BigDecimal> s = calculator().schedule(won("100000"), won("1500000"), won("70"), 24);
		assertEquals(won("1200000"), sum(s, 12));
		assertEquals(won("1500000"), sum(s, 24));
	}

	@Test(expected = IllegalArgumentException.class)
	public void 일년안에_다_주면서_한도를_넘을_수_없다() {
		calculator().schedule(won("100000"), won("1300000"), won("50"), 12);
	}

	@Test
	public void 유지개월에_따라_환수율이_낮아진다() {
		CommissionCalculator c = calculator();
		assertEquals(won("500000"), c.clawback(won("500000"), 1));
		assertEquals(won("350000"), c.clawback(won("500000"), 2));
		assertEquals(won("200000"), c.clawback(won("500000"), 12));
		assertEquals(BigDecimal.ZERO, c.clawback(won("500000"), 13));
	}

	@Test
	public void 같은_지역에서_여유있는_설계사부터() {
		LeadAssigner assigner = new LeadAssigner(Arrays.asList(new LeadAssigner.Agent("A1", "02", 2, 1), new LeadAssigner.Agent("A2", "02", 10, 1),
				new LeadAssigner.Agent("A3", "051", 1, 0)));
		Map<String, String> leads = new LinkedHashMap<String, String>();
		leads.put("L1", "02");
		leads.put("L2", "051");
		leads.put("L3", "051");
		Map<String, String> result = assigner.assign(leads);
		assertEquals("A2", result.get("L1"));
		assertEquals("A3", result.get("L2"));
		// 부산 설계사가 찼으므로 다른 지역에서 여유있는 사람
		assertEquals("A2", result.get("L3"));
	}

	@Test
	public void 모두_차면_배정하지_않는다() {
		LeadAssigner assigner = new LeadAssigner(Arrays.asList(new LeadAssigner.Agent("A1", "02", 1, 1)));
		assertNull(assigner.assign(java.util.Collections.singletonMap("L1", "02")).get("L1"));
	}
}
