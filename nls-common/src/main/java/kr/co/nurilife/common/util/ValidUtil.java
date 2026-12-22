package kr.co.nurilife.common.util;

import java.nio.charset.Charset;

/**
 * @Class Name : ValidUtil.java
 * @Description : 입력값 검증 공통
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     박지영        최초생성
 *
 * @author 누리생명 공통개발파트 (박지영)
 * @since 2013.09.02
 * @version 1.0
 */
public final class ValidUtil {

	/** DB(KO16MSWIN949)와 전문의 길이 기준 */
	public static final Charset MS949 = Charset.forName("MS949");

	private static final int[] BIZ_WEIGHT = { 1, 3, 7, 1, 3, 7, 1, 3, 5 };

	private ValidUtil() {
	}

	public static boolean isEmpty(String value) {
		return value == null || value.trim().isEmpty();
	}

	/** 한글 2바이트 기준 길이 */
	public static int byteLen(String value) {
		return value == null ? 0 : value.getBytes(MS949).length;
	}

	public static boolean isDigits(String value) {
		return value != null && value.matches("[0-9]+");
	}

	public static boolean isYn(String value) {
		return "Y".equals(value) || "N".equals(value);
	}

	/** 휴대폰, 지역번호, 대표번호(15xx-xxxx) */
	public static boolean isTelNo(String value) {
		if (value == null) {
			return false;
		}
		String digits = value.replace("-", "");
		return digits.matches("0[0-9]{8,11}") || digits.matches("1[0-9]{7}");
	}

	public static boolean isEmail(String value) {
		return value != null && value.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
	}

	/** 사업자등록번호 검증번호 확인 */
	public static boolean isBizNo(String value) {
		if (value == null) {
			return false;
		}
		String no = value.replace("-", "");
		if (!no.matches("[0-9]{10}")) {
			return false;
		}
		int sum = 0;
		for (int i = 0; i < 9; i++) {
			sum += (no.charAt(i) - '0') * BIZ_WEIGHT[i];
		}
		sum += (no.charAt(8) - '0') * 5 / 10;
		return (10 - sum % 10) % 10 == no.charAt(9) - '0';
	}
}
