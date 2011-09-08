package kr.co.nurilife.nbs.extif;

import java.nio.charset.Charset;

/**
 * @Class Name : IfFieldUtil.java
 * @Description : 고정길이 전문 필드 처리 (대외기관 전문은 EUC-KR, 한글 2byte)
 * <pre>
 * AN : 왼쪽 정렬, 오른쪽 공백 채움
 * N  : 오른쪽 정렬, 왼쪽 0 채움 (숫자 외 문자는 제거)
 * </pre>
 */
public final class IfFieldUtil {

	public static final Charset CHARSET = Charset.forName("EUC-KR");

	private IfFieldUtil() {
	}

	/**
	 * 문자 필드. 바이트 기준으로 자르고 공백으로 채운다. 한글이 잘리면 그 글자는 버린다.
	 */
	public static void putAN(byte[] b, int pos, int len, String val) {
		byte[] src = val == null ? new byte[0] : val.getBytes(CHARSET);
		int n = Math.min(src.length, len);
		if (n < src.length && n > 0 && (src[n - 1] & 0x80) != 0) {
			int hi = 0;
			for (int i = 0; i < n; i++) {
				hi = (src[i] & 0x80) != 0 ? hi + 1 : 0;
			}
			if (hi % 2 == 1) {
				n--;
			}
		}
		System.arraycopy(src, 0, b, pos, n);
		for (int i = n; i < len; i++) {
			b[pos + i] = ' ';
		}
	}

	/**
	 * 문자 필드 (2011 1차 구축 버전). 협회(KLIA) 전문은 아직 이 메서드를 쓴다.
	 */
	public static void putANOld(byte[] b, int pos, int len, String val) {
		String s = val == null ? "" : val;
		StringBuilder sb = new StringBuilder(s);
		while (sb.length() < len) {
			sb.append(' ');
		}
		byte[] src = sb.toString().getBytes(CHARSET);
		System.arraycopy(src, 0, b, pos, Math.min(src.length, len));
	}

	/**
	 * 숫자 필드. 0 으로 채운다.
	 */
	public static void putN(byte[] b, int pos, int len, String val) {
		String digits = val == null ? "" : val.replaceAll("[^0-9]", "");
		if (digits.length() > len) {
			digits = digits.substring(digits.length() - len);
		}
		StringBuilder sb = new StringBuilder();
		for (int i = digits.length(); i < len; i++) {
			sb.append('0');
		}
		sb.append(digits);
		System.arraycopy(sb.toString().getBytes(CHARSET), 0, b, pos, len);
	}

	public static String getAN(byte[] b, int pos, int len) {
		return new String(b, pos, len, CHARSET).trim();
	}

	/**
	 * 숫자 필드. 앞의 0 은 남긴다 (금액 필드는 호출부에서 Long 변환).
	 */
	public static String getN(byte[] b, int pos, int len) {
		return new String(b, pos, len, CHARSET).trim();
	}
}
