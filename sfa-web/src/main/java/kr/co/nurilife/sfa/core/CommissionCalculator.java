package kr.co.nurilife.sfa.core;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** 모집수수료 분급과 환수 */
public class CommissionCalculator {

	/** 초년도 수수료 한도 : 월보험료의 12배 */
	private static final BigDecimal FIRST_YEAR_LIMIT = new BigDecimal("12");
	private static final BigDecimal HUNDRED = new BigDecimal("100");
	private static final int FIRST_YEAR_MONTHS = 12;

	/** 유지개월 상한 -> 환수율(%) */
	private final TreeMap<Integer, BigDecimal> clawbackRates = new TreeMap<Integer, BigDecimal>();

	public CommissionCalculator(Map<Integer, BigDecimal> clawbackRates) {
		this.clawbackRates.putAll(clawbackRates);
	}

	/**
	 * 월별 지급표를 만든다. 첫 달 선지급 뒤 나머지를 고르게 나누고, 단수는 마지막 달에 붙인다.
	 * 초년도 합계가 한도를 넘으면 첫 달을 깎고 깎인 만큼 2차년도 첫 달로 넘긴다.
	 */
	public List<BigDecimal> schedule(BigDecimal monthlyPrem, BigDecimal totalComm, BigDecimal upfrontRate, int months) {
		if (months < 1) {
			throw new IllegalArgumentException("분급 개월수가 올바르지 않습니다. " + months);
		}
		BigDecimal upfront = months == 1 ? totalComm : totalComm.multiply(upfrontRate).divide(HUNDRED, 0, RoundingMode.DOWN);
		List<BigDecimal> list = new ArrayList<BigDecimal>();
		list.add(upfront);
		if (months > 1) {
			BigDecimal rest = totalComm.subtract(upfront);
			BigDecimal each = rest.divide(BigDecimal.valueOf(months - 1L), 0, RoundingMode.DOWN);
			for (int i = 1; i < months - 1; i++) {
				list.add(each);
			}
			list.add(rest.subtract(each.multiply(BigDecimal.valueOf(months - 2L))));
		}
		return capFirstYear(list, monthlyPrem.multiply(FIRST_YEAR_LIMIT));
	}

	private List<BigDecimal> capFirstYear(List<BigDecimal> list, BigDecimal limit) {
		BigDecimal firstYear = BigDecimal.ZERO;
		for (int i = 0; i < Math.min(FIRST_YEAR_MONTHS, list.size()); i++) {
			firstYear = firstYear.add(list.get(i));
		}
		BigDecimal over = firstYear.subtract(limit);
		if (over.signum() <= 0) {
			return list;
		}
		if (list.size() <= FIRST_YEAR_MONTHS || over.compareTo(list.get(0)) > 0) {
			throw new IllegalArgumentException("초년도 수수료 한도(" + limit.toPlainString() + "원)를 지킬 수 없는 분급 조건입니다.");
		}
		list.set(0, list.get(0).subtract(over));
		list.set(FIRST_YEAR_MONTHS, list.get(FIRST_YEAR_MONTHS).add(over));
		return list;
	}

	/** 해지 시 환수액. 유지개월이 마지막 구간을 넘으면 환수하지 않는다. */
	public BigDecimal clawback(BigDecimal paidComm, int keepMonths) {
		Map.Entry<Integer, BigDecimal> rate = clawbackRates.ceilingEntry(keepMonths);
		return rate == null ? BigDecimal.ZERO : paidComm.multiply(rate.getValue()).divide(HUNDRED, 0, RoundingMode.DOWN);
	}
}
