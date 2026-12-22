package kr.co.nurilife.common.util;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;
import java.util.Collection;

/**
 * @Class Name : DtUtil.java
 * @Description : 일자 처리 공통 (YYYYMMDD 문자열 기준)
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
public final class DtUtil {

	private static final DateTimeFormatter YMD = DateTimeFormatter.ofPattern("uuuuMMdd").withResolverStyle(ResolverStyle.STRICT);
	private static final DateTimeFormatter YMDHMS = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
	private static final DateTimeFormatter YM = DateTimeFormatter.ofPattern("uuuuMM").withResolverStyle(ResolverStyle.STRICT);

	private DtUtil() {
	}

	public static String today() {
		return LocalDate.now().format(YMD);
	}

	public static String now() {
		return LocalDateTime.now().format(YMDHMS);
	}

	public static LocalDate parse(String ymd) {
		return LocalDate.parse(ymd, YMD);
	}

	public static String format(LocalDate date) {
		return date.format(YMD);
	}

	/** 실제 존재하는 일자인지. 무기한을 뜻하는 99991231 도 허용한다. */
	public static boolean isDate(String ymd) {
		if (ymd == null || ymd.length() != 8) {
			return false;
		}
		try {
			parse(ymd);
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
	}

	public static boolean isYm(String ym) {
		if (ym == null || ym.length() != 6) {
			return false;
		}
		try {
			YearMonth.parse(ym, YM);
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
	}

	/** HHmm 또는 HHmmss */
	public static boolean isTime(String tm) {
		return tm != null && tm.matches("([01][0-9]|2[0-3])[0-5][0-9]([0-5][0-9])?");
	}

	public static String addDays(String ymd, int days) {
		return format(parse(ymd).plusDays(days));
	}

	/** 월 가산. 말일을 넘으면 그 달의 말일이 된다 (0131 + 1개월 = 0228) */
	public static String addMonths(String ymd, int months) {
		return format(parse(ymd).plusMonths(months));
	}

	public static String addYm(String ym, int months) {
		return YearMonth.parse(ym, YM).plusMonths(months).format(YM);
	}

	public static String lastDay(String ym) {
		return format(YearMonth.parse(ym, YM).atEndOfMonth());
	}

	public static long daysBetween(String from, String to) {
		return ChronoUnit.DAYS.between(parse(from), parse(to));
	}

	/** 경과 개월 (만 기준) */
	public static long monthsBetween(String from, String to) {
		return ChronoUnit.MONTHS.between(parse(from), parse(to));
	}

	public static boolean isBusinessDay(LocalDate date, Collection<String> holidays) {
		return date.getDayOfWeek() != DayOfWeek.SATURDAY && date.getDayOfWeek() != DayOfWeek.SUNDAY && !holidays.contains(format(date));
	}

	/** 해당일이 휴일이면 다음 영업일 */
	public static String nextBusinessDay(String ymd, Collection<String> holidays) {
		LocalDate date = parse(ymd);
		while (!isBusinessDay(date, holidays)) {
			date = date.plusDays(1);
		}
		return format(date);
	}

	/** 다음날부터 세어 n 번째 영업일 */
	public static String addBusinessDays(String ymd, int n, Collection<String> holidays) {
		LocalDate date = parse(ymd);
		int left = n;
		while (left > 0) {
			date = date.plusDays(1);
			if (isBusinessDay(date, holidays)) {
				left--;
			}
		}
		return format(date);
	}
}
