package kr.co.nurilife.common.util;

/**
 * @Class Name : MaskUtil.java
 * @Description : 개인정보 마스킹 공통
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2014.02.17     박지영        최초생성
 *
 * @author 누리생명 공통개발파트 (박지영)
 * @since 2014.02.17
 * @version 1.0
 */
public final class MaskUtil {

	private MaskUtil() {
	}

	/** 홍길동 -> 홍*동, 이산 -> 이*, 남궁민수 -> 남**수 */
	public static String name(String value) {
		if (value == null || value.length() < 2) {
			return value;
		}
		if (value.length() == 2) {
			return value.charAt(0) + "*";
		}
		return value.charAt(0) + stars(value.length() - 2) + value.charAt(value.length() - 1);
	}

	/** 010-1234-5678 -> 010-****-5678 */
	public static String telNo(String value) {
		if (value == null) {
			return null;
		}
		String digits = value.replace("-", "");
		if (digits.length() < 8) {
			return stars(digits.length());
		}
		String tail = digits.substring(digits.length() - 4);
		String head = digits.length() == 8 ? "" : digits.substring(0, digits.startsWith("02") ? 2 : 3) + "-";
		return head + "****-" + tail;
	}

	/** 뒤 4자리만 남긴다 */
	public static String acctNo(String value) {
		if (value == null || value.length() <= 4) {
			return value == null ? null : stars(value.length());
		}
		return stars(value.length() - 4) + value.substring(value.length() - 4);
	}

	/** abcdef@x.com -> ab****@x.com */
	public static String email(String value) {
		int at = value == null ? -1 : value.indexOf('@');
		if (at < 0) {
			return value;
		}
		int show = Math.min(2, at - 1);
		return at == 0 ? value : value.substring(0, Math.max(show, 0)) + stars(at - Math.max(show, 0)) + value.substring(at);
	}

	private static String stars(int n) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < n; i++) {
			sb.append('*');
		}
		return sb.toString();
	}
}
