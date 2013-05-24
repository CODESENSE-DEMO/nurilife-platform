/******************************************************************************
 * 패키지명 : PKG_CMM_UTIL
 * 설    명 : 공통 함수 (보험나이, 코드명, 마스킹, 영업일)
 * DB       : NBSDB (스키마 NBSAPP)
 * 인코딩   : MS949 (운영 DB 서버 툴에서 그대로 내려받은 파일)
 * 배포     : DBA 승인 후 수동 컴파일 (SQL*Plus @파일명)
 ******************************************************************************/
CREATE OR REPLACE PACKAGE BODY NBSAPP.PKG_CMM_UTIL AS

  /* 보험나이 : 만나이 + 6개월 이상 끝수 올림. MONTHS_BETWEEN 의 일자 단위 소수를 반올림으로 처리 */
  FUNCTION FN_INS_AGE (P_BIRTH_DT IN VARCHAR2, P_BASE_DT IN VARCHAR2) RETURN NUMBER IS
  BEGIN
      RETURN ROUND(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(P_BIRTH_DT, 'YYYYMMDD')) / 12);
  END FN_INS_AGE;

  FUNCTION FN_MAN_AGE (P_BIRTH_DT IN VARCHAR2, P_BASE_DT IN VARCHAR2) RETURN NUMBER IS
  BEGIN
      RETURN TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(P_BIRTH_DT, 'YYYYMMDD')) / 12);
  END FN_MAN_AGE;

  FUNCTION FN_CODE_NM (P_CODE_ID IN VARCHAR2, P_CODE IN VARCHAR2) RETURN VARCHAR2 IS
      V_NM VARCHAR2(100);
  BEGIN
      SELECT CODE_NM INTO V_NM FROM TB_CMM_CODE_DETAIL WHERE CODE_ID = P_CODE_ID AND CODE = P_CODE;
      RETURN V_NM;
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          RETURN NULL;
  END FN_CODE_NM;

  FUNCTION FN_MASK_JUMIN (P_JUMIN IN VARCHAR2) RETURN VARCHAR2 IS
  BEGIN
      RETURN SUBSTR(REPLACE(P_JUMIN, '-', ''), 1, 6) || '-' || SUBSTR(REPLACE(P_JUMIN, '-', ''), 7, 1) || '******';
  END FN_MASK_JUMIN;

  /* 다음 영업일 : TB_CMM_HOLIDAY 미구축으로 주말만 제외 (2014 이후 공휴일은 Java CmmUtil 에서 처리) */
  FUNCTION FN_NEXT_BIZ_DAY (P_BASE_DT IN VARCHAR2) RETURN VARCHAR2 IS
      V_DT DATE := TO_DATE(P_BASE_DT, 'YYYYMMDD');
  BEGIN
      WHILE TO_CHAR(V_DT, 'D') IN ('1', '7') LOOP
          V_DT := V_DT + 1;
      END LOOP;
      RETURN TO_CHAR(V_DT, 'YYYYMMDD');
  END FN_NEXT_BIZ_DAY;

END PKG_CMM_UTIL;
/
