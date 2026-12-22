package kr.co.nurilife.cpt.core;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 해약환급금과 약관대출 한도 모의계산 */
public final class SurrenderSimulator {

	/** 해지공제 기간 상한 7년 */
	private static final int MAX_DEDUCT_MONTHS = 84;

	/** 대출한도는 만원 단위로 내린다 */
	private static final int LOAN_UNIT_SCALE = -4;

	private SurrenderSimulator() {
	}

	/**
	 * 해약환급금 = 적립금 - 해지공제. 공제가 더 크면 0
	 * @param acquisitionCost 계약 체결비용 총액
	 */
	public static BigDecimal surrenderValue(BigDecimal reserve, BigDecimal acquisitionCost, int payMonths, int elapsedMonths) {
		return reserve.subtract(deduction(acquisitionCost, payMonths, elapsedMonths)).max(BigDecimal.ZERO);
	}

	/** 해지공제액 : 납입기간(최장 7년) 동안 고르게 줄어든다. 원 미만은 고객에게 유리하게 버린다. */
	public static BigDecimal deduction(BigDecimal acquisitionCost, int payMonths, int elapsedMonths) {
		int period = Math.min(payMonths, MAX_DEDUCT_MONTHS);
		if (period <= 0 || elapsedMonths >= period) {
			return BigDecimal.ZERO;
		}
		return acquisitionCost.multiply(BigDecimal.valueOf(period - Math.max(elapsedMonths, 0)))
				.divide(BigDecimal.valueOf(period), 0, RoundingMode.DOWN);
	}

	/** 약관대출 가능액 = 환급금 × 한도율 - 기존 대출 원리금 */
	public static BigDecimal loanLimit(BigDecimal surrenderValue, BigDecimal limitRate, BigDecimal loanBalance, BigDecimal unpaidInterest) {
		BigDecimal limit = surrenderValue.multiply(limitRate).divide(new BigDecimal("100"), 0, RoundingMode.DOWN);
		return limit.subtract(loanBalance).subtract(unpaidInterest).max(BigDecimal.ZERO).setScale(LOAN_UNIT_SCALE, RoundingMode.DOWN).setScale(0);
	}
}
