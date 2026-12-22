package kr.co.nurilife.common.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @Class Name : AmtUtil.java
 * @Description : 금액 계산 공통 (VO 의 문자열 금액을 BigDecimal 로 다룬다)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     김성훈        최초생성
 *
 * @author 누리생명 공통개발파트 (김성훈)
 * @since 2012.04.09
 * @version 1.0
 */
public final class AmtUtil {

	private static final BigDecimal HUNDRED = new BigDecimal("100");

	private AmtUtil() {
	}

	/** 빈 값은 0, 콤마는 제거한다. 숫자가 아니면 NumberFormatException. */
	public static BigDecimal toDec(String value) {
		if (value == null || value.trim().isEmpty()) {
			return BigDecimal.ZERO;
		}
		return new BigDecimal(value.trim().replace(",", ""));
	}

	/** 숫자로 변환 가능한지 (빈 값은 false) */
	public static boolean isNumber(String value) {
		if (value == null || value.trim().isEmpty()) {
			return false;
		}
		try {
			toDec(value);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	/** 지수 표기 없는 문자열 */
	public static String toStr(BigDecimal value) {
		if (value.signum() == 0) {
			return "0";
		}
		return value.stripTrailingZeros().toPlainString();
	}

	/** 원 미만 절사 */
	public static BigDecimal floorWon(BigDecimal value) {
		return value.setScale(0, RoundingMode.DOWN);
	}

	/** 10원 미만 절사 (세액, 보험료 고지 단위) */
	public static BigDecimal floorTenWon(BigDecimal value) {
		return value.setScale(-1, RoundingMode.DOWN).setScale(0);
	}

	/** 비율(%) 적용 후 원 미만 절사 */
	public static BigDecimal applyRate(BigDecimal amt, BigDecimal ratePercent) {
		return floorWon(amt.multiply(ratePercent).divide(HUNDRED, 10, RoundingMode.HALF_UP));
	}

	/** part / total * 100. total 이 0 이면 0 */
	public static BigDecimal percent(BigDecimal part, BigDecimal total, int scale) {
		if (total.signum() == 0) {
			return BigDecimal.ZERO.setScale(scale);
		}
		return part.multiply(HUNDRED).divide(total, scale, RoundingMode.HALF_UP);
	}

	/** 0 나눗셈이면 0 을 돌려주는 나눗셈 (scale 자리 아래 절사) */
	public static BigDecimal divide(BigDecimal value, BigDecimal divisor, int scale) {
		return divisor.signum() == 0 ? BigDecimal.ZERO : value.divide(divisor, scale, RoundingMode.DOWN);
	}

	/** 천단위 콤마 */
	public static String format(String value) {
		return String.format("%,d", floorWon(toDec(value)).toBigInteger());
	}
}
