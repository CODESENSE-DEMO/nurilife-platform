package kr.co.nurilife.nbs.batch;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * @Class Name : BatchUtil.java
 * @Description : 배치 공통 유틸 (웹 CmmUtil 에서 필요한 것만 복사, 2012)
 */
public final class BatchUtil {

	private BatchUtil() {
	}

	public static String nvl(Object o) {
		return o == null ? "" : String.valueOf(o).trim();
	}

	public static int toInt(Object o) {
		if (o instanceof Number) {
			return ((Number) o).intValue();
		}
		try {
			return Integer.parseInt(nvl(o).replaceAll(",", ""));
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	public static long toLong(Object o) {
		if (o instanceof Number) {
			return ((Number) o).longValue();
		}
		try {
			return Long.parseLong(nvl(o).replaceAll(",", ""));
		} catch (NumberFormatException e) {
			return 0L;
		}
	}

	/** 개월 차 (일자 미고려) */
	public static int diffMonths(String from, String to) {
		if (from.length() < 6 || to.length() < 6) {
			return 0;
		}
		return (Integer.parseInt(to.substring(0, 4)) - Integer.parseInt(from.substring(0, 4))) * 12
				+ Integer.parseInt(to.substring(4, 6)) - Integer.parseInt(from.substring(4, 6));
	}

	public static int diffDays(String from, String to) {
		try {
			SimpleDateFormat f = new SimpleDateFormat("yyyyMMdd");
			return (int) ((f.parse(to).getTime() - f.parse(from).getTime()) / 86400000L);
		} catch (ParseException e) {
			return 0;
		}
	}

	public static String addMonths(String yyyymmdd, int n) {
		try {
			SimpleDateFormat f = new SimpleDateFormat("yyyyMMdd");
			Calendar c = Calendar.getInstance();
			c.setTime(f.parse(yyyymmdd));
			c.add(Calendar.MONTH, n);
			return f.format(c.getTime());
		} catch (ParseException e) {
			throw new IllegalArgumentException(yyyymmdd, e);
		}
	}

	public static boolean isValidDate(String yyyymmdd) {
		SimpleDateFormat f = new SimpleDateFormat("yyyyMMdd");
		f.setLenient(false);
		try {
			f.parse(yyyymmdd);
			return true;
		} catch (ParseException e) {
			return false;
		}
	}

	public static int getManAge(String birth, String base) {
		if (birth.length() != 8 || base.length() != 8) {
			return 0;
		}
		int age = Integer.parseInt(base.substring(0, 4)) - Integer.parseInt(birth.substring(0, 4));
		return base.substring(4).compareTo(birth.substring(4)) < 0 ? age - 1 : age;
	}
}
