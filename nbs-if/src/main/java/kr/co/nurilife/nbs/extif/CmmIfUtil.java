package kr.co.nurilife.nbs.extif;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 연계 공통 유틸 (CmmUtil 일부 복사)
 */
public final class CmmIfUtil {

	private CmmIfUtil() {
	}

	public static String nvl(String s) {
		return s == null ? "" : s;
	}

	public static String now() {
		return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
	}
}
