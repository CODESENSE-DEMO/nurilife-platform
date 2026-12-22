package kr.co.nurilife.fis.core;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 신계약비 이연상각 (정액) */
public final class DacAmortization {

	/** 최장 상각기간 7년 */
	static final int MAX_MONTHS = 84;

	private DacAmortization() {
	}

	/** 상각기간은 납입기간과 7년 중 짧은 쪽 */
	public static int amortMonths(int payMonths) {
		if (payMonths <= 0) {
			throw new IllegalArgumentException("납입기간이 올바르지 않습니다. " + payMonths);
		}
		return Math.min(payMonths, MAX_MONTHS);
	}

	/** 경과월까지의 누적 상각액 */
	public static BigDecimal accumulated(BigDecimal deferAmt, int payMonths, int elapsedMonths) {
		int months = amortMonths(payMonths);
		if (elapsedMonths >= months) {
			return deferAmt;
		}
		return deferAmt.multiply(BigDecimal.valueOf(Math.max(elapsedMonths, 0))).divide(BigDecimal.valueOf(months), 0, RoundingMode.DOWN);
	}

	/** 당월 상각액. 해지된 계약은 남은 금액을 한 번에 상각한다. */
	public static BigDecimal monthly(BigDecimal deferAmt, int payMonths, int elapsedMonths, boolean terminated) {
		BigDecimal before = accumulated(deferAmt, payMonths, elapsedMonths - 1);
		BigDecimal after = terminated ? deferAmt : accumulated(deferAmt, payMonths, elapsedMonths);
		return after.subtract(before);
	}
}
