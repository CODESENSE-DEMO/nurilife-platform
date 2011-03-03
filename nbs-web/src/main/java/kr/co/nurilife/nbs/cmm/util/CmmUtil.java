package kr.co.nurilife.nbs.cmm.util;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Class Name : CmmUtil.java
 * @Description : 공통 유틸리티 (문자/숫자/날짜/나이/주민번호/마스킹/암호화/코드표)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.08     권혁진         최초생성
 * @ 2014.01.03     강민호         CSR-2014-0204 성능 개선(인덱스 힌트 추가)
 * @ 2014.03.10     이정민         CSR-2014-0081 StringUtil/DateUtil 기능 통합 (기존 클래스는 유지)
 * @ 2014.09.04     박지영         CSR-2014-0781 예외처리 보완
 * @ 2016.03.15     김성훈         CSR-2016-0861 화면 항목 변경
 * @ 2016.09.01     강민호         CSR-2016-0412 직업분류표 2016 개정 반영
 * @ 2016.09.20     한승우         CSR-2016-0645 정렬순서 변경
 * @ 2020.10.19     서준호         CSR-2020-0377 주민번호 체크섬 예외 (2020.10 이후 임의번호)
 * @ 2024.12.02     황보람         CSR-2024-0610 2025~2026 공휴일 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public class CmmUtil {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmmUtil.class);

	/** 기본 일자 포맷 (공용) */
	private static final SimpleDateFormat SDF_YMD = new SimpleDateFormat("yyyyMMdd");
	private static final SimpleDateFormat SDF_YMDHMS = new SimpleDateFormat("yyyyMMddHHmmss");

	/** 개인정보 암호화 키 (계좌번호/카드번호) */
	private static final String AES_KEY = "NuriLifeNbs2011!";
	private static final String AES_IV = "0102030405060708";

	/** 정렬 허용 컬럼 (화면 정렬조건 ${sortColumn} 검증용) */
	private static final Set<String> SORT_COLUMNS = new HashSet<String>(Arrays.asList(
			"AGENT_CD", "AGENT_NM", "ORG_CD", "ENTRY_DT", "GRADE_CD", "STAT_CD", "REG_DT", "UPD_DT"));

	private static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
	private static final Pattern MOBILE_PATTERN = Pattern.compile("^01[016789]-?\\d{3,4}-?\\d{4}$");

	private static final String[] KOR_NUM = { "", "일", "이", "삼", "사", "오", "육", "칠", "팔", "구" };
	private static final String[] KOR_UNIT_SMALL = { "", "십", "백", "천" };
	private static final String[] KOR_UNIT_BIG = { "", "만", "억", "조", "경" };

	private CmmUtil() {
	}

	/* ======================================================================
	 * 1. null / 빈값
	 * ====================================================================== */

	public static boolean isEmpty(String str) {
		return str == null || str.trim().length() == 0;
	}

	public static boolean isEmpty(Object obj) {
		if (obj == null) {
			return true;
		}
		if (obj instanceof String) {
			return isEmpty((String) obj);
		}
		if (obj instanceof List) {
			return ((List<?>) obj).isEmpty();
		}
		if (obj instanceof Map) {
			return ((Map<?, ?>) obj).isEmpty();
		}
		return false;
	}

	public static boolean isNotEmpty(String str) {
		return !isEmpty(str);
	}

	public static String nvl(String str) {
		return str == null ? "" : str;
	}

	public static String nvl(Object obj) {
		return obj == null ? "" : String.valueOf(obj);
	}

	public static String nvl(String str, String def) {
		return isEmpty(str) ? def : str;
	}

	public static String nvl(Object obj, String def) {
		return obj == null || isEmpty(String.valueOf(obj)) ? def : String.valueOf(obj);
	}

	public static String trim(String str) {
		return str == null ? "" : str.trim();
	}

	/* ======================================================================
	 * 2. 숫자 변환
	 * ====================================================================== */

	/**
	 * 문자열 -> int (콤마 제거, 변환 실패 시 0)
	 */
	public static int toInt(String str) {
		if (isEmpty(str)) {
			return 0;
		}
		try {
			return Integer.parseInt(str.replaceAll(",", "").trim());
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	public static int toInt(Object obj) {
		if (obj == null) {
			return 0;
		}
		if (obj instanceof Number) {
			return ((Number) obj).intValue();
		}
		return toInt(String.valueOf(obj));
	}

	public static int toInt(String str, int def) {
		if (isEmpty(str)) {
			return def;
		}
		try {
			return Integer.parseInt(str.replaceAll(",", "").trim());
		} catch (NumberFormatException e) {
			return def;
		}
	}

	public static long toLong(String str) {
		if (isEmpty(str)) {
			return 0L;
		}
		try {
			return Long.parseLong(str.replaceAll(",", "").trim());
		} catch (NumberFormatException e) {
			try {
				return new BigDecimal(str.replaceAll(",", "").trim()).longValue();
			} catch (NumberFormatException e2) {
				return 0L;
			}
		}
	}

	public static long toLong(Object obj) {
		if (obj == null) {
			return 0L;
		}
		if (obj instanceof Number) {
			return ((Number) obj).longValue();
		}
		return toLong(String.valueOf(obj));
	}

	public static double toDouble(String str) {
		if (isEmpty(str)) {
			return 0d;
		}
		try {
			return Double.parseDouble(str.replaceAll(",", "").trim());
		} catch (NumberFormatException e) {
			return 0d;
		}
	}

	public static double toDouble(Object obj) {
		if (obj == null) {
			return 0d;
		}
		if (obj instanceof Number) {
			return ((Number) obj).doubleValue();
		}
		return toDouble(String.valueOf(obj));
	}

	public static BigDecimal toBigDecimal(String str) {
		if (isEmpty(str)) {
			return BigDecimal.ZERO;
		}
		try {
			return new BigDecimal(str.replaceAll(",", "").trim());
		} catch (NumberFormatException e) {
			return BigDecimal.ZERO;
		}
	}

	public static BigDecimal toBigDecimal(Object obj) {
		if (obj == null) {
			return BigDecimal.ZERO;
		}
		if (obj instanceof BigDecimal) {
			return (BigDecimal) obj;
		}
		return toBigDecimal(String.valueOf(obj));
	}

	/**
	 * 소수점 반올림
	 */
	public static double round(double val, int scale) {
		return BigDecimal.valueOf(val).setScale(scale, RoundingMode.HALF_UP).doubleValue();
	}

	/**
	 * 원단위 절사 (unit : 10 -> 10원 미만 절사)
	 */
	public static long truncUnit(long amt, int unit) {
		return amt / unit * unit;
	}

	/* ======================================================================
	 * 3. 금액 / 숫자 포맷
	 * ====================================================================== */

	public static String formatMoney(long amt) {
		return new DecimalFormat("#,###").format(amt);
	}

	public static String formatMoney(String amt) {
		if (isEmpty(amt)) {
			return "0";
		}
		return formatMoney(toLong(amt));
	}

	public static String formatMoney(int amt) {
		return new DecimalFormat("#,###").format(amt);
	}

	/**
	 * 금액 한글 표기 (123450000 -> 일억이천삼백사십오만)
	 */
	public static String numberToKorean(long num) {
		if (num == 0) {
			return "영";
		}
		StringBuilder sb = new StringBuilder();
		String s = String.valueOf(num);
		int len = s.length();
		for (int i = 0; i < len; i++) {
			int d = s.charAt(i) - '0';
			int pos = len - i - 1;
			if (d != 0) {
				sb.append(KOR_NUM[d]).append(KOR_UNIT_SMALL[pos % 4]);
			}
			if (pos % 4 == 0) {
				int groupStart = Math.max(0, i - 3);
				if (Long.parseLong(s.substring(groupStart, i + 1)) > 0) {
					sb.append(KOR_UNIT_BIG[pos / 4]);
				}
			}
		}
		return sb.toString();
	}

	/**
	 * 영수증 금액 표기 (일금 일억원정)
	 */
	public static String toReceiptAmt(long num) {
		return "일금 " + numberToKorean(num) + "원정 (\\" + formatMoney(num) + ")";
	}

	/* ======================================================================
	 * 4. 문자열
	 * ====================================================================== */

	/**
	 * 바이트 기준 자르기 (DB 컬럼 길이 맞춤)
	 */
	public static String substrByte(String str, int maxByte) {
		if (str == null) {
			return "";
		}
		try {
			byte[] b = str.getBytes("EUC-KR");
			if (b.length <= maxByte) {
				return str;
			}
			int len = 0;
			StringBuilder sb = new StringBuilder();
			for (char c : str.toCharArray()) {
				len += String.valueOf(c).getBytes("EUC-KR").length;
				if (len > maxByte) {
					break;
				}
				sb.append(c);
			}
			return sb.toString();
		} catch (UnsupportedEncodingException e) {
			return str.length() > maxByte / 2 ? str.substring(0, maxByte / 2) : str;
		}
	}

	/**
	 * 바이트 기준 왼쪽 채움 (대외 전문용, EUC-KR 2byte)
	 */
	public static String lpadByte(String str, int len, char pad) {
		String s = nvl(str);
		int byteLen = getByteLength(s);
		StringBuilder sb = new StringBuilder();
		for (int i = byteLen; i < len; i++) {
			sb.append(pad);
		}
		return sb.append(s).toString();
	}

	/**
	 * 바이트 기준 오른쪽 채움 (대외 전문용, EUC-KR 2byte)
	 */
	public static String rpadByte(String str, int len, char pad) {
		String s = nvl(str);
		int byteLen = getByteLength(s);
		StringBuilder sb = new StringBuilder(s);
		for (int i = byteLen; i < len; i++) {
			sb.append(pad);
		}
		return sb.toString();
	}

	public static int getByteLength(String str) {
		if (str == null) {
			return 0;
		}
		int len = 0;
		for (char c : str.toCharArray()) {
			len += c > 0x7F ? 2 : 1;
		}
		return len;
	}

	public static String lpad(String str, int len, String pad) {
		String s = nvl(str);
		while (s.length() < len) {
			s = pad + s;
		}
		return s;
	}

	public static String rpad(String str, int len, String pad) {
		String s = nvl(str);
		while (s.length() < len) {
			s = s + pad;
		}
		return s;
	}

	public static String onlyNumber(String str) {
		return str == null ? "" : str.replaceAll("[^0-9]", "");
	}

	public static String removeTag(String str) {
		return str == null ? "" : str.replaceAll("<[^>]*>", "");
	}

	public static String escapeHtml(String str) {
		if (str == null) {
			return "";
		}
		StringBuilder sb = new StringBuilder();
		for (char c : str.toCharArray()) {
			switch (c) {
			case '<':
				sb.append("&lt;");
				break;
			case '>':
				sb.append("&gt;");
				break;
			case '&':
				sb.append("&amp;");
				break;
			case '"':
				sb.append("&quot;");
				break;
			case '\'':
				sb.append("&#39;");
				break;
			default:
				sb.append(c);
			}
		}
		return sb.toString();
	}

	public static String unescapeHtml(String str) {
		if (str == null) {
			return "";
		}
		return str.replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("&quot;", "\"").replaceAll("&#39;", "'")
				.replaceAll("&amp;", "&");
	}

	/**
	 * 쿼리 정렬 컬럼 검증. 허용 목록에 없으면 기본 정렬 컬럼을 돌려준다.
	 */
	public static String checkSortColumn(String col, String def) {
		if (col == null || !SORT_COLUMNS.contains(col.toUpperCase())) {
			return def;
		}
		return col.toUpperCase();
	}

	/**
	 * 정렬 방향 검증 (ASC/DESC 외 DESC)
	 */
	public static String checkSortOrder(String order) {
		return "ASC".equalsIgnoreCase(order) ? "ASC" : "DESC";
	}

	/* ======================================================================
	 * 5. 날짜
	 * ====================================================================== */

	/**
	 * 오늘 (yyyyMMdd)
	 */
	public static String getToday() {
		return SDF_YMD.format(new Date());
	}

	/**
	 * 현재 일시 (yyyyMMddHHmmss)
	 */
	public static String getNow() {
		return SDF_YMDHMS.format(new Date());
	}

	public static Date parseDate(String yyyymmdd) {
		try {
			return SDF_YMD.parse(yyyymmdd);
		} catch (ParseException e) {
			throw new IllegalArgumentException("날짜 형식 오류 : " + yyyymmdd);
		}
	}

	public static String formatDate(Date date) {
		return SDF_YMD.format(date);
	}

	/**
	 * 날짜 포맷 변환 (20240131, yyyyMMdd, yyyy-MM-dd -> 2024-01-31)
	 */
	public static String formatDate(String date, String fromFmt, String toFmt) {
		if (isEmpty(date)) {
			return "";
		}
		try {
			return new SimpleDateFormat(toFmt).format(new SimpleDateFormat(fromFmt).parse(date));
		} catch (ParseException e) {
			return date;
		}
	}

	/**
	 * yyyyMMdd -> yyyy-MM-dd
	 */
	public static String toDashDate(String yyyymmdd) {
		if (isEmpty(yyyymmdd) || yyyymmdd.length() != 8) {
			return nvl(yyyymmdd);
		}
		return yyyymmdd.substring(0, 4) + "-" + yyyymmdd.substring(4, 6) + "-" + yyyymmdd.substring(6, 8);
	}

	public static boolean isValidDate(String yyyymmdd) {
		if (isEmpty(yyyymmdd) || yyyymmdd.length() != 8) {
			return false;
		}
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		sdf.setLenient(false);
		try {
			sdf.parse(yyyymmdd);
			return true;
		} catch (ParseException e) {
			return false;
		}
	}

	public static String addDays(String yyyymmdd, int days) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(parseDate(yyyymmdd));
		cal.add(Calendar.DATE, days);
		return formatDate(cal.getTime());
	}

	public static String addMonths(String yyyymmdd, int months) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(parseDate(yyyymmdd));
		cal.add(Calendar.MONTH, months);
		return formatDate(cal.getTime());
	}

	public static String addYears(String yyyymmdd, int years) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(parseDate(yyyymmdd));
		cal.add(Calendar.YEAR, years);
		return formatDate(cal.getTime());
	}

	/**
	 * 두 날짜 사이 일수 (to - from)
	 */
	public static int diffDays(String from, String to) {
		long diff = parseDate(to).getTime() - parseDate(from).getTime();
		return (int) Math.round(diff / (1000d * 60 * 60 * 24));
	}

	/**
	 * 두 날짜 사이 개월수 (일자 미고려)
	 */
	public static int diffMonths(String from, String to) {
		int fy = Integer.parseInt(from.substring(0, 4));
		int fm = Integer.parseInt(from.substring(4, 6));
		int ty = Integer.parseInt(to.substring(0, 4));
		int tm = Integer.parseInt(to.substring(4, 6));
		return (ty - fy) * 12 + (tm - fm);
	}

	public static String getLastDayOfMonth(String yyyymm) {
		Calendar cal = Calendar.getInstance();
		cal.set(Integer.parseInt(yyyymm.substring(0, 4)), Integer.parseInt(yyyymm.substring(4, 6)) - 1, 1);
		return yyyymm.substring(0, 6) + lpad(String.valueOf(cal.getActualMaximum(Calendar.DAY_OF_MONTH)), 2, "0");
	}

	/**
	 * 요일 (1:일 ~ 7:토)
	 */
	public static int getDayOfWeek(String yyyymmdd) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(parseDate(yyyymmdd));
		return cal.get(Calendar.DAY_OF_WEEK);
	}

	public static boolean isWeekend(String yyyymmdd) {
		int dow = getDayOfWeek(yyyymmdd);
		return dow == Calendar.SATURDAY || dow == Calendar.SUNDAY;
	}

	/**
	 * 공휴일 여부 (HOLIDAYS 하드코딩 - 매년 12월 다음해 공휴일 추가 필요)
	 */
	public static boolean isHoliday(String yyyymmdd) {
		return HOLIDAYS.contains(yyyymmdd);
	}

	public static boolean isBizDay(String yyyymmdd) {
		return !isWeekend(yyyymmdd) && !isHoliday(yyyymmdd);
	}

	/**
	 * 다음 영업일 (당일이 영업일이면 당일)
	 */
	public static String getNextBizDay(String yyyymmdd) {
		String d = yyyymmdd;
		while (!isBizDay(d)) {
			d = addDays(d, 1);
		}
		return d;
	}

	/**
	 * N 영업일 후
	 */
	public static String addBizDays(String yyyymmdd, int n) {
		String d = yyyymmdd;
		int cnt = 0;
		while (cnt < n) {
			d = addDays(d, 1);
			if (isBizDay(d)) {
				cnt++;
			}
		}
		return d;
	}

	/* ======================================================================
	 * 6. 나이
	 * ====================================================================== */

	/**
	 * 만나이 (기준일 기준)
	 */
	public static int getManAge(String birthDt, String baseDt) {
		if (isEmpty(birthDt) || isEmpty(baseDt)) {
			return 0;
		}
		int age = Integer.parseInt(baseDt.substring(0, 4)) - Integer.parseInt(birthDt.substring(0, 4));
		if (baseDt.substring(4, 8).compareTo(birthDt.substring(4, 8)) < 0) {
			age--;
		}
		return age;
	}

	/**
	 * 보험나이 (기준일 기준 만나이, 끝수 6개월 이상은 1세 올림)
	 * <pre>
	 * 예) 생년월일 1980.03.15, 기준일 2020.09.14 -> 만 40세 5개월 -> 40세
	 *     생년월일 1980.03.15, 기준일 2020.09.15 -> 만 40세 6개월 -> 41세
	 * </pre>
	 */
	public static int getInsAge(String birthDt, String baseDt) {
		if (isEmpty(birthDt) || isEmpty(baseDt)) {
			return 0;
		}
		Calendar birth = Calendar.getInstance();
		birth.setTime(parseDate(birthDt));
		Calendar base = Calendar.getInstance();
		base.setTime(parseDate(baseDt));

		int age = getManAge(birthDt, baseDt);
		Calendar half = (Calendar) birth.clone();
		half.add(Calendar.YEAR, age);
		half.add(Calendar.MONTH, 6);
		if (!base.before(half)) {
			age++;
		}
		return age;
	}

	/**
	 * 상령일 (보험나이가 1세 증가하는 날 = 생일 + 6개월)
	 */
	public static String getAgeUpDate(String birthDt, String baseDt) {
		String md = addMonths(birthDt, 6).substring(4);
		String y = baseDt.substring(0, 4);
		String d = y + md;
		if (d.compareTo(baseDt) <= 0) {
			d = (Integer.parseInt(y) + 1) + md;
		}
		return d;
	}

	/* ======================================================================
	 * 7. 주민등록번호 / 외국인등록번호
	 * ====================================================================== */

	/**
	 * 주민번호 유효성 (체크섬)
	 */
	public static boolean isValidJumin(String jumin) {
		String n = onlyNumber(jumin);
		if (n.length() != 13) {
			return false;
		}
		int[] w = { 2, 3, 4, 5, 6, 7, 8, 9, 2, 3, 4, 5 };
		int sum = 0;
		for (int i = 0; i < 12; i++) {
			sum += (n.charAt(i) - '0') * w[i];
		}
		int check = (11 - (sum % 11)) % 10;
		if (isForeignerJumin(n)) {
			check = (check + 2) % 10;
		}
		// 2020.10 이후 발급분은 체크섬 없음 (임의번호)
		return check == n.charAt(12) - '0' || n.charAt(7) == '0';
	}

	/**
	 * 외국인등록번호 여부 (성별자리 5~8)
	 */
	public static boolean isForeignerJumin(String jumin) {
		String n = onlyNumber(jumin);
		if (n.length() < 7) {
			return false;
		}
		char g = n.charAt(6);
		return g >= '5' && g <= '8';
	}

	/**
	 * 주민번호 -> 성별 (1:남, 2:여)
	 */
	public static String getSexFromJumin(String jumin) {
		String n = onlyNumber(jumin);
		if (n.length() < 7) {
			return "";
		}
		char g = n.charAt(6);
		return (g == '1' || g == '3' || g == '5' || g == '7' || g == '9') ? "1" : "2";
	}

	/**
	 * 주민번호 -> 생년월일 (yyyyMMdd)
	 */
	public static String getBirthFromJumin(String jumin) {
		String n = onlyNumber(jumin);
		if (n.length() < 7) {
			return "";
		}
		char g = n.charAt(6);
		String century;
		if (g == '9' || g == '0') {
			century = "18";
		} else if (g == '1' || g == '2' || g == '5' || g == '6') {
			century = "19";
		} else {
			century = "20";
		}
		return century + n.substring(0, 6);
	}

	/**
	 * 주민번호 마스킹 (900101-1******)
	 */
	public static String maskJumin(String jumin) {
		if (jumin == null) {
			return "";
		}
		if (jumin.length() == 14) {
			return jumin.substring(0, 8) + "******";
		}
		return jumin;
	}

	/* ======================================================================
	 * 8. 마스킹
	 * ====================================================================== */

	public static String maskName(String name) {
		if (isEmpty(name)) {
			return "";
		}
		if (name.length() <= 2) {
			return name.charAt(0) + "*";
		}
		StringBuilder sb = new StringBuilder();
		sb.append(name.charAt(0));
		for (int i = 1; i < name.length() - 1; i++) {
			sb.append('*');
		}
		sb.append(name.charAt(name.length() - 1));
		return sb.toString();
	}

	public static String maskPhone(String phone) {
		String n = onlyNumber(phone);
		if (n.length() < 10) {
			return nvl(phone);
		}
		return n.substring(0, 3) + "-****-" + n.substring(n.length() - 4);
	}

	public static String maskAcctNo(String acctNo) {
		if (isEmpty(acctNo) || acctNo.length() < 6) {
			return nvl(acctNo);
		}
		StringBuilder sb = new StringBuilder(acctNo.substring(0, 3));
		for (int i = 3; i < acctNo.length() - 3; i++) {
			sb.append(acctNo.charAt(i) == '-' ? '-' : '*');
		}
		sb.append(acctNo.substring(acctNo.length() - 3));
		return sb.toString();
	}

	public static String maskEmail(String email) {
		if (isEmpty(email) || email.indexOf('@') < 2) {
			return nvl(email);
		}
		int at = email.indexOf('@');
		return email.substring(0, 2) + "***" + email.substring(at);
	}

	/* ======================================================================
	 * 9. 형식 검증 / 포맷
	 * ====================================================================== */

	public static boolean isEmail(String email) {
		return email != null && EMAIL_PATTERN.matcher(email).matches();
	}

	public static boolean isMobile(String mobile) {
		return mobile != null && MOBILE_PATTERN.matcher(mobile).matches();
	}

	public static String formatPhone(String phone) {
		String n = onlyNumber(phone);
		if (n.length() == 11) {
			return n.substring(0, 3) + "-" + n.substring(3, 7) + "-" + n.substring(7);
		} else if (n.length() == 10) {
			if (n.startsWith("02")) {
				return n.substring(0, 2) + "-" + n.substring(2, 6) + "-" + n.substring(6);
			}
			return n.substring(0, 3) + "-" + n.substring(3, 6) + "-" + n.substring(6);
		} else if (n.length() == 9) {
			return n.substring(0, 2) + "-" + n.substring(2, 5) + "-" + n.substring(5);
		}
		return nvl(phone);
	}

	/**
	 * 사업자등록번호 검증
	 */
	public static boolean isValidBizNo(String bizNo) {
		String n = onlyNumber(bizNo);
		if (n.length() != 10) {
			return false;
		}
		int[] w = { 1, 3, 7, 1, 3, 7, 1, 3, 5 };
		int sum = 0;
		for (int i = 0; i < 9; i++) {
			sum += (n.charAt(i) - '0') * w[i];
		}
		sum += ((n.charAt(8) - '0') * 5) / 10;
		return (10 - (sum % 10)) % 10 == n.charAt(9) - '0';
	}

	/**
	 * 법인등록번호 검증
	 */
	public static boolean isValidCorpNo(String corpNo) {
		String n = onlyNumber(corpNo);
		if (n.length() != 13) {
			return false;
		}
		int sum = 0;
		for (int i = 0; i < 12; i++) {
			sum += (n.charAt(i) - '0') * (i % 2 == 0 ? 1 : 2);
		}
		return (10 - (sum % 10)) % 10 == n.charAt(12) - '0';
	}

	/* ======================================================================
	 * 10. 암호화
	 * ====================================================================== */

	/**
	 * AES-128 암호화 (계좌번호/카드번호 DB 저장용)
	 */
	public static String encryptAES(String plain) {
		if (isEmpty(plain)) {
			return "";
		}
		try {
			Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(AES_KEY.getBytes("UTF-8"), "AES"),
					new IvParameterSpec(AES_IV.getBytes("UTF-8")));
			return new String(Base64.encodeBase64(cipher.doFinal(plain.getBytes("UTF-8"))), "UTF-8");
		} catch (Exception e) {
			LOGGER.error("encryptAES 오류", e);
			throw new IllegalStateException("암호화 오류", e);
		}
	}

	public static String decryptAES(String enc) {
		if (isEmpty(enc)) {
			return "";
		}
		try {
			Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(AES_KEY.getBytes("UTF-8"), "AES"),
					new IvParameterSpec(AES_IV.getBytes("UTF-8")));
			return new String(cipher.doFinal(Base64.decodeBase64(enc.getBytes("UTF-8"))), "UTF-8");
		} catch (Exception e) {
			LOGGER.error("decryptAES 오류", e);
			throw new IllegalStateException("복호화 오류", e);
		}
	}

	public static String sha256(String str) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] d = md.digest(nvl(str).getBytes("UTF-8"));
			StringBuilder sb = new StringBuilder();
			for (byte b : d) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
		} catch (Exception e) {
			throw new IllegalStateException(e);
		}
	}

	/* ======================================================================
	 * 11. 코드 변환 (하드코딩 테이블)
	 * ====================================================================== */

	/**
	 * 직업코드 -> 직업위험등급 (1~5). 미등록 코드는 3급.
	 * ※ 직업분류표 2016 개정 기준. 신규 직업코드는 전산 요청 필요.
	 */
	public static String getJobGrade(String jobCd) {
		String g = JOB_GRADE.get(nvl(jobCd));
		return g == null ? "3" : g;
	}

	public static String getJobNm(String jobCd) {
		String n = JOB_NAME.get(nvl(jobCd));
		return n == null ? "" : n;
	}

	public static String getDiseaseNm(String kcd) {
		if (isEmpty(kcd)) {
			return "";
		}
		String k = kcd.toUpperCase().replaceAll("\\.", "");
		while (k.length() >= 3) {
			String n = KCD_NAME.get(k);
			if (n != null) {
				return n;
			}
			k = k.substring(0, k.length() - 1);
		}
		return "";
	}

	public static String getBankNm(String bankCd) {
		String n = BANK_NAME.get(nvl(bankCd));
		return n == null ? "" : n;
	}

	public static List<String> getBankCodeList() {
		return new ArrayList<String>(BANK_NAME.keySet());
	}

	/* ----------------------------------------------------------------------
	 * 공휴일 (2011 ~ 2026). 2027년 이후 미등록.
	 * ---------------------------------------------------------------------- */
	private static final Set<String> HOLIDAYS = new HashSet<String>();
	static {
		// 2011
		HOLIDAYS.addAll(Arrays.asList("20110101", "20110301", "20110505", "20110606", "20110815", "20111003", "20111225"));
		HOLIDAYS.addAll(Arrays.asList("20110202", "20110203", "20110204", "20110911", "20110912", "20110913", "20110510")); // 설날, 추석, 석가탄신일
		// 2012
		HOLIDAYS.addAll(Arrays.asList("20120101", "20120301", "20120505", "20120606", "20120815", "20121003", "20121225"));
		HOLIDAYS.addAll(Arrays.asList("20120122", "20120123", "20120124", "20120929", "20120930", "20121001", "20120528")); // 설날, 추석, 석가탄신일
		// 2013
		HOLIDAYS.addAll(Arrays.asList("20130101", "20130301", "20130505", "20130606", "20130815", "20131003", "20131225", "20131009"));
		HOLIDAYS.addAll(Arrays.asList("20130209", "20130210", "20130211", "20130918", "20130919", "20130920", "20130517")); // 설날, 추석, 석가탄신일
		// 2014
		HOLIDAYS.addAll(Arrays.asList("20140101", "20140301", "20140505", "20140606", "20140815", "20141003", "20141225", "20141009"));
		HOLIDAYS.addAll(Arrays.asList("20140130", "20140131", "20140201", "20140907", "20140908", "20140909", "20140506")); // 설날, 추석, 석가탄신일
		// 2015
		HOLIDAYS.addAll(Arrays.asList("20150101", "20150301", "20150505", "20150606", "20150815", "20151003", "20151225", "20151009"));
		HOLIDAYS.addAll(Arrays.asList("20150218", "20150219", "20150220", "20150926", "20150927", "20150928", "20150525")); // 설날, 추석, 석가탄신일
		// 2016
		HOLIDAYS.addAll(Arrays.asList("20160101", "20160301", "20160505", "20160606", "20160815", "20161003", "20161225", "20161009"));
		HOLIDAYS.addAll(Arrays.asList("20160207", "20160208", "20160209", "20160914", "20160915", "20160916", "20160514")); // 설날, 추석, 석가탄신일
		// 2017
		HOLIDAYS.addAll(Arrays.asList("20170101", "20170301", "20170505", "20170606", "20170815", "20171003", "20171225", "20171009"));
		HOLIDAYS.addAll(Arrays.asList("20170127", "20170128", "20170129", "20171003", "20171004", "20171005", "20170503")); // 설날, 추석, 석가탄신일
		// 2018
		HOLIDAYS.addAll(Arrays.asList("20180101", "20180301", "20180505", "20180606", "20180815", "20181003", "20181225", "20181009"));
		HOLIDAYS.addAll(Arrays.asList("20180215", "20180216", "20180217", "20180923", "20180924", "20180925", "20180522")); // 설날, 추석, 석가탄신일
		// 2019
		HOLIDAYS.addAll(Arrays.asList("20190101", "20190301", "20190505", "20190606", "20190815", "20191003", "20191225", "20191009"));
		HOLIDAYS.addAll(Arrays.asList("20190204", "20190205", "20190206", "20190912", "20190913", "20190914", "20190512")); // 설날, 추석, 석가탄신일
		// 2020
		HOLIDAYS.addAll(Arrays.asList("20200101", "20200301", "20200505", "20200606", "20200815", "20201003", "20201225", "20201009"));
		HOLIDAYS.addAll(Arrays.asList("20200124", "20200125", "20200126", "20200930", "20201001", "20201002", "20200430")); // 설날, 추석, 석가탄신일
		// 2021
		HOLIDAYS.addAll(Arrays.asList("20210101", "20210301", "20210505", "20210606", "20210815", "20211003", "20211225", "20211009"));
		HOLIDAYS.addAll(Arrays.asList("20210211", "20210212", "20210213", "20210920", "20210921", "20210922", "20210519")); // 설날, 추석, 석가탄신일
		// 2022
		HOLIDAYS.addAll(Arrays.asList("20220101", "20220301", "20220505", "20220606", "20220815", "20221003", "20221225", "20221009"));
		HOLIDAYS.addAll(Arrays.asList("20220131", "20220201", "20220202", "20220909", "20220910", "20220911", "20220508")); // 설날, 추석, 석가탄신일
		// 2023
		HOLIDAYS.addAll(Arrays.asList("20230101", "20230301", "20230505", "20230606", "20230815", "20231003", "20231225", "20231009"));
		HOLIDAYS.addAll(Arrays.asList("20230121", "20230122", "20230123", "20230928", "20230929", "20230930", "20230527")); // 설날, 추석, 석가탄신일
		// 2024
		HOLIDAYS.addAll(Arrays.asList("20240101", "20240301", "20240505", "20240606", "20240815", "20241003", "20241225", "20241009"));
		HOLIDAYS.addAll(Arrays.asList("20240209", "20240210", "20240211", "20240916", "20240917", "20240918", "20240515")); // 설날, 추석, 석가탄신일
		// 2025
		HOLIDAYS.addAll(Arrays.asList("20250101", "20250301", "20250505", "20250606", "20250815", "20251003", "20251225", "20251009"));
		HOLIDAYS.addAll(Arrays.asList("20250128", "20250129", "20250130", "20251005", "20251006", "20251007", "20250505")); // 설날, 추석, 석가탄신일
		// 2026
		HOLIDAYS.addAll(Arrays.asList("20260101", "20260301", "20260505", "20260606", "20260815", "20261003", "20261225", "20261009"));
		HOLIDAYS.addAll(Arrays.asList("20260216", "20260217", "20260218", "20260924", "20260925", "20260926", "20260524")); // 설날, 추석, 석가탄신일
		// 임시공휴일
		HOLIDAYS.addAll(Arrays.asList("20150814", "20160506", "20171002", "20200817", "20231002", "20241001"));
		// 대체공휴일
		HOLIDAYS.addAll(Arrays.asList("20140910", "20150929", "20160210", "20170130", "20180507", "20180926", "20190506", "20200127", "20210816", "20211004", "20211011", "20220912", "20221010", "20230124", "20230529", "20240212", "20240506", "20250303", "20250506"));
	}

	/* ----------------------------------------------------------------------
	 * 은행코드 (금융결제원 기준)
	 * ---------------------------------------------------------------------- */
	private static final Map<String, String> BANK_NAME = new HashMap<String, String>();
	static {
		BANK_NAME.put("002", "KDB산업은행");
		BANK_NAME.put("003", "IBK기업은행");
		BANK_NAME.put("004", "KB국민은행");
		BANK_NAME.put("007", "수협은행");
		BANK_NAME.put("011", "NH농협은행");
		BANK_NAME.put("012", "지역농축협");
		BANK_NAME.put("020", "우리은행");
		BANK_NAME.put("023", "SC제일은행");
		BANK_NAME.put("027", "한국씨티은행");
		BANK_NAME.put("031", "대구은행");
		BANK_NAME.put("032", "부산은행");
		BANK_NAME.put("034", "광주은행");
		BANK_NAME.put("035", "제주은행");
		BANK_NAME.put("037", "전북은행");
		BANK_NAME.put("039", "경남은행");
		BANK_NAME.put("045", "새마을금고");
		BANK_NAME.put("048", "신협");
		BANK_NAME.put("050", "저축은행");
		BANK_NAME.put("064", "산림조합");
		BANK_NAME.put("071", "우체국");
		BANK_NAME.put("081", "하나은행");
		BANK_NAME.put("088", "신한은행");
		BANK_NAME.put("089", "케이뱅크");
		BANK_NAME.put("090", "카카오뱅크");
		BANK_NAME.put("092", "토스뱅크");
		BANK_NAME.put("209", "유안타증권");
		BANK_NAME.put("218", "KB증권");
		BANK_NAME.put("238", "미래에셋증권");
		BANK_NAME.put("240", "삼성증권");
		BANK_NAME.put("243", "한국투자증권");
		BANK_NAME.put("247", "NH투자증권");
		BANK_NAME.put("261", "교보증권");
		BANK_NAME.put("262", "하이투자증권");
		BANK_NAME.put("263", "현대차증권");
		BANK_NAME.put("264", "키움증권");
		BANK_NAME.put("266", "SK증권");
		BANK_NAME.put("267", "대신증권");
		BANK_NAME.put("269", "한화투자증권");
		BANK_NAME.put("270", "하나증권");
		BANK_NAME.put("278", "신한투자증권");
	}

	/* ----------------------------------------------------------------------
	 * 직업코드 -> 위험등급 / 직업명 (직업분류표 2016)
	 * ---------------------------------------------------------------------- */
	private static final Map<String, String> JOB_GRADE = new HashMap<String, String>();
	private static final Map<String, String> JOB_NAME = new HashMap<String, String>();
	static {
		JOB_GRADE.put("A01001", "1");
		JOB_NAME.put("A01001", "경영지원 관리자");
		JOB_GRADE.put("A01002", "1");
		JOB_NAME.put("A01002", "인사 사무원");
		JOB_GRADE.put("A01003", "1");
		JOB_NAME.put("A01003", "회계 사무원");
		JOB_GRADE.put("A01004", "1");
		JOB_NAME.put("A01004", "총무 사무원");
		JOB_GRADE.put("A01005", "1");
		JOB_NAME.put("A01005", "기획 사무원");
		JOB_GRADE.put("A01006", "1");
		JOB_NAME.put("A01006", "비서");
		JOB_GRADE.put("A01007", "1");
		JOB_NAME.put("A01007", "전산 사무원");
		JOB_GRADE.put("A01008", "1");
		JOB_NAME.put("A01008", "고객상담원");
		JOB_GRADE.put("A01009", "1");
		JOB_NAME.put("A01009", "은행원");
		JOB_GRADE.put("A01010", "1");
		JOB_NAME.put("A01010", "보험사무원");
		JOB_GRADE.put("A01011", "1");
		JOB_NAME.put("A01011", "공무원(내근)");
		JOB_GRADE.put("A01012", "1");
		JOB_NAME.put("A01012", "교사");
		JOB_GRADE.put("A01013", "1");
		JOB_NAME.put("A01013", "대학교수");
		JOB_GRADE.put("A01014", "1");
		JOB_NAME.put("A01014", "연구원(사무)");
		JOB_GRADE.put("A01015", "1");
		JOB_NAME.put("A01015", "프로그래머");
		JOB_GRADE.put("A01016", "1");
		JOB_NAME.put("A01016", "디자이너(사무)");
		JOB_GRADE.put("A01017", "1");
		JOB_NAME.put("A01017", "번역가");
		JOB_GRADE.put("A02001", "1");
		JOB_NAME.put("A02001", "의사");
		JOB_GRADE.put("A02002", "1");
		JOB_NAME.put("A02002", "치과의사");
		JOB_GRADE.put("A02003", "1");
		JOB_NAME.put("A02003", "한의사");
		JOB_GRADE.put("A02004", "1");
		JOB_NAME.put("A02004", "약사");
		JOB_GRADE.put("A02005", "1");
		JOB_NAME.put("A02005", "간호사");
		JOB_GRADE.put("A02006", "1");
		JOB_NAME.put("A02006", "변호사");
		JOB_GRADE.put("A02007", "1");
		JOB_NAME.put("A02007", "회계사");
		JOB_GRADE.put("A02008", "1");
		JOB_NAME.put("A02008", "세무사");
		JOB_GRADE.put("A02009", "1");
		JOB_NAME.put("A02009", "건축설계사");
		JOB_GRADE.put("A02010", "1");
		JOB_NAME.put("A02010", "감정평가사");
		JOB_GRADE.put("A02011", "1");
		JOB_NAME.put("A02011", "변리사");
		JOB_GRADE.put("A02012", "1");
		JOB_NAME.put("A02012", "노무사");
		JOB_GRADE.put("A02013", "1");
		JOB_NAME.put("A02013", "관세사");
		JOB_GRADE.put("A02014", "1");
		JOB_NAME.put("A02014", "법무사");
		JOB_GRADE.put("A02015", "1");
		JOB_NAME.put("A02015", "방송작가");
		JOB_GRADE.put("A02016", "1");
		JOB_NAME.put("A02016", "아나운서");
		JOB_GRADE.put("A03001", "2");
		JOB_NAME.put("A03001", "미용사");
		JOB_GRADE.put("A03002", "2");
		JOB_NAME.put("A03002", "조리사");
		JOB_GRADE.put("A03003", "2");
		JOB_NAME.put("A03003", "제빵사");
		JOB_GRADE.put("A03004", "2");
		JOB_NAME.put("A03004", "바리스타");
		JOB_GRADE.put("A03005", "2");
		JOB_NAME.put("A03005", "호텔종사원");
		JOB_GRADE.put("A03006", "2");
		JOB_NAME.put("A03006", "여행가이드");
		JOB_GRADE.put("A03007", "2");
		JOB_NAME.put("A03007", "판매원");
		JOB_GRADE.put("A03008", "2");
		JOB_NAME.put("A03008", "영업사원(외근)");
		JOB_GRADE.put("A03009", "2");
		JOB_NAME.put("A03009", "보험설계사");
		JOB_GRADE.put("A03010", "2");
		JOB_NAME.put("A03010", "부동산중개인");
		JOB_GRADE.put("A03011", "2");
		JOB_NAME.put("A03011", "택배 상담원");
		JOB_GRADE.put("A03012", "2");
		JOB_NAME.put("A03012", "경비원(사무실)");
		JOB_GRADE.put("A03013", "2");
		JOB_NAME.put("A03013", "사회복지사");
		JOB_GRADE.put("A03014", "2");
		JOB_NAME.put("A03014", "요양보호사");
		JOB_GRADE.put("A03015", "2");
		JOB_NAME.put("A03015", "보육교사");
		JOB_GRADE.put("A03016", "2");
		JOB_NAME.put("A03016", "물리치료사");
		JOB_GRADE.put("A03017", "2");
		JOB_NAME.put("A03017", "방사선사");
		JOB_GRADE.put("A04001", "2");
		JOB_NAME.put("A04001", "주부");
		JOB_GRADE.put("A04002", "2");
		JOB_NAME.put("A04002", "학생(대학생)");
		JOB_GRADE.put("A04003", "2");
		JOB_NAME.put("A04003", "학생(중고생)");
		JOB_GRADE.put("A04004", "2");
		JOB_NAME.put("A04004", "미취학아동");
		JOB_GRADE.put("A04005", "2");
		JOB_NAME.put("A04005", "무직");
		JOB_GRADE.put("A04006", "2");
		JOB_NAME.put("A04006", "은퇴자");
		JOB_GRADE.put("A04007", "2");
		JOB_NAME.put("A04007", "취업준비생");
		JOB_GRADE.put("A05001", "3");
		JOB_NAME.put("A05001", "농업 종사자");
		JOB_GRADE.put("A05002", "3");
		JOB_NAME.put("A05002", "축산업 종사자");
		JOB_GRADE.put("A05003", "3");
		JOB_NAME.put("A05003", "원예 종사자");
		JOB_GRADE.put("A05004", "3");
		JOB_NAME.put("A05004", "조경원");
		JOB_GRADE.put("A05005", "3");
		JOB_NAME.put("A05005", "양식업 종사자");
		JOB_GRADE.put("A05006", "3");
		JOB_NAME.put("A05006", "임업 종사자(평지)");
		JOB_GRADE.put("A05007", "3");
		JOB_NAME.put("A05007", "정육원");
		JOB_GRADE.put("A05008", "3");
		JOB_NAME.put("A05008", "세탁원");
		JOB_GRADE.put("A05009", "3");
		JOB_NAME.put("A05009", "자동차정비원");
		JOB_GRADE.put("A05010", "3");
		JOB_NAME.put("A05010", "전기기사(실내)");
		JOB_GRADE.put("A05011", "3");
		JOB_NAME.put("A05011", "배관공(실내)");
		JOB_GRADE.put("A05012", "3");
		JOB_NAME.put("A05012", "가구제조원");
		JOB_GRADE.put("A05013", "3");
		JOB_NAME.put("A05013", "봉제원");
		JOB_GRADE.put("A05014", "3");
		JOB_NAME.put("A05014", "인쇄원");
		JOB_GRADE.put("A05015", "3");
		JOB_NAME.put("A05015", "용접공(실내)");
		JOB_GRADE.put("A06001", "3");
		JOB_NAME.put("A06001", "택시운전사");
		JOB_GRADE.put("A06002", "3");
		JOB_NAME.put("A06002", "버스운전사");
		JOB_GRADE.put("A06003", "3");
		JOB_NAME.put("A06003", "자가용운전자");
		JOB_GRADE.put("A06004", "3");
		JOB_NAME.put("A06004", "대리운전기사");
		JOB_GRADE.put("A06005", "3");
		JOB_NAME.put("A06005", "배달원(사륜차)");
		JOB_GRADE.put("A06006", "3");
		JOB_NAME.put("A06006", "택배기사(사륜차)");
		JOB_GRADE.put("A06007", "3");
		JOB_NAME.put("A06007", "화물차운전사(1톤)");
		JOB_GRADE.put("A06008", "3");
		JOB_NAME.put("A06008", "견인차운전사");
		JOB_GRADE.put("A06009", "3");
		JOB_NAME.put("A06009", "구급차운전사");
		JOB_GRADE.put("A07001", "4");
		JOB_NAME.put("A07001", "화물차운전사(대형)");
		JOB_GRADE.put("A07002", "4");
		JOB_NAME.put("A07002", "건설기계운전원");
		JOB_GRADE.put("A07003", "4");
		JOB_NAME.put("A07003", "지게차운전원");
		JOB_GRADE.put("A07004", "4");
		JOB_NAME.put("A07004", "배달원(이륜차)");
		JOB_GRADE.put("A07005", "4");
		JOB_NAME.put("A07005", "퀵서비스기사(이륜차)");
		JOB_GRADE.put("A07006", "4");
		JOB_NAME.put("A07006", "건설 일용직");
		JOB_GRADE.put("A07007", "4");
		JOB_NAME.put("A07007", "철근공");
		JOB_GRADE.put("A07008", "4");
		JOB_NAME.put("A07008", "목공(건설)");
		JOB_GRADE.put("A07009", "4");
		JOB_NAME.put("A07009", "미장공");
		JOB_GRADE.put("A07010", "4");
		JOB_NAME.put("A07010", "도장공(외벽)");
		JOB_GRADE.put("A07011", "4");
		JOB_NAME.put("A07011", "전기공사원(옥외)");
		JOB_GRADE.put("A07012", "4");
		JOB_NAME.put("A07012", "통신선로공");
		JOB_GRADE.put("A07013", "4");
		JOB_NAME.put("A07013", "어업 종사자(연안)");
		JOB_GRADE.put("A07014", "4");
		JOB_NAME.put("A07014", "경찰관(외근)");
		JOB_GRADE.put("A07015", "4");
		JOB_NAME.put("A07015", "소방관(내근)");
		JOB_GRADE.put("A07016", "4");
		JOB_NAME.put("A07016", "경호원");
		JOB_GRADE.put("A07017", "4");
		JOB_NAME.put("A07017", "헬스트레이너");
		JOB_GRADE.put("A07018", "4");
		JOB_NAME.put("A07018", "프로운동선수(비접촉)");
		JOB_GRADE.put("A08001", "5");
		JOB_NAME.put("A08001", "고층건물 외벽공");
		JOB_GRADE.put("A08002", "5");
		JOB_NAME.put("A08002", "철골조립공");
		JOB_GRADE.put("A08003", "5");
		JOB_NAME.put("A08003", "탑크레인운전원");
		JOB_GRADE.put("A08004", "5");
		JOB_NAME.put("A08004", "해저작업 잠수부");
		JOB_GRADE.put("A08005", "5");
		JOB_NAME.put("A08005", "원양어선원");
		JOB_GRADE.put("A08006", "5");
		JOB_NAME.put("A08006", "광부(갱내)");
		JOB_GRADE.put("A08007", "5");
		JOB_NAME.put("A08007", "발파원");
		JOB_GRADE.put("A08008", "5");
		JOB_NAME.put("A08008", "폭발물처리원");
		JOB_GRADE.put("A08009", "5");
		JOB_NAME.put("A08009", "소방관(현장진압)");
		JOB_GRADE.put("A08010", "5");
		JOB_NAME.put("A08010", "특전사/특수부대원");
		JOB_GRADE.put("A08011", "5");
		JOB_NAME.put("A08011", "스턴트맨");
		JOB_GRADE.put("A08012", "5");
		JOB_NAME.put("A08012", "프로레슬러");
		JOB_GRADE.put("A08013", "5");
		JOB_NAME.put("A08013", "격투기선수");
		JOB_GRADE.put("A08014", "5");
		JOB_NAME.put("A08014", "카레이서");
		JOB_GRADE.put("A08015", "5");
		JOB_NAME.put("A08015", "산악구조대원");
		JOB_GRADE.put("A08016", "5");
		JOB_NAME.put("A08016", "벌목원");
		JOB_GRADE.put("A08017", "5");
		JOB_NAME.put("A08017", "송전탑작업원");
		JOB_GRADE.put("A08018", "5");
		JOB_NAME.put("A08018", "석면해체작업원");
		// 2019.03.04 오지은 CSR-2019-0088 : 배달원(이륜차) 5급 -> 4급 (보험업법 개정)
		// JOB_GRADE.put("A07004", "5");
	}

	/* ----------------------------------------------------------------------
	 * 질병분류코드(KCD-7) 주요 코드명
	 * ---------------------------------------------------------------------- */
	private static final Map<String, String> KCD_NAME = new HashMap<String, String>();
	static {
		KCD_NAME.put("A09", "감염성 및 상세불명 기원의 기타 위장염 및 결장염");
		KCD_NAME.put("A15", "호흡기결핵");
		KCD_NAME.put("B18", "만성 바이러스간염");
		KCD_NAME.put("B20", "인체면역결핍바이러스병");
		KCD_NAME.put("C16", "위의 악성신생물");
		KCD_NAME.put("C18", "결장의 악성신생물");
		KCD_NAME.put("C22", "간 및 간내 담관의 악성신생물");
		KCD_NAME.put("C25", "췌장의 악성신생물");
		KCD_NAME.put("C34", "기관지 및 폐의 악성신생물");
		KCD_NAME.put("C50", "유방의 악성신생물");
		KCD_NAME.put("C53", "자궁경부의 악성신생물");
		KCD_NAME.put("C61", "전립선의 악성신생물");
		KCD_NAME.put("C73", "갑상선의 악성신생물");
		KCD_NAME.put("C91", "림프성 백혈병");
		KCD_NAME.put("C92", "골수성 백혈병");
		KCD_NAME.put("D05", "유방의 제자리암종");
		KCD_NAME.put("D06", "자궁경부의 제자리암종");
		KCD_NAME.put("D12", "결장, 직장, 항문 및 항문관의 양성 신생물");
		KCD_NAME.put("D25", "자궁의 평활근종");
		KCD_NAME.put("D35", "기타 및 상세불명의 내분비선의 양성 신생물");
		KCD_NAME.put("E03", "기타 갑상선기능저하증");
		KCD_NAME.put("E04", "기타 비독성 갑상선종");
		KCD_NAME.put("E05", "갑상선중독증[갑상선기능항진증]");
		KCD_NAME.put("E10", "1형 당뇨병");
		KCD_NAME.put("E11", "2형 당뇨병");
		KCD_NAME.put("E14", "상세불명의 당뇨병");
		KCD_NAME.put("E66", "비만");
		KCD_NAME.put("E78", "지단백질대사장애 및 기타 지질증");
		KCD_NAME.put("F00", "알츠하이머병에서의 치매");
		KCD_NAME.put("F01", "혈관성 치매");
		KCD_NAME.put("F03", "상세불명의 치매");
		KCD_NAME.put("F10", "알코올 사용에 의한 정신 및 행동 장애");
		KCD_NAME.put("F20", "조현병");
		KCD_NAME.put("F31", "양극성 정동장애");
		KCD_NAME.put("F32", "우울에피소드");
		KCD_NAME.put("F33", "재발성 우울장애");
		KCD_NAME.put("F41", "기타 불안장애");
		KCD_NAME.put("G20", "파킨슨병");
		KCD_NAME.put("G30", "알츠하이머병");
		KCD_NAME.put("G40", "뇌전증");
		KCD_NAME.put("G43", "편두통");
		KCD_NAME.put("G47", "수면장애");
		KCD_NAME.put("H25", "노년백내장");
		KCD_NAME.put("H26", "기타 백내장");
		KCD_NAME.put("H40", "녹내장");
		KCD_NAME.put("H52", "굴절 및 조절의 장애");
		KCD_NAME.put("I10", "본태성(일차성) 고혈압");
		KCD_NAME.put("I11", "고혈압성 심장병");
		KCD_NAME.put("I12", "고혈압성 신장병");
		KCD_NAME.put("I20", "협심증");
		KCD_NAME.put("I21", "급성 심근경색증");
		KCD_NAME.put("I25", "만성 허혈심장병");
		KCD_NAME.put("I34", "비류마티스성 승모판장애");
		KCD_NAME.put("I48", "심방세동 및 조동");
		KCD_NAME.put("I50", "심부전");
		KCD_NAME.put("I60", "지주막하출혈");
		KCD_NAME.put("I61", "뇌내출혈");
		KCD_NAME.put("I63", "뇌경색증");
		KCD_NAME.put("I67", "기타 뇌혈관질환");
		KCD_NAME.put("I83", "하지의 정맥류");
		KCD_NAME.put("J18", "상세불명 병원체의 폐렴");
		KCD_NAME.put("J30", "혈관운동성 및 앨러지성 비염");
		KCD_NAME.put("J44", "기타 만성 폐쇄성 폐질환");
		KCD_NAME.put("J45", "천식");
		KCD_NAME.put("K02", "치아우식");
		KCD_NAME.put("K04", "치수 및 근단주위조직의 질환");
		KCD_NAME.put("K05", "치은염 및 치주질환");
		KCD_NAME.put("K08", "치아 및 지지구조의 기타 장애");
		KCD_NAME.put("K21", "위-식도역류병");
		KCD_NAME.put("K25", "위궤양");
		KCD_NAME.put("K26", "십이지장궤양");
		KCD_NAME.put("K29", "위염 및 십이지장염");
		KCD_NAME.put("K35", "급성 충수염");
		KCD_NAME.put("K40", "사타구니탈장");
		KCD_NAME.put("K50", "크론병");
		KCD_NAME.put("K51", "궤양성 대장염");
		KCD_NAME.put("K58", "과민대장증후군");
		KCD_NAME.put("K63", "장의 기타 질환");
		KCD_NAME.put("K70", "알코올성 간질환");
		KCD_NAME.put("K72", "달리 분류되지 않은 간기능상실");
		KCD_NAME.put("K73", "달리 분류되지 않은 만성 간염");
		KCD_NAME.put("K74", "간의 섬유증 및 경변증");
		KCD_NAME.put("K76", "기타 간질환");
		KCD_NAME.put("K80", "담석증");
		KCD_NAME.put("K85", "급성 췌장염");
		KCD_NAME.put("L40", "건선");
		KCD_NAME.put("M05", "혈청검사양성 류마티스관절염");
		KCD_NAME.put("M17", "무릎관절증");
		KCD_NAME.put("M48", "기타 척추병증");
		KCD_NAME.put("M50", "경추간판장애");
		KCD_NAME.put("M51", "기타 추간판장애");
		KCD_NAME.put("M54", "등통증");
		KCD_NAME.put("M75", "어깨병변");
		KCD_NAME.put("M81", "병적 골절이 없는 골다공증");
		KCD_NAME.put("N18", "만성 신장병");
		KCD_NAME.put("N20", "신장 및 요관의 결석");
		KCD_NAME.put("N40", "전립선증식증");
		KCD_NAME.put("N60", "양성 유방이형성증");
		KCD_NAME.put("N80", "자궁내막증");
		KCD_NAME.put("N83", "난소, 난관 및 넓은인대의 비염증성 장애");
		KCD_NAME.put("O80", "단일 자연분만");
		KCD_NAME.put("O82", "제왕절개에 의한 단일분만");
		KCD_NAME.put("Q21", "심장중격의 선천기형");
		KCD_NAME.put("R51", "두통");
		KCD_NAME.put("S06", "두개내손상");
		KCD_NAME.put("S32", "요추 및 골반의 골절");
		KCD_NAME.put("S52", "아래팔의 골절");
		KCD_NAME.put("S82", "발목을 포함한 아래다리의 골절");
		KCD_NAME.put("S83", "무릎의 관절 및 인대의 탈구, 염좌 및 긴장");
		KCD_NAME.put("T14", "신체 상세불명 부위의 손상");
	}
}
