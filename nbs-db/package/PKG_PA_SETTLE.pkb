/******************************************************************************
 * 패키지명 : PKG_PA_SETTLE
 * 설    명 : 계약유지 정산 (해약환급금, 만기환급금, 부활 미납보험료)
 * DB       : NBSDB (스키마 NBSAPP)
 * 인코딩   : MS949 (운영 DB 서버 툴에서 그대로 내려받은 파일)
 * 배포     : DBA 승인 후 수동 컴파일 (SQL*Plus @파일명)
 ******************************************************************************/
CREATE OR REPLACE PACKAGE BODY NBSAPP.PKG_PA_SETTLE AS

  /*****************************************************************
   * 프로시저명 : PRC_SURRENDER_CALC
   * 설    명   : 해약환급금 계산 진입점 (nbs-web 해약 화면 /pa/settle/surrender.do 에서 호출)
   *              상품코드로 PRC_SURR_{상품} 을 호출한다.
   *****************************************************************/
  PROCEDURE PRC_SURRENDER_CALC (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_PROD_CD      VARCHAR2(5);
  BEGIN
      SELECT PROD_CD INTO V_PROD_CD FROM TB_NB_CONTRACT WHERE CONT_NO = P_CONT_NO;

      IF V_PROD_CD = 'L0101' THEN
          PRC_SURR_L0101(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0102' THEN
          PRC_SURR_L0102(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0103' THEN
          PRC_SURR_L0103(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0104' THEN
          PRC_SURR_L0104(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0105' THEN
          PRC_SURR_L0105(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0106' THEN
          PRC_SURR_L0106(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0201' THEN
          PRC_SURR_L0201(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0202' THEN
          PRC_SURR_L0202(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0203' THEN
          PRC_SURR_L0203(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0204' THEN
          PRC_SURR_L0204(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'L0205' THEN
          PRC_SURR_L0205(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0301' THEN
          PRC_SURR_H0301(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0302' THEN
          PRC_SURR_H0302(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0303' THEN
          PRC_SURR_H0303(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0304' THEN
          PRC_SURR_H0304(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0305' THEN
          PRC_SURR_H0305(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0306' THEN
          PRC_SURR_H0306(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0401' THEN
          PRC_SURR_H0401(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0402' THEN
          PRC_SURR_H0402(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0403' THEN
          PRC_SURR_H0403(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0404' THEN
          PRC_SURR_H0404(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0501' THEN
          PRC_SURR_H0501(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0502' THEN
          PRC_SURR_H0502(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0503' THEN
          PRC_SURR_H0503(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0504' THEN
          PRC_SURR_H0504(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0505' THEN
          PRC_SURR_H0505(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0601' THEN
          PRC_SURR_H0601(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0602' THEN
          PRC_SURR_H0602(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0603' THEN
          PRC_SURR_H0603(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0604' THEN
          PRC_SURR_H0604(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'A0701' THEN
          PRC_SURR_A0701(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'A0702' THEN
          PRC_SURR_A0702(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'A0703' THEN
          PRC_SURR_A0703(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'A0704' THEN
          PRC_SURR_A0704(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'S0801' THEN
          PRC_SURR_S0801(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'S0802' THEN
          PRC_SURR_S0802(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'S0803' THEN
          PRC_SURR_S0803(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0901' THEN
          PRC_SURR_H0901(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0902' THEN
          PRC_SURR_H0902(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSIF V_PROD_CD = 'H0903' THEN
          PRC_SURR_H0903(P_CONT_NO, P_BASE_DT, O_SURR_AMT, O_RESULT_CD);
      ELSE
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E099';
      END IF;
  EXCEPTION
      WHEN OTHERS THEN
          O_RESULT_CD := 'E999';
          RAISE;
  END PRC_SURRENDER_CALC;

  PROCEDURE PRC_MATURITY_CALC (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_PROD_CD      VARCHAR2(5);
  BEGIN
      SELECT PROD_CD INTO V_PROD_CD FROM TB_NB_CONTRACT WHERE CONT_NO = P_CONT_NO;
      IF V_PROD_CD = 'L0101' THEN
          PRC_MATU_L0101(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0102' THEN
          PRC_MATU_L0102(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0103' THEN
          PRC_MATU_L0103(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0104' THEN
          PRC_MATU_L0104(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0105' THEN
          PRC_MATU_L0105(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0106' THEN
          PRC_MATU_L0106(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0201' THEN
          PRC_MATU_L0201(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0202' THEN
          PRC_MATU_L0202(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0203' THEN
          PRC_MATU_L0203(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0204' THEN
          PRC_MATU_L0204(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'L0205' THEN
          PRC_MATU_L0205(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0301' THEN
          PRC_MATU_H0301(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0302' THEN
          PRC_MATU_H0302(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0303' THEN
          PRC_MATU_H0303(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0304' THEN
          PRC_MATU_H0304(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0305' THEN
          PRC_MATU_H0305(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0306' THEN
          PRC_MATU_H0306(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0401' THEN
          PRC_MATU_H0401(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0402' THEN
          PRC_MATU_H0402(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0403' THEN
          PRC_MATU_H0403(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0404' THEN
          PRC_MATU_H0404(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0501' THEN
          PRC_MATU_H0501(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0502' THEN
          PRC_MATU_H0502(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0503' THEN
          PRC_MATU_H0503(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0504' THEN
          PRC_MATU_H0504(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0505' THEN
          PRC_MATU_H0505(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0601' THEN
          PRC_MATU_H0601(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0602' THEN
          PRC_MATU_H0602(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0603' THEN
          PRC_MATU_H0603(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0604' THEN
          PRC_MATU_H0604(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'A0701' THEN
          PRC_MATU_A0701(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'A0702' THEN
          PRC_MATU_A0702(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'A0703' THEN
          PRC_MATU_A0703(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'A0704' THEN
          PRC_MATU_A0704(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'S0801' THEN
          PRC_MATU_S0801(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'S0802' THEN
          PRC_MATU_S0802(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'S0803' THEN
          PRC_MATU_S0803(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0901' THEN
          PRC_MATU_H0901(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0902' THEN
          PRC_MATU_H0902(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      ELSIF V_PROD_CD = 'H0903' THEN
          PRC_MATU_H0903(P_CONT_NO, O_MATU_AMT, O_TAX_AMT);
      END IF;
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_RESULT_CD := 'E001';
      WHEN OTHERS THEN
          O_RESULT_CD := 'E999';
          RAISE;
  END PRC_MATURITY_CALC;

  /*****************************************************************
   * 프로시저명 : PRC_REVIVAL_CALC
   * 설    명   : 부활 시 납입할 미납보험료 + 연체이자(연 8%)
   *              2016 성능 개선 : 수납 건수 조회를 동적 SQL 로 변경 (인덱스 힌트 추가 목적)
   *****************************************************************/
  PROCEDURE PRC_REVIVAL_CALC (
      P_CONT_NO      IN  VARCHAR2
    , P_FROM_DT      IN  VARCHAR2
    , O_UNPAID_CNT   OUT NUMBER
    , O_REVIVAL_AMT  OUT NUMBER
  ) IS
      V_SQL          VARCHAR2(2000);
      V_PAID_CNT     NUMBER;
      V_DUE_CNT      NUMBER;
      V_PREMIUM      NUMBER;
      V_CONT_DT      VARCHAR2(8);
  BEGIN
      SELECT PREMIUM, CONT_DT INTO V_PREMIUM, V_CONT_DT FROM TB_NB_CONTRACT WHERE CONT_NO = P_CONT_NO;

      V_SQL := 'SELECT /*+ INDEX(R IX_RC_RECEIPT_01) */ COUNT(*) FROM TB_RC_RECEIPT R '
            || ' WHERE R.CONT_NO = ''' || P_CONT_NO || ''''
            || '   AND R.RCPT_DT >= ''' || P_FROM_DT || '''';
      EXECUTE IMMEDIATE V_SQL INTO V_PAID_CNT;

      V_DUE_CNT := TRUNC(MONTHS_BETWEEN(SYSDATE, TO_DATE(P_FROM_DT, 'YYYYMMDD'))) + 1;
      O_UNPAID_CNT := GREATEST(V_DUE_CNT - V_PAID_CNT, 0);
      O_REVIVAL_AMT := O_UNPAID_CNT * V_PREMIUM + TRUNC(O_UNPAID_CNT * V_PREMIUM * 0.08 * O_UNPAID_CNT / 12);
  END PRC_REVIVAL_CALC;

  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0101
   * 설    명   : (무)누리든든종신보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 오지은 (2013.05.02)
   * 수정이력   : 2023.12.11 정수진 CSR-2023-0507 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0101 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.5
                         WHEN V_ELAPSED_YY = 1 THEN 8.1
                         WHEN V_ELAPSED_YY = 2 THEN 7.2
                         WHEN V_ELAPSED_YY = 3 THEN 6.3
                         WHEN V_ELAPSED_YY = 4 THEN 5.2
                         WHEN V_ELAPSED_YY = 5 THEN 4.5
                         WHEN V_ELAPSED_YY = 6 THEN 3.0
                         WHEN V_ELAPSED_YY = 7 THEN 2.2
                         WHEN V_ELAPSED_YY = 8 THEN 0.9
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.45 x (1 + 예정이율 2.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.45 * POWER(1 + 2.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0101;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0101
   * 설    명   : (무)누리든든종신보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0101 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0101;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0102
   * 설    명   : (무)누리평생종신보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 황보람 (2013.05.02)
   * 수정이력   : 2014.04.21 강민호 CSR-2014-0302 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0102 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.8
                         WHEN V_ELAPSED_YY = 1 THEN 8.1
                         WHEN V_ELAPSED_YY = 2 THEN 7.2
                         WHEN V_ELAPSED_YY = 3 THEN 6.6
                         WHEN V_ELAPSED_YY = 4 THEN 5.5
                         WHEN V_ELAPSED_YY = 5 THEN 3.9
                         WHEN V_ELAPSED_YY = 6 THEN 3.0
                         WHEN V_ELAPSED_YY = 7 THEN 2.4
                         WHEN V_ELAPSED_YY = 8 THEN 1.3
                         WHEN V_ELAPSED_YY = 9 THEN 0.4
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.45 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.45 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0102;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0102
   * 설    명   : (무)누리평생종신보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0102 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0102;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0103
   * 설    명   : (무)누리스마트종신보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 임재현 (2013.05.02)
   * 수정이력   : 2019.06.27 장혜린 CSR-2019-0095 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0103 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.4
                         WHEN V_ELAPSED_YY = 1 THEN 8.8
                         WHEN V_ELAPSED_YY = 2 THEN 7.2
                         WHEN V_ELAPSED_YY = 3 THEN 6.2
                         WHEN V_ELAPSED_YY = 4 THEN 5.4
                         WHEN V_ELAPSED_YY = 5 THEN 4.3
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 2.4
                         WHEN V_ELAPSED_YY = 8 THEN 0.9
                         WHEN V_ELAPSED_YY = 9 THEN 0.3
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.45 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.45 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0103;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0103
   * 설    명   : (무)누리스마트종신보험 만기환급금 계산 (기납입보험료의 0%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0103 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 0 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0103;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0104
   * 설    명   : (무)누리하이브리드종신보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 박지영 (2013.05.02)
   * 수정이력   : 2021.02.20 강민호 CSR-2021-0658 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0104 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.3
                         WHEN V_ELAPSED_YY = 1 THEN 8.5
                         WHEN V_ELAPSED_YY = 2 THEN 7.4
                         WHEN V_ELAPSED_YY = 3 THEN 6.2
                         WHEN V_ELAPSED_YY = 4 THEN 5.5
                         WHEN V_ELAPSED_YY = 5 THEN 4.6
                         WHEN V_ELAPSED_YY = 6 THEN 3.6
                         WHEN V_ELAPSED_YY = 7 THEN 1.9
                         WHEN V_ELAPSED_YY = 8 THEN 1.4
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.45 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.45 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0104;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0104
   * 설    명   : (무)누리하이브리드종신보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0104 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0104;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0105
   * 설    명   : (무)누리경영인정기종신보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 신미경 (2013.05.02)
   * 수정이력   : 2024.09.01 윤태식 CSR-2024-0798 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0105 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.5
                         WHEN V_ELAPSED_YY = 1 THEN 8.6
                         WHEN V_ELAPSED_YY = 2 THEN 7.6
                         WHEN V_ELAPSED_YY = 3 THEN 6.7
                         WHEN V_ELAPSED_YY = 4 THEN 5.1
                         WHEN V_ELAPSED_YY = 5 THEN 4.0
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 2.3
                         WHEN V_ELAPSED_YY = 8 THEN 1.5
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.45 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.45 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0105;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0105
   * 설    명   : (무)누리경영인정기종신보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0105 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0105;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0106
   * 설    명   : (무)누리간편종신보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 임재현 (2013.05.02)
   * 수정이력   : 2017.07.23 오지은 CSR-2017-0711 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0106 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.3
                         WHEN V_ELAPSED_YY = 1 THEN 8.6
                         WHEN V_ELAPSED_YY = 2 THEN 7.0
                         WHEN V_ELAPSED_YY = 3 THEN 6.7
                         WHEN V_ELAPSED_YY = 4 THEN 5.1
                         WHEN V_ELAPSED_YY = 5 THEN 4.0
                         WHEN V_ELAPSED_YY = 6 THEN 3.3
                         WHEN V_ELAPSED_YY = 7 THEN 2.0
                         WHEN V_ELAPSED_YY = 8 THEN 0.9
                         WHEN V_ELAPSED_YY = 9 THEN 0.4
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.45 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.45 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0106;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0106
   * 설    명   : (무)누리간편종신보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0106 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0106;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0201
   * 설    명   : (무)누리든든정기보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 최동욱 (2013.05.02)
   * 수정이력   : 2022.12.18 오지은 CSR-2022-0500 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0201 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.1
                         WHEN V_ELAPSED_YY = 1 THEN 8.8
                         WHEN V_ELAPSED_YY = 2 THEN 7.5
                         WHEN V_ELAPSED_YY = 3 THEN 6.3
                         WHEN V_ELAPSED_YY = 4 THEN 5.4
                         WHEN V_ELAPSED_YY = 5 THEN 4.4
                         WHEN V_ELAPSED_YY = 6 THEN 3.5
                         WHEN V_ELAPSED_YY = 7 THEN 1.8
                         WHEN V_ELAPSED_YY = 8 THEN 0.8
                         WHEN V_ELAPSED_YY = 9 THEN 0.4
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.06 x (1 + 예정이율 2.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.06 * POWER(1 + 2.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0201;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0201
   * 설    명   : (무)누리든든정기보험 만기환급금 계산 (기납입보험료의 0%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0201 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 0 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0201;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0202
   * 설    명   : (무)누리가족사랑정기보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 김성훈 (2013.05.02)
   * 수정이력   : 2019.10.15 윤태식 CSR-2019-0251 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0202 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.9
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.6
                         WHEN V_ELAPSED_YY = 3 THEN 6.0
                         WHEN V_ELAPSED_YY = 4 THEN 5.5
                         WHEN V_ELAPSED_YY = 5 THEN 4.1
                         WHEN V_ELAPSED_YY = 6 THEN 3.3
                         WHEN V_ELAPSED_YY = 7 THEN 1.9
                         WHEN V_ELAPSED_YY = 8 THEN 1.3
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.06 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.06 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0202;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0202
   * 설    명   : (무)누리가족사랑정기보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0202 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0202;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0203
   * 설    명   : (무)누리체증형정기보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 황보람 (2013.05.02)
   * 수정이력   : 2012.01.08 임재현 CSR-2012-0557 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0203 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.4
                         WHEN V_ELAPSED_YY = 1 THEN 8.7
                         WHEN V_ELAPSED_YY = 2 THEN 7.1
                         WHEN V_ELAPSED_YY = 3 THEN 6.4
                         WHEN V_ELAPSED_YY = 4 THEN 5.6
                         WHEN V_ELAPSED_YY = 5 THEN 4.4
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 2.1
                         WHEN V_ELAPSED_YY = 8 THEN 1.4
                         WHEN V_ELAPSED_YY = 9 THEN 0.3
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.06 x (1 + 예정이율 2.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.06 * POWER(1 + 2.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0203;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0203
   * 설    명   : (무)누리체증형정기보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0203 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0203;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0204
   * 설    명   : (무)누리온라인정기보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 정수진 (2013.05.02)
   * 수정이력   : 2013.12.11 정수진 CSR-2013-0765 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0204 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.8
                         WHEN V_ELAPSED_YY = 1 THEN 8.7
                         WHEN V_ELAPSED_YY = 2 THEN 7.3
                         WHEN V_ELAPSED_YY = 3 THEN 6.7
                         WHEN V_ELAPSED_YY = 4 THEN 5.1
                         WHEN V_ELAPSED_YY = 5 THEN 4.4
                         WHEN V_ELAPSED_YY = 6 THEN 3.2
                         WHEN V_ELAPSED_YY = 7 THEN 2.4
                         WHEN V_ELAPSED_YY = 8 THEN 1.3
                         WHEN V_ELAPSED_YY = 9 THEN 0.2
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.06 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.06 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0204;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0204
   * 설    명   : (무)누리온라인정기보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0204 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0204;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_L0205
   * 설    명   : (무)누리대출안심정기보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 윤태식 (2013.05.02)
   * 수정이력   : 2024.06.10 조은비 CSR-2024-0082 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_L0205 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.6
                         WHEN V_ELAPSED_YY = 1 THEN 8.5
                         WHEN V_ELAPSED_YY = 2 THEN 7.1
                         WHEN V_ELAPSED_YY = 3 THEN 6.4
                         WHEN V_ELAPSED_YY = 4 THEN 5.6
                         WHEN V_ELAPSED_YY = 5 THEN 4.4
                         WHEN V_ELAPSED_YY = 6 THEN 3.5
                         WHEN V_ELAPSED_YY = 7 THEN 2.1
                         WHEN V_ELAPSED_YY = 8 THEN 1.0
                         WHEN V_ELAPSED_YY = 9 THEN 0.3
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.06 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.06 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_L0205;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_L0205
   * 설    명   : (무)누리대출안심정기보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_L0205 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_L0205;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0301
   * 설    명   : (무)누리암보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 박지영 (2013.05.02)
   * 수정이력   : 2015.06.09 한승우 CSR-2015-0545 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0301 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.5
                         WHEN V_ELAPSED_YY = 1 THEN 8.7
                         WHEN V_ELAPSED_YY = 2 THEN 7.1
                         WHEN V_ELAPSED_YY = 3 THEN 6.7
                         WHEN V_ELAPSED_YY = 4 THEN 5.6
                         WHEN V_ELAPSED_YY = 5 THEN 4.2
                         WHEN V_ELAPSED_YY = 6 THEN 3.5
                         WHEN V_ELAPSED_YY = 7 THEN 1.8
                         WHEN V_ELAPSED_YY = 8 THEN 1.2
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.2 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.2 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0301;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0301
   * 설    명   : (무)누리암보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0301 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0301;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0302
   * 설    명   : (무)누리든든암보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 윤태식 (2013.05.02)
   * 수정이력   : 2024.10.13 김성훈 CSR-2024-0455 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0302 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.1
                         WHEN V_ELAPSED_YY = 1 THEN 8.5
                         WHEN V_ELAPSED_YY = 2 THEN 7.4
                         WHEN V_ELAPSED_YY = 3 THEN 6.7
                         WHEN V_ELAPSED_YY = 4 THEN 5.4
                         WHEN V_ELAPSED_YY = 5 THEN 3.9
                         WHEN V_ELAPSED_YY = 6 THEN 3.5
                         WHEN V_ELAPSED_YY = 7 THEN 1.9
                         WHEN V_ELAPSED_YY = 8 THEN 1.0
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.2 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.2 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0302;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0302
   * 설    명   : (무)누리든든암보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0302 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0302;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0303
   * 설    명   : (무)누리간편암보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 한승우 (2013.05.02)
   * 수정이력   : 2019.07.27 임재현 CSR-2019-0232 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0303 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.7
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.8
                         WHEN V_ELAPSED_YY = 3 THEN 6.6
                         WHEN V_ELAPSED_YY = 4 THEN 5.0
                         WHEN V_ELAPSED_YY = 5 THEN 4.0
                         WHEN V_ELAPSED_YY = 6 THEN 3.0
                         WHEN V_ELAPSED_YY = 7 THEN 2.0
                         WHEN V_ELAPSED_YY = 8 THEN 1.1
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.2 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.2 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0303;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0303
   * 설    명   : (무)누리간편암보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0303 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0303;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0304
   * 설    명   : (무)누리재진단암보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 강민호 (2013.05.02)
   * 수정이력   : 2014.01.27 박지영 CSR-2014-0670 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0304 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.5
                         WHEN V_ELAPSED_YY = 1 THEN 8.5
                         WHEN V_ELAPSED_YY = 2 THEN 7.2
                         WHEN V_ELAPSED_YY = 3 THEN 6.0
                         WHEN V_ELAPSED_YY = 4 THEN 5.5
                         WHEN V_ELAPSED_YY = 5 THEN 4.6
                         WHEN V_ELAPSED_YY = 6 THEN 3.3
                         WHEN V_ELAPSED_YY = 7 THEN 2.4
                         WHEN V_ELAPSED_YY = 8 THEN 1.4
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.2 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.2 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0304;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0304
   * 설    명   : (무)누리재진단암보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0304 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0304;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0305
   * 설    명   : (무)누리표적항암보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 강민호 (2013.05.02)
   * 수정이력   : 2013.04.17 정수진 CSR-2013-0735 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0305 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.5
                         WHEN V_ELAPSED_YY = 1 THEN 8.4
                         WHEN V_ELAPSED_YY = 2 THEN 7.2
                         WHEN V_ELAPSED_YY = 3 THEN 6.7
                         WHEN V_ELAPSED_YY = 4 THEN 5.0
                         WHEN V_ELAPSED_YY = 5 THEN 4.4
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 2.5
                         WHEN V_ELAPSED_YY = 8 THEN 0.9
                         WHEN V_ELAPSED_YY = 9 THEN 0.4
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.2 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.2 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0305;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0305
   * 설    명   : (무)누리표적항암보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0305 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0305;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0306
   * 설    명   : (무)누리여성암보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 오지은 (2013.05.02)
   * 수정이력   : 2012.09.14 박지영 CSR-2012-0482 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0306 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.1
                         WHEN V_ELAPSED_YY = 1 THEN 8.1
                         WHEN V_ELAPSED_YY = 2 THEN 7.8
                         WHEN V_ELAPSED_YY = 3 THEN 6.6
                         WHEN V_ELAPSED_YY = 4 THEN 5.2
                         WHEN V_ELAPSED_YY = 5 THEN 4.0
                         WHEN V_ELAPSED_YY = 6 THEN 2.8
                         WHEN V_ELAPSED_YY = 7 THEN 1.9
                         WHEN V_ELAPSED_YY = 8 THEN 0.7
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.2 x (1 + 예정이율 2.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.2 * POWER(1 + 2.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0306;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0306
   * 설    명   : (무)누리여성암보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0306 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0306;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0401
   * 설    명   : (무)누리CI보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 권혁진 (2013.05.02)
   * 수정이력   : 2014.07.28 윤태식 CSR-2014-0184 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0401 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.4
                         WHEN V_ELAPSED_YY = 1 THEN 8.1
                         WHEN V_ELAPSED_YY = 2 THEN 7.3
                         WHEN V_ELAPSED_YY = 3 THEN 6.1
                         WHEN V_ELAPSED_YY = 4 THEN 4.9
                         WHEN V_ELAPSED_YY = 5 THEN 3.9
                         WHEN V_ELAPSED_YY = 6 THEN 2.9
                         WHEN V_ELAPSED_YY = 7 THEN 2.5
                         WHEN V_ELAPSED_YY = 8 THEN 1.0
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.24 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.24 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0401;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0401
   * 설    명   : (무)누리CI보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0401 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0401;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0402
   * 설    명   : (무)누리3대질병보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 정수진 (2013.05.02)
   * 수정이력   : 2013.10.27 오지은 CSR-2013-0702 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0402 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.9
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.3
                         WHEN V_ELAPSED_YY = 3 THEN 6.3
                         WHEN V_ELAPSED_YY = 4 THEN 5.6
                         WHEN V_ELAPSED_YY = 5 THEN 3.9
                         WHEN V_ELAPSED_YY = 6 THEN 2.9
                         WHEN V_ELAPSED_YY = 7 THEN 2.2
                         WHEN V_ELAPSED_YY = 8 THEN 1.1
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.24 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.24 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0402;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0402
   * 설    명   : (무)누리3대질병보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0402 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0402;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0403
   * 설    명   : (무)누리뇌심장든든보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 박지영 (2013.05.02)
   * 수정이력   : 2014.06.21 윤태식 CSR-2014-0182 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0403 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.2
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.1
                         WHEN V_ELAPSED_YY = 3 THEN 6.2
                         WHEN V_ELAPSED_YY = 4 THEN 5.4
                         WHEN V_ELAPSED_YY = 5 THEN 4.6
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 2.1
                         WHEN V_ELAPSED_YY = 8 THEN 1.5
                         WHEN V_ELAPSED_YY = 9 THEN 0.3
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.24 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.24 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0403;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0403
   * 설    명   : (무)누리뇌심장든든보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0403 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0403;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0404
   * 설    명   : (무)누리간편3대질병보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 김성훈 (2013.05.02)
   * 수정이력   : 2023.01.12 신미경 CSR-2023-0431 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0404 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.6
                         WHEN V_ELAPSED_YY = 1 THEN 8.7
                         WHEN V_ELAPSED_YY = 2 THEN 7.3
                         WHEN V_ELAPSED_YY = 3 THEN 6.3
                         WHEN V_ELAPSED_YY = 4 THEN 5.3
                         WHEN V_ELAPSED_YY = 5 THEN 4.4
                         WHEN V_ELAPSED_YY = 6 THEN 3.6
                         WHEN V_ELAPSED_YY = 7 THEN 2.2
                         WHEN V_ELAPSED_YY = 8 THEN 1.3
                         WHEN V_ELAPSED_YY = 9 THEN 0.4
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.24 x (1 + 예정이율 2.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.24 * POWER(1 + 2.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0404;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0404
   * 설    명   : (무)누리간편3대질병보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0404 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0404;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0501
   * 설    명   : 누리실손의료비보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 강민호 (2013.05.02)
   * 수정이력   : 2014.10.17 김성훈 CSR-2014-0667 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0501 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.4
                         WHEN V_ELAPSED_YY = 1 THEN 8.7
                         WHEN V_ELAPSED_YY = 2 THEN 7.1
                         WHEN V_ELAPSED_YY = 3 THEN 6.1
                         WHEN V_ELAPSED_YY = 4 THEN 5.6
                         WHEN V_ELAPSED_YY = 5 THEN 4.4
                         WHEN V_ELAPSED_YY = 6 THEN 3.3
                         WHEN V_ELAPSED_YY = 7 THEN 1.8
                         WHEN V_ELAPSED_YY = 8 THEN 1.5
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.0 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.0 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0501;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0501
   * 설    명   : 누리실손의료비보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0501 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0501;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0502
   * 설    명   : 누리실손의료비보험II 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 황보람 (2013.05.02)
   * 수정이력   : 2012.05.15 권혁진 CSR-2012-0747 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0502 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.8
                         WHEN V_ELAPSED_YY = 1 THEN 8.3
                         WHEN V_ELAPSED_YY = 2 THEN 7.5
                         WHEN V_ELAPSED_YY = 3 THEN 6.3
                         WHEN V_ELAPSED_YY = 4 THEN 5.7
                         WHEN V_ELAPSED_YY = 5 THEN 4.5
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 2.0
                         WHEN V_ELAPSED_YY = 8 THEN 1.0
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.0 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.0 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0502;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0502
   * 설    명   : 누리실손의료비보험II 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0502 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0502;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0503
   * 설    명   : 누리착한실손의료비보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 신미경 (2013.05.02)
   * 수정이력   : 2023.01.09 강민호 CSR-2023-0018 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0503 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.4
                         WHEN V_ELAPSED_YY = 1 THEN 8.5
                         WHEN V_ELAPSED_YY = 2 THEN 7.3
                         WHEN V_ELAPSED_YY = 3 THEN 6.6
                         WHEN V_ELAPSED_YY = 4 THEN 5.6
                         WHEN V_ELAPSED_YY = 5 THEN 4.0
                         WHEN V_ELAPSED_YY = 6 THEN 3.2
                         WHEN V_ELAPSED_YY = 7 THEN 2.5
                         WHEN V_ELAPSED_YY = 8 THEN 0.9
                         WHEN V_ELAPSED_YY = 9 THEN 0.1
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.0 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.0 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0503;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0503
   * 설    명   : 누리착한실손의료비보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0503 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0503;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0504
   * 설    명   : 누리4세대실손의료비보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 한승우 (2013.05.02)
   * 수정이력   : 2016.05.08 서준호 CSR-2016-0816 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0504 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.9
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.2
                         WHEN V_ELAPSED_YY = 3 THEN 6.5
                         WHEN V_ELAPSED_YY = 4 THEN 5.4
                         WHEN V_ELAPSED_YY = 5 THEN 3.9
                         WHEN V_ELAPSED_YY = 6 THEN 3.3
                         WHEN V_ELAPSED_YY = 7 THEN 1.8
                         WHEN V_ELAPSED_YY = 8 THEN 1.3
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.0 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.0 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0504;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0504
   * 설    명   : 누리4세대실손의료비보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0504 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0504;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0505
   * 설    명   : 누리유병력자실손의료비보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 한승우 (2013.05.02)
   * 수정이력   : 2024.04.18 권혁진 CSR-2024-0693 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0505 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.2
                         WHEN V_ELAPSED_YY = 1 THEN 8.6
                         WHEN V_ELAPSED_YY = 2 THEN 7.2
                         WHEN V_ELAPSED_YY = 3 THEN 6.3
                         WHEN V_ELAPSED_YY = 4 THEN 5.2
                         WHEN V_ELAPSED_YY = 5 THEN 4.6
                         WHEN V_ELAPSED_YY = 6 THEN 2.8
                         WHEN V_ELAPSED_YY = 7 THEN 2.5
                         WHEN V_ELAPSED_YY = 8 THEN 0.8
                         WHEN V_ELAPSED_YY = 9 THEN 0.4
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.0 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.0 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0505;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0505
   * 설    명   : 누리유병력자실손의료비보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0505 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0505;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0601
   * 설    명   : (무)누리우리아이보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 장혜린 (2013.05.02)
   * 수정이력   : 2018.04.11 한승우 CSR-2018-0679 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0601 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.2
                         WHEN V_ELAPSED_YY = 1 THEN 8.1
                         WHEN V_ELAPSED_YY = 2 THEN 7.5
                         WHEN V_ELAPSED_YY = 3 THEN 6.1
                         WHEN V_ELAPSED_YY = 4 THEN 5.0
                         WHEN V_ELAPSED_YY = 5 THEN 4.3
                         WHEN V_ELAPSED_YY = 6 THEN 3.5
                         WHEN V_ELAPSED_YY = 7 THEN 2.3
                         WHEN V_ELAPSED_YY = 8 THEN 0.9
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.27 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.27 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0601;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0601
   * 설    명   : (무)누리우리아이보험 만기환급금 계산 (기납입보험료의 0%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0601 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 0 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0601;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0602
   * 설    명   : (무)누리태아보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 강민호 (2013.05.02)
   * 수정이력   : 2019.02.14 이정민 CSR-2019-0694 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0602 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.6
                         WHEN V_ELAPSED_YY = 1 THEN 8.7
                         WHEN V_ELAPSED_YY = 2 THEN 7.4
                         WHEN V_ELAPSED_YY = 3 THEN 6.7
                         WHEN V_ELAPSED_YY = 4 THEN 5.0
                         WHEN V_ELAPSED_YY = 5 THEN 4.2
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 1.8
                         WHEN V_ELAPSED_YY = 8 THEN 1.0
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.27 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.27 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0602;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0602
   * 설    명   : (무)누리태아보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0602 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0602;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0603
   * 설    명   : (무)누리아이든든보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 정수진 (2013.05.02)
   * 수정이력   : 2019.12.06 정수진 CSR-2019-0781 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0603 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.1
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.0
                         WHEN V_ELAPSED_YY = 3 THEN 6.5
                         WHEN V_ELAPSED_YY = 4 THEN 5.4
                         WHEN V_ELAPSED_YY = 5 THEN 3.9
                         WHEN V_ELAPSED_YY = 6 THEN 3.2
                         WHEN V_ELAPSED_YY = 7 THEN 2.1
                         WHEN V_ELAPSED_YY = 8 THEN 1.1
                         WHEN V_ELAPSED_YY = 9 THEN 0.3
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.27 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.27 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0603;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0603
   * 설    명   : (무)누리아이든든보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0603 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0603;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0604
   * 설    명   : (무)누리청소년보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 신미경 (2013.05.02)
   * 수정이력   : 2024.03.13 한승우 CSR-2024-0066 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0604 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.4
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.2
                         WHEN V_ELAPSED_YY = 3 THEN 6.1
                         WHEN V_ELAPSED_YY = 4 THEN 5.2
                         WHEN V_ELAPSED_YY = 5 THEN 4.3
                         WHEN V_ELAPSED_YY = 6 THEN 3.0
                         WHEN V_ELAPSED_YY = 7 THEN 2.0
                         WHEN V_ELAPSED_YY = 8 THEN 1.3
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.27 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.27 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0604;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0604
   * 설    명   : (무)누리청소년보험 만기환급금 계산 (기납입보험료의 50%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0604 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 50 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0604;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_A0701
   * 설    명   : 누리연금저축보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 박지영 (2013.05.02)
   * 수정이력   : 2019.05.13 강민호 CSR-2019-0355 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_A0701 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.6
                         WHEN V_ELAPSED_YY = 1 THEN 8.3
                         WHEN V_ELAPSED_YY = 2 THEN 7.6
                         WHEN V_ELAPSED_YY = 3 THEN 6.0
                         WHEN V_ELAPSED_YY = 4 THEN 5.4
                         WHEN V_ELAPSED_YY = 5 THEN 4.3
                         WHEN V_ELAPSED_YY = 6 THEN 3.3
                         WHEN V_ELAPSED_YY = 7 THEN 2.5
                         WHEN V_ELAPSED_YY = 8 THEN 0.9
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.94 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.94 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_A0701;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_A0701
   * 설    명   : 누리연금저축보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_A0701 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_A0701;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_A0702
   * 설    명   : 누리즉시연금보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 황보람 (2013.05.02)
   * 수정이력   : 2014.03.11 권혁진 CSR-2014-0419 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_A0702 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.4
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.5
                         WHEN V_ELAPSED_YY = 3 THEN 6.6
                         WHEN V_ELAPSED_YY = 4 THEN 5.4
                         WHEN V_ELAPSED_YY = 5 THEN 4.5
                         WHEN V_ELAPSED_YY = 6 THEN 3.0
                         WHEN V_ELAPSED_YY = 7 THEN 2.4
                         WHEN V_ELAPSED_YY = 8 THEN 1.2
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.94 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.94 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_A0702;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_A0702
   * 설    명   : 누리즉시연금보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_A0702 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_A0702;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_A0703
   * 설    명   : 누리개인연금보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 장혜린 (2013.05.02)
   * 수정이력   : 2020.10.12 조은비 CSR-2020-0535 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_A0703 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.4
                         WHEN V_ELAPSED_YY = 1 THEN 8.8
                         WHEN V_ELAPSED_YY = 2 THEN 7.2
                         WHEN V_ELAPSED_YY = 3 THEN 6.2
                         WHEN V_ELAPSED_YY = 4 THEN 5.6
                         WHEN V_ELAPSED_YY = 5 THEN 4.2
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 2.0
                         WHEN V_ELAPSED_YY = 8 THEN 1.2
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.94 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.94 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_A0703;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_A0703
   * 설    명   : 누리개인연금보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_A0703 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_A0703;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_A0704
   * 설    명   : 누리세제적격연금보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 강민호 (2013.05.02)
   * 수정이력   : 2016.11.04 조은비 CSR-2016-0057 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_A0704 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.8
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.5
                         WHEN V_ELAPSED_YY = 3 THEN 6.6
                         WHEN V_ELAPSED_YY = 4 THEN 5.5
                         WHEN V_ELAPSED_YY = 5 THEN 4.0
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 1.9
                         WHEN V_ELAPSED_YY = 8 THEN 0.9
                         WHEN V_ELAPSED_YY = 9 THEN 0.2
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.94 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.94 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_A0704;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_A0704
   * 설    명   : 누리세제적격연금보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_A0704 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_A0704;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_S0801
   * 설    명   : 누리저축보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 황보람 (2013.05.02)
   * 수정이력   : 2020.04.22 신미경 CSR-2020-0690 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_S0801 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.2
                         WHEN V_ELAPSED_YY = 1 THEN 8.4
                         WHEN V_ELAPSED_YY = 2 THEN 7.0
                         WHEN V_ELAPSED_YY = 3 THEN 6.7
                         WHEN V_ELAPSED_YY = 4 THEN 5.3
                         WHEN V_ELAPSED_YY = 5 THEN 4.5
                         WHEN V_ELAPSED_YY = 6 THEN 2.8
                         WHEN V_ELAPSED_YY = 7 THEN 2.1
                         WHEN V_ELAPSED_YY = 8 THEN 0.9
                         WHEN V_ELAPSED_YY = 9 THEN 0.1
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.96 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.96 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_S0801;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_S0801
   * 설    명   : 누리저축보험 만기환급금 계산 (기납입보험료의 101%)
   *****************************************************************/
  PROCEDURE PRC_MATU_S0801 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 101 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_S0801;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_S0802
   * 설    명   : 누리비과세저축보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 신미경 (2013.05.02)
   * 수정이력   : 2016.08.27 한승우 CSR-2016-0801 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_S0802 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.7
                         WHEN V_ELAPSED_YY = 1 THEN 8.6
                         WHEN V_ELAPSED_YY = 2 THEN 7.1
                         WHEN V_ELAPSED_YY = 3 THEN 6.4
                         WHEN V_ELAPSED_YY = 4 THEN 5.5
                         WHEN V_ELAPSED_YY = 5 THEN 4.0
                         WHEN V_ELAPSED_YY = 6 THEN 3.4
                         WHEN V_ELAPSED_YY = 7 THEN 1.8
                         WHEN V_ELAPSED_YY = 8 THEN 0.8
                         WHEN V_ELAPSED_YY = 9 THEN 0.4
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.96 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.96 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_S0802;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_S0802
   * 설    명   : 누리비과세저축보험 만기환급금 계산 (기납입보험료의 103%)
   *****************************************************************/
  PROCEDURE PRC_MATU_S0802 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 103 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_S0802;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_S0803
   * 설    명   : 누리목돈마련저축보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 한승우 (2013.05.02)
   * 수정이력   : 2013.11.06 조은비 CSR-2013-0580 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_S0803 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.7
                         WHEN V_ELAPSED_YY = 1 THEN 8.8
                         WHEN V_ELAPSED_YY = 2 THEN 7.6
                         WHEN V_ELAPSED_YY = 3 THEN 6.6
                         WHEN V_ELAPSED_YY = 4 THEN 5.1
                         WHEN V_ELAPSED_YY = 5 THEN 3.9
                         WHEN V_ELAPSED_YY = 6 THEN 3.5
                         WHEN V_ELAPSED_YY = 7 THEN 2.5
                         WHEN V_ELAPSED_YY = 8 THEN 1.0
                         WHEN V_ELAPSED_YY = 9 THEN 0.2
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.96 x (1 + 예정이율 3.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.96 * POWER(1 + 3.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_S0803;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_S0803
   * 설    명   : 누리목돈마련저축보험 만기환급금 계산 (기납입보험료의 102%)
   *****************************************************************/
  PROCEDURE PRC_MATU_S0803 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 102 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_S0803;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0901
   * 설    명   : (무)누리치아보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 신미경 (2013.05.02)
   * 수정이력   : 2016.02.21 서준호 CSR-2016-0474 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0901 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.2
                         WHEN V_ELAPSED_YY = 1 THEN 8.3
                         WHEN V_ELAPSED_YY = 2 THEN 7.3
                         WHEN V_ELAPSED_YY = 3 THEN 6.1
                         WHEN V_ELAPSED_YY = 4 THEN 5.5
                         WHEN V_ELAPSED_YY = 5 THEN 4.6
                         WHEN V_ELAPSED_YY = 6 THEN 3.1
                         WHEN V_ELAPSED_YY = 7 THEN 1.8
                         WHEN V_ELAPSED_YY = 8 THEN 1.2
                         WHEN V_ELAPSED_YY = 9 THEN 0.3
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.1 x (1 + 예정이율 2.25%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.1 * POWER(1 + 2.25 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0901;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0901
   * 설    명   : (무)누리치아보험 만기환급금 계산 (기납입보험료의 0%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0901 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 0 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0901;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0902
   * 설    명   : (무)누리간병보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 김성훈 (2013.05.02)
   * 수정이력   : 2017.06.20 황보람 CSR-2017-0755 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0902 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.8
                         WHEN V_ELAPSED_YY = 1 THEN 8.5
                         WHEN V_ELAPSED_YY = 2 THEN 7.1
                         WHEN V_ELAPSED_YY = 3 THEN 6.0
                         WHEN V_ELAPSED_YY = 4 THEN 5.0
                         WHEN V_ELAPSED_YY = 5 THEN 4.4
                         WHEN V_ELAPSED_YY = 6 THEN 3.5
                         WHEN V_ELAPSED_YY = 7 THEN 2.3
                         WHEN V_ELAPSED_YY = 8 THEN 1.4
                         WHEN V_ELAPSED_YY = 9 THEN 0.0
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.1 x (1 + 예정이율 3.0%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.1 * POWER(1 + 3.0 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0902;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0902
   * 설    명   : (무)누리간병보험 만기환급금 계산 (기납입보험료의 0%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0902 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 0 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0902;


  /*****************************************************************
   * 프로시저명 : PRC_SURR_H0903
   * 설    명   : (무)누리치매보험 해약환급금 계산 (화면 실시간 조회용)
   * 작 성 자   : 서준호 (2013.05.02)
   * 수정이력   : 2018.11.28 정수진 CSR-2018-0729 해약공제율 개정
   *****************************************************************/
  PROCEDURE PRC_SURR_H0903 (
      P_CONT_NO      IN  VARCHAR2
    , P_BASE_DT      IN  VARCHAR2
    , O_SURR_AMT     OUT NUMBER
    , O_RESULT_CD    OUT VARCHAR2
  ) IS
      V_CONT_DT      TB_NB_CONTRACT.CONT_DT%TYPE;
      V_PREMIUM      NUMBER(15);
      V_PAID_AMT     NUMBER(15);
      V_ELAPSED_YY   NUMBER(3);
      V_RESERVE      NUMBER(18, 2);
      V_DEDUCT_RATE  NUMBER(5, 2);
      V_LOAN_BAL     NUMBER(15);
      V_UNPAID       NUMBER(15);
  BEGIN
      SELECT CONT_DT, NVL(PREMIUM, 0)
        INTO V_CONT_DT, V_PREMIUM
        FROM TB_NB_CONTRACT
       WHERE CONT_NO = P_CONT_NO;

      SELECT NVL(SUM(RCPT_AMT), 0)
        INTO V_PAID_AMT
        FROM TB_RC_RECEIPT
       WHERE CONT_NO = P_CONT_NO
         AND NVL(CANCEL_YN, 'N') = 'N';

      SELECT NVL(SUM(BALANCE_AMT), 0)
        INTO V_LOAN_BAL
        FROM TB_PA_LOAN
       WHERE CONT_NO = P_CONT_NO
         AND STAT_CD = '01';

      V_ELAPSED_YY := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) / 12);

      -- 해약공제율 (사업방법서 별표 3, 경과년수별)
      V_DEDUCT_RATE := CASE
                         WHEN V_ELAPSED_YY = 0 THEN 9.4
                         WHEN V_ELAPSED_YY = 1 THEN 8.2
                         WHEN V_ELAPSED_YY = 2 THEN 7.7
                         WHEN V_ELAPSED_YY = 3 THEN 6.2
                         WHEN V_ELAPSED_YY = 4 THEN 5.7
                         WHEN V_ELAPSED_YY = 5 THEN 4.0
                         WHEN V_ELAPSED_YY = 6 THEN 2.9
                         WHEN V_ELAPSED_YY = 7 THEN 1.8
                         WHEN V_ELAPSED_YY = 8 THEN 1.3
                         WHEN V_ELAPSED_YY = 9 THEN 0.2
                         ELSE 0
                       END;

      -- 책임준비금 = 기납입보험료 x 적립률 0.1 x (1 + 예정이율 2.5%)^경과년수
      V_RESERVE := V_PAID_AMT * 0.1 * POWER(1 + 2.5 / 100, V_ELAPSED_YY);

      -- 미납보험료 공제 (유예기간 중 해약)
      V_UNPAID := 0;
      IF MONTHS_BETWEEN(TO_DATE(P_BASE_DT, 'YYYYMMDD'), TO_DATE(V_CONT_DT, 'YYYYMMDD')) * V_PREMIUM > V_PAID_AMT + V_PREMIUM * 2 THEN
          V_UNPAID := V_PREMIUM;
      END IF;

      O_SURR_AMT  := GREATEST(TRUNC(V_RESERVE - V_RESERVE * V_DEDUCT_RATE / 100) - V_LOAN_BAL - V_UNPAID, 0);
      O_RESULT_CD := '0000';
  EXCEPTION
      WHEN NO_DATA_FOUND THEN
          O_SURR_AMT  := 0;
          O_RESULT_CD := 'E001';
  END PRC_SURR_H0903;

  /*****************************************************************
   * 프로시저명 : PRC_MATU_H0903
   * 설    명   : (무)누리치매보험 만기환급금 계산 (기납입보험료의 100%)
   *****************************************************************/
  PROCEDURE PRC_MATU_H0903 (
      P_CONT_NO      IN  VARCHAR2
    , O_MATU_AMT     OUT NUMBER
    , O_TAX_AMT      OUT NUMBER
  ) IS
      V_PAID_AMT     NUMBER(15);
      V_CONT_DT      VARCHAR2(8);
      V_GAIN         NUMBER(15);
  BEGIN
      SELECT A.CONT_DT, NVL(SUM(R.RCPT_AMT), 0)
        INTO V_CONT_DT, V_PAID_AMT
        FROM TB_NB_CONTRACT A
             LEFT OUTER JOIN TB_RC_RECEIPT R ON R.CONT_NO = A.CONT_NO AND NVL(R.CANCEL_YN, 'N') = 'N'
       WHERE A.CONT_NO = P_CONT_NO
       GROUP BY A.CONT_DT;

      O_MATU_AMT := TRUNC(V_PAID_AMT * 100 / 100);

      -- 보험차익 과세 : 10년 이상 유지 시 비과세 (소득세법 시행령 제25조)
      V_GAIN := O_MATU_AMT - V_PAID_AMT;
      IF V_GAIN > 0 AND MONTHS_BETWEEN(SYSDATE, TO_DATE(V_CONT_DT, 'YYYYMMDD')) < 120 THEN
          O_TAX_AMT := TRUNC(V_GAIN * 0.154);
      ELSE
          O_TAX_AMT := 0;
      END IF;
  END PRC_MATU_H0903;

END PKG_PA_SETTLE;
/
