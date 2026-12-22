package kr.co.nurilife.fis.core;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/** 유형자산 감가상각. 월별 상각액 목록을 돌려주며 합계는 항상 취득가 - 잔존가다. */
public final class Depreciation {

	private static final int MONTHS = 12;

	private Depreciation() {
	}

	/** 정액법 */
	public static List<BigDecimal> straightLine(BigDecimal cost, BigDecimal residual, int years) {
		check(cost, residual, years);
		BigDecimal total = cost.subtract(residual);
		int months = years * MONTHS;
		BigDecimal monthly = total.divide(BigDecimal.valueOf(months), 0, RoundingMode.DOWN);
		List<BigDecimal> schedule = new ArrayList<BigDecimal>();
		for (int i = 1; i < months; i++) {
			schedule.add(monthly);
		}
		schedule.add(total.subtract(monthly.multiply(BigDecimal.valueOf(months - 1L))));
		return schedule;
	}

	/** 정률법. 상각률 = 1 - (잔존가/취득가)^(1/내용연수), 소수 셋째 자리 반올림 */
	public static List<BigDecimal> decliningBalance(BigDecimal cost, BigDecimal residual, int years) {
		check(cost, residual, years);
		if (residual.signum() == 0) {
			throw new IllegalArgumentException("정률법은 잔존가가 있어야 합니다.");
		}
		BigDecimal rate = rate(cost, residual, years);
		BigDecimal book = cost;
		List<BigDecimal> schedule = new ArrayList<BigDecimal>();
		for (int year = 0; year < years; year++) {
			// 연초 장부가 기준으로 그 해 월 상각액이 정해진다
			BigDecimal monthly = book.multiply(rate).divide(BigDecimal.valueOf(MONTHS), 0, RoundingMode.DOWN);
			for (int m = 0; m < MONTHS; m++) {
				boolean last = year == years - 1 && m == MONTHS - 1;
				BigDecimal amt = last ? book.subtract(residual) : monthly.min(book.subtract(residual));
				schedule.add(amt);
				book = book.subtract(amt);
			}
		}
		return schedule;
	}

	static BigDecimal rate(BigDecimal cost, BigDecimal residual, int years) {
		double r = 1 - Math.pow(residual.doubleValue() / cost.doubleValue(), 1.0 / years);
		return BigDecimal.valueOf(r).setScale(3, RoundingMode.HALF_UP);
	}

	/** 상각 개월수만큼 지난 뒤의 장부가 */
	public static BigDecimal bookValue(BigDecimal cost, List<BigDecimal> schedule, int elapsedMonths) {
		BigDecimal book = cost;
		for (int i = 0; i < Math.min(elapsedMonths, schedule.size()); i++) {
			book = book.subtract(schedule.get(i));
		}
		return book;
	}

	private static void check(BigDecimal cost, BigDecimal residual, int years) {
		if (years <= 0 || cost.signum() <= 0 || residual.signum() < 0 || residual.compareTo(cost) > 0) {
			throw new IllegalArgumentException("취득가/잔존가/내용연수가 올바르지 않습니다.");
		}
	}
}
