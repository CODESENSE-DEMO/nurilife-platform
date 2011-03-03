package kr.co.nurilife.nbs.cmm.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * @Class Name : DateUtil.java
 * @Description : 날짜 유틸 (1차 구축 공통팀 작성)
 *                ※ 2014년 이후 신규 개발은 CmmUtil 사용. 기존 화면 호환을 위해 유지.
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     김성훈        최초생성
 * @ 2012.12.03     이정민        만나이 계산 추가
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
public class DateUtil {

	private DateUtil() {
	}

	/**
	 * 오늘 (yyyyMMdd)
	 */
	public static String getToday() {
		return new SimpleDateFormat("yyyyMMdd").format(new Date());
	}

	/**
	 * 현재 일시 (yyyyMMddHHmmss)
	 */
	public static String getNow() {
		return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
	}

	/**
	 * 날짜 더하기
	 */
	public static String addDay(String yyyymmdd, int days) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Calendar cal = Calendar.getInstance();
			cal.setTime(sdf.parse(yyyymmdd));
			cal.add(Calendar.DATE, days);
			return sdf.format(cal.getTime());
		} catch (ParseException e) {
			throw new IllegalArgumentException("날짜 형식 오류 : " + yyyymmdd, e);
		}
	}

	/**
	 * 월 더하기
	 */
	public static String addMonth(String yyyymmdd, int months) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Calendar cal = Calendar.getInstance();
			cal.setTime(sdf.parse(yyyymmdd));
			cal.add(Calendar.MONTH, months);
			return sdf.format(cal.getTime());
		} catch (ParseException e) {
			throw new IllegalArgumentException("날짜 형식 오류 : " + yyyymmdd, e);
		}
	}

	/**
	 * 두 날짜 사이 일수 (to - from)
	 */
	public static int diffDays(String from, String to) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			long diff = sdf.parse(to).getTime() - sdf.parse(from).getTime();
			return (int) (diff / (1000L * 60 * 60 * 24));
		} catch (ParseException e) {
			throw new IllegalArgumentException("날짜 형식 오류 : " + from + ", " + to, e);
		}
	}

	/**
	 * 만나이
	 */
	public static int getManAge(String birth, String baseDt) {
		int age = Integer.parseInt(baseDt.substring(0, 4)) - Integer.parseInt(birth.substring(0, 4));
		if (baseDt.substring(4, 8).compareTo(birth.substring(4, 8)) < 0) {
			age--;
		}
		return age;
	}
}
