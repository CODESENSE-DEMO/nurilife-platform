/******************************************************************************
 * 패키지명 : PKG_CMM_UTIL
 * 설    명 : 공통 함수 (보험나이, 코드명, 마스킹, 영업일)
 * DB       : NBSDB (스키마 NBSAPP)
 * 인코딩   : MS949 (운영 DB 서버 툴에서 그대로 내려받은 파일)
 * 배포     : DBA 승인 후 수동 컴파일 (SQL*Plus @파일명)
 ******************************************************************************/
CREATE OR REPLACE PACKAGE NBSAPP.PKG_CMM_UTIL AS
  FUNCTION FN_INS_AGE (P_BIRTH_DT IN VARCHAR2, P_BASE_DT IN VARCHAR2) RETURN NUMBER;
  FUNCTION FN_MAN_AGE (P_BIRTH_DT IN VARCHAR2, P_BASE_DT IN VARCHAR2) RETURN NUMBER;
  FUNCTION FN_CODE_NM (P_CODE_ID IN VARCHAR2, P_CODE IN VARCHAR2) RETURN VARCHAR2;
  FUNCTION FN_MASK_JUMIN (P_JUMIN IN VARCHAR2) RETURN VARCHAR2;
  FUNCTION FN_NEXT_BIZ_DAY (P_BASE_DT IN VARCHAR2) RETURN VARCHAR2;
END PKG_CMM_UTIL;
/
