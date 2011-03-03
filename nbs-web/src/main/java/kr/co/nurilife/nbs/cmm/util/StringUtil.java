package kr.co.nurilife.nbs.cmm.util;

/**
 * @Class Name : StringUtil.java
 * @Description : 문자열 유틸 (1차 구축 공통팀 작성)
 *                ※ 2014년 이후 신규 개발은 CmmUtil 사용. 기존 화면 호환을 위해 유지.
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     김성훈        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
public class StringUtil {

	private StringUtil() {
	}

	public static boolean isEmpty(String str) {
		return str == null || str.length() == 0;
	}

	public static boolean isNotEmpty(String str) {
		return !isEmpty(str);
	}

	public static String nvl(String str) {
		return str == null ? "" : str;
	}

	public static String nvl(String str, String def) {
		return isEmpty(str) ? def : str;
	}

	public static String trim(String str) {
		return str == null ? null : str.trim();
	}

	/**
	 * 왼쪽 채움 (문자 수 기준)
	 */
	public static String lpad(String str, int len, char pad) {
		String s = nvl(str);
		StringBuffer sb = new StringBuffer();
		for (int i = s.length(); i < len; i++) {
			sb.append(pad);
		}
		return sb.append(s).toString();
	}

	/**
	 * 오른쪽 채움 (문자 수 기준)
	 */
	public static String rpad(String str, int len, char pad) {
		StringBuffer sb = new StringBuffer(nvl(str));
		while (sb.length() < len) {
			sb.append(pad);
		}
		return sb.toString();
	}

	/**
	 * 숫자만 추출
	 */
	public static String getNumber(String str) {
		if (str == null) {
			return "";
		}
		return str.replaceAll("[^0-9]", "");
	}

	/**
	 * 금액 콤마
	 */
	public static String formatComma(String num) {
		if (isEmpty(num)) {
			return "0";
		}
		try {
			return new java.text.DecimalFormat("#,###").format(Long.parseLong(getNumber(num)));
		} catch (NumberFormatException e) {
			return num;
		}
	}

	/**
	 * 주민번호 뒷자리 마스킹 (900101-1******)
	 */
	public static String maskJumin(String jumin) {
		if (jumin == null || jumin.length() < 8) {
			return jumin;
		}
		return jumin.substring(0, 8) + "******";
	}

	/**
	 * 이름 마스킹 (홍*동)
	 */
	public static String maskName(String name) {
		if (name == null || name.length() < 2) {
			return name;
		}
		if (name.length() == 2) {
			return name.charAt(0) + "*";
		}
		StringBuffer sb = new StringBuffer();
		sb.append(name.charAt(0));
		for (int i = 1; i < name.length() - 1; i++) {
			sb.append('*');
		}
		sb.append(name.charAt(name.length() - 1));
		return sb.toString();
	}

	/**
	 * HTML 특수문자 치환
	 */
	public static String escapeHtml(String str) {
		if (str == null) {
			return "";
		}
		return str.replaceAll("&", "&amp;").replaceAll("<", "&lt;").replaceAll(">", "&gt;").replaceAll("\"", "&quot;");
	}
}
