package kr.co.nurilife.dws.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

public class DwsCoreTest {

	private static BigDecimal dec(String v) {
		return new BigDecimal(v);
	}

	@Test
	public void 산식_우선순위와_괄호() {
		Map<String, BigDecimal> v = new HashMap<String, BigDecimal>();
		v.put("신계약건수", dec("200"));
		v.put("철회건수", dec("10"));
		KpiFormula f = new KpiFormula("(신계약건수 - 철회건수) / 신계약건수 * 100");
		assertEquals(0, dec("95").compareTo(f.eval(v)));
		assertEquals(2, f.getVariables().size());
		assertEquals(0, dec("-5").compareTo(new KpiFormula("1 + 2 * -3").eval(v)));
		v.put("신계약건수", BigDecimal.ZERO);
		assertEquals(0, f.eval(v).signum());
	}

	@Test
	public void 잘못된_산식은_저장전에_걸러진다() {
		for (String expr : Arrays.asList("", "1 +", "(1 + 2", "1 2", "a $ b", "1.2.3")) {
			try {
				new KpiFormula(expr);
				fail(expr);
			} catch (IllegalArgumentException e) {
				assertTrue(e.getMessage().contains("산식 오류"));
			}
		}
	}

	@Test
	public void 십삼회차_유지율은_보험료_기준() {
		List<Persistency.Contract> list = Arrays.asList(new Persistency.Contract("20230110", null, dec("100000")),
				new Persistency.Contract("20230115", "20230801", dec("50000")), new Persistency.Contract("20230120", "20240120", dec("50000")),
				new Persistency.Contract("20230210", null, dec("999999")));
		assertEquals("75.00", Persistency.rate(list, "202401", 13).toPlainString());
		assertEquals("0.00", Persistency.rate(list, "202501", 13).toPlainString());
	}

	@Test
	public void 스냅샷_비교() {
		Map<String, Map<String, String>> before = new HashMap<String, Map<String, String>>();
		before.put("1", Collections.singletonMap("NM", "가"));
		before.put("2", Collections.singletonMap("NM", "나"));
		Map<String, Map<String, String>> after = new HashMap<String, Map<String, String>>();
		after.put("2", Collections.singletonMap("NM", "다"));
		after.put("3", Collections.singletonMap("NM", "라"));
		SnapshotDiff diff = new SnapshotDiff(before, after);
		assertEquals(Collections.singleton("3"), diff.getAdded());
		assertEquals(Collections.singleton("1"), diff.getRemoved());
		assertEquals(Collections.singleton("NM"), diff.getChanged().get("2"));
		assertFalse(diff.isSame());
		assertTrue(new SnapshotDiff(before, before).isSame());
	}
}
