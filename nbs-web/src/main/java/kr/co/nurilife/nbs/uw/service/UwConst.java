package kr.co.nurilife.nbs.uw.service;

/**
 * @Class Name : UwConst.java
 * @Description : 심사 상수
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     박지영        최초생성
 * @ 2016.08.22     최동욱        연기(05) 결과코드 추가
 * @ 2019.06.03     정수진        간편심사 고지항목 추가
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
public final class UwConst {

	private UwConst() {
	}

	/** 심사결과 : 정상인수 */
	public static final String RESULT_NORMAL = "01";
	/** 심사결과 : 조건부인수 (할증/부담보/감액) */
	public static final String RESULT_COND = "02";
	/** 심사결과 : 보류 (추가서류/건강검진 필요) */
	public static final String RESULT_HOLD = "03";
	/** 심사결과 : 거절 */
	public static final String RESULT_REJECT = "04";
	/** 심사결과 : 연기 (일정기간 경과 후 재청약) */
	public static final String RESULT_DEFER = "05";

	/** 심사등급 : 우량체 */
	public static final String GRADE_PREFER = "1";
	/** 심사등급 : 표준체 */
	public static final String GRADE_STD = "2";
	/** 심사등급 : 표준미달체 */
	public static final String GRADE_SUBSTD = "3";

	/** 청약상태 */
	public static final String STAT_RECEIPT = "10";
	public static final String STAT_JUDGING = "20";
	public static final String STAT_JUDGED = "30";
	public static final String STAT_ISSUED = "40";
	public static final String STAT_RETURN = "50";
	public static final String STAT_WITHDRAW = "60";
	public static final String STAT_REJECT = "90";

	/** 누적 사망보험금 한도 (원) - 일반심사 */
	public static final long ACCUM_DEATH_LIMIT = 2000000000L;
	/** 누적 사망보험금 한도 (원) - 간편심사 */
	public static final long ACCUM_DEATH_LIMIT_SIMPLE = 300000000L;
	/** 재정심사 대상 가입금액 (원) */
	public static final long FINANCIAL_UW_AMT = 500000000L;
	/** 건강검진 대상 가입금액 (원) */
	public static final long MEDICAL_UW_AMT = 300000000L;

	/** BMI 기준 */
	public static final double BMI_REJECT = 35.0;
	public static final double BMI_SUBSTD = 30.0;
	public static final double BMI_LOW = 17.0;

	/** 상법 제732조 : 15세 미만자 사망보장 불가 */
	public static final int MIN_DEATH_COVER_AGE = 15;

	/** 요청서류 */
	public static final String DOC_DIAG = "D01";      // 진단서
	public static final String DOC_MEDICAL = "D02";   // 건강검진
	public static final String DOC_INCOME = "D03";    // 소득증빙
	public static final String DOC_JOB = "D04";       // 재직증명
	public static final String DOC_TREAT = "D05";     // 진료기록
	public static final String DOC_QUESTION = "D06";  // 질병별 추가질문서
	public static final String DOC_VISA = "D07";      // 외국인등록증/체류자격
	public static final String DOC_PARENT = "D08";    // 친권자 동의서

	/** 특약유형 */
	public static final String RIDER_DEATH = "01";
	public static final String RIDER_DISEASE = "02";
	public static final String RIDER_INJURY = "03";
	public static final String RIDER_HOSPITAL = "04";
	public static final String RIDER_SURGERY = "05";
	public static final String RIDER_DIAG = "06";
	public static final String RIDER_MR = "07";
	public static final String RIDER_WAIVER = "08";
}
