package kr.co.nurilife.fis.core;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 지급보험금 진전추이(chain ladder)로 IBNR 을 추산한다.
 * triangle[i][j] = i 사고연도의 j 경과연도까지 누적 지급액. 아래로 갈수록 한 칸씩 짧다.
 */
public class ChainLadder {

	private static final int SCALE = 6;

	private final BigDecimal[][] triangle;
	private final BigDecimal[] factors;

	public ChainLadder(BigDecimal[][] triangle) {
		int n = triangle.length;
		for (int i = 0; i < n; i++) {
			if (triangle[i].length != n - i) {
				throw new IllegalArgumentException((i + 1) + "번째 사고연도의 경과연도 수가 올바르지 않습니다.");
			}
		}
		this.triangle = triangle;
		this.factors = new BigDecimal[Math.max(n - 1, 0)];
		for (int j = 0; j < factors.length; j++) {
			factors[j] = factor(j);
		}
	}

	/** j → j+1 경과 진전계수 (금액 가중평균) */
	private BigDecimal factor(int j) {
		BigDecimal from = BigDecimal.ZERO;
		BigDecimal to = BigDecimal.ZERO;
		for (int i = 0; i < triangle.length - 1 - j; i++) {
			from = from.add(triangle[i][j]);
			to = to.add(triangle[i][j + 1]);
		}
		return from.signum() == 0 ? BigDecimal.ONE : to.divide(from, SCALE, RoundingMode.HALF_UP);
	}

	public BigDecimal developmentFactor(int j) {
		return factors[j];
	}

	/** 사고연도별 최종 손해액 */
	public BigDecimal ultimate(int accidentYear) {
		BigDecimal value = latestPaid(accidentYear);
		for (int j = triangle[accidentYear].length - 1; j < factors.length; j++) {
			value = value.multiply(factors[j]);
		}
		return value.setScale(0, RoundingMode.HALF_UP);
	}

	public BigDecimal latestPaid(int accidentYear) {
		return triangle[accidentYear][triangle[accidentYear].length - 1];
	}

	/** 전체 IBNR = 최종손해액 - 기지급액 - 개별추산액. 음수면 0 */
	public BigDecimal ibnr(BigDecimal caseReserve) {
		BigDecimal total = caseReserve.negate();
		for (int i = 0; i < triangle.length; i++) {
			total = total.add(ultimate(i)).subtract(latestPaid(i));
		}
		return total.max(BigDecimal.ZERO);
	}
}
