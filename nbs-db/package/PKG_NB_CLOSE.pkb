/******************************************************************************
 * 패키지명 : PKG_NB_CLOSE
 * 설    명 : 신계약 일마감 집계 (DB 잡 NBS_DAILY_CLOSE, 매일 23:30)
 * DB       : NBSDB (스키마 NBSAPP)
 * 인코딩   : MS949 (운영 DB 서버 툴에서 그대로 내려받은 파일)
 * 배포     : DBA 승인 후 수동 컴파일 (SQL*Plus @파일명)
 ******************************************************************************/
CREATE OR REPLACE PACKAGE BODY NBSAPP.PKG_NB_CLOSE AS

  /*****************************************************************
   * 프로시저명 : PRC_DAILY_CLOSE
   * 설    명   : 판매 상품별 일마감 집계. 상품 하나가 실패해도 나머지는 진행 (2015 장애 대응)
   *****************************************************************/
  PROCEDURE PRC_DAILY_CLOSE (P_BASE_DT IN VARCHAR2) IS
  BEGIN
      FOR R IN (SELECT PROD_CD FROM TB_PD_PRODUCT ORDER BY PROD_CD) LOOP
          BEGIN
          IF R.PROD_CD = 'L0101' THEN
              PRC_CLOSE_L0101(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0102' THEN
              PRC_CLOSE_L0102(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0103' THEN
              PRC_CLOSE_L0103(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0104' THEN
              PRC_CLOSE_L0104(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0105' THEN
              PRC_CLOSE_L0105(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0106' THEN
              PRC_CLOSE_L0106(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0201' THEN
              PRC_CLOSE_L0201(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0202' THEN
              PRC_CLOSE_L0202(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0203' THEN
              PRC_CLOSE_L0203(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0204' THEN
              PRC_CLOSE_L0204(P_BASE_DT);
          ELSIF R.PROD_CD = 'L0205' THEN
              PRC_CLOSE_L0205(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0301' THEN
              PRC_CLOSE_H0301(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0302' THEN
              PRC_CLOSE_H0302(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0303' THEN
              PRC_CLOSE_H0303(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0304' THEN
              PRC_CLOSE_H0304(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0305' THEN
              PRC_CLOSE_H0305(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0306' THEN
              PRC_CLOSE_H0306(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0401' THEN
              PRC_CLOSE_H0401(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0402' THEN
              PRC_CLOSE_H0402(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0403' THEN
              PRC_CLOSE_H0403(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0404' THEN
              PRC_CLOSE_H0404(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0501' THEN
              PRC_CLOSE_H0501(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0502' THEN
              PRC_CLOSE_H0502(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0503' THEN
              PRC_CLOSE_H0503(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0504' THEN
              PRC_CLOSE_H0504(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0505' THEN
              PRC_CLOSE_H0505(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0601' THEN
              PRC_CLOSE_H0601(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0602' THEN
              PRC_CLOSE_H0602(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0603' THEN
              PRC_CLOSE_H0603(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0604' THEN
              PRC_CLOSE_H0604(P_BASE_DT);
          ELSIF R.PROD_CD = 'A0701' THEN
              PRC_CLOSE_A0701(P_BASE_DT);
          ELSIF R.PROD_CD = 'A0702' THEN
              PRC_CLOSE_A0702(P_BASE_DT);
          ELSIF R.PROD_CD = 'A0703' THEN
              PRC_CLOSE_A0703(P_BASE_DT);
          ELSIF R.PROD_CD = 'A0704' THEN
              PRC_CLOSE_A0704(P_BASE_DT);
          ELSIF R.PROD_CD = 'S0801' THEN
              PRC_CLOSE_S0801(P_BASE_DT);
          ELSIF R.PROD_CD = 'S0802' THEN
              PRC_CLOSE_S0802(P_BASE_DT);
          ELSIF R.PROD_CD = 'S0803' THEN
              PRC_CLOSE_S0803(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0901' THEN
              PRC_CLOSE_H0901(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0902' THEN
              PRC_CLOSE_H0902(P_BASE_DT);
          ELSIF R.PROD_CD = 'H0903' THEN
              PRC_CLOSE_H0903(P_BASE_DT);
              END IF;
              COMMIT;
          EXCEPTION
              WHEN OTHERS THEN
                  INSERT INTO TB_BT_JOB_HIST (JOB_ID, EXEC_SEQ, START_DT, STAT_CD, ERR_MSG, REG_ID, REG_DT)
                  VALUES ('NB_CLOSE_' || R.PROD_CD, TO_NUMBER(P_BASE_DT), TO_CHAR(SYSDATE, 'YYYYMMDDHH24MISS'), '99', SUBSTR(SQLERRM, 1, 4000), 'PLSQL', SYSDATE);
                  COMMIT;
          END;
      END LOOP;
  END PRC_DAILY_CLOSE;

  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0101
   * 설    명   : (무)누리든든종신보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0101 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0101'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0101'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0101'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0101'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0101';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0101', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0101;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0102
   * 설    명   : (무)누리평생종신보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0102 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0102'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0102'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0102'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0102'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0102';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0102', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0102;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0103
   * 설    명   : (무)누리스마트종신보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0103 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0103'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0103'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0103'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0103'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0103';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0103', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0103;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0104
   * 설    명   : (무)누리하이브리드종신보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0104 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0104'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0104'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0104'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0104'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0104';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0104', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0104;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0105
   * 설    명   : (무)누리경영인정기종신보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0105 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0105'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0105'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0105'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0105'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0105';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0105', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0105;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0106
   * 설    명   : (무)누리간편종신보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0106 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0106'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0106'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0106'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0106'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0106';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0106', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0106;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0201
   * 설    명   : (무)누리든든정기보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0201 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0201'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0201'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0201'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0201'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0201';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0201', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0201;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0202
   * 설    명   : (무)누리가족사랑정기보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0202 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0202'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0202'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0202'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0202'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0202';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0202', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0202;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0203
   * 설    명   : (무)누리체증형정기보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0203 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0203'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0203'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0203'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0203'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0203';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0203', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0203;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0204
   * 설    명   : (무)누리온라인정기보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0204 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0204'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0204'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0204'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0204'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0204';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0204', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0204;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_L0205
   * 설    명   : (무)누리대출안심정기보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_L0205 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0205'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0205'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'L0205'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'L0205'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'L0205';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'L0205', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_L0205;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0301
   * 설    명   : (무)누리암보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0301 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0301'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0301'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0301'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0301'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0301';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0301', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0301;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0302
   * 설    명   : (무)누리든든암보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0302 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0302'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0302'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0302'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0302'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0302';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0302', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0302;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0303
   * 설    명   : (무)누리간편암보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0303 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0303'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0303'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0303'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0303'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0303';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0303', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0303;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0304
   * 설    명   : (무)누리재진단암보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0304 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0304'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0304'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0304'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0304'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0304';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0304', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0304;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0305
   * 설    명   : (무)누리표적항암보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0305 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0305'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0305'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0305'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0305'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0305';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0305', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0305;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0306
   * 설    명   : (무)누리여성암보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0306 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0306'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0306'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0306'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0306'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0306';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0306', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0306;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0401
   * 설    명   : (무)누리CI보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0401 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0401'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0401'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0401'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0401'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0401';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0401', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0401;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0402
   * 설    명   : (무)누리3대질병보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0402 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0402'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0402'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0402'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0402'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0402';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0402', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0402;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0403
   * 설    명   : (무)누리뇌심장든든보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0403 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0403'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0403'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0403'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0403'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0403';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0403', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0403;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0404
   * 설    명   : (무)누리간편3대질병보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0404 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0404'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0404'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0404'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0404'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0404';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0404', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0404;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0501
   * 설    명   : 누리실손의료비보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0501 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0501'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0501'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0501'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0501'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0501';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0501', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0501;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0502
   * 설    명   : 누리실손의료비보험II 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0502 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0502'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0502'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0502'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0502'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0502';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0502', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0502;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0503
   * 설    명   : 누리착한실손의료비보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0503 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0503'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0503'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0503'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0503'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0503';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0503', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0503;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0504
   * 설    명   : 누리4세대실손의료비보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0504 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0504'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0504'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0504'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0504'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0504';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0504', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0504;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0505
   * 설    명   : 누리유병력자실손의료비보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0505 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0505'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0505'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0505'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0505'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0505';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0505', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0505;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0601
   * 설    명   : (무)누리우리아이보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0601 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0601'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0601'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0601'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0601'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0601';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0601', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0601;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0602
   * 설    명   : (무)누리태아보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0602 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0602'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0602'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0602'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0602'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0602';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0602', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0602;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0603
   * 설    명   : (무)누리아이든든보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0603 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0603'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0603'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0603'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0603'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0603';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0603', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0603;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0604
   * 설    명   : (무)누리청소년보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0604 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0604'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0604'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0604'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0604'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0604';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0604', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0604;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_A0701
   * 설    명   : 누리연금저축보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_A0701 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'A0701'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'A0701'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'A0701'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'A0701'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'A0701';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'A0701', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_A0701;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_A0702
   * 설    명   : 누리즉시연금보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_A0702 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'A0702'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'A0702'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'A0702'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'A0702'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'A0702';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'A0702', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_A0702;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_A0703
   * 설    명   : 누리개인연금보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_A0703 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'A0703'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'A0703'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'A0703'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'A0703'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'A0703';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'A0703', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_A0703;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_A0704
   * 설    명   : 누리세제적격연금보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_A0704 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'A0704'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'A0704'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'A0704'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'A0704'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'A0704';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'A0704', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_A0704;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_S0801
   * 설    명   : 누리저축보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_S0801 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'S0801'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'S0801'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'S0801'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'S0801'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'S0801';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'S0801', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_S0801;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_S0802
   * 설    명   : 누리비과세저축보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_S0802 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'S0802'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'S0802'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'S0802'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'S0802'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'S0802';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'S0802', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_S0802;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_S0803
   * 설    명   : 누리목돈마련저축보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_S0803 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'S0803'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'S0803'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'S0803'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'S0803'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'S0803';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'S0803', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_S0803;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0901
   * 설    명   : (무)누리치아보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0901 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0901'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0901'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0901'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0901'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0901';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0901', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0901;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0902
   * 설    명   : (무)누리간병보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0902 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0902'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0902'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0902'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0902'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0902';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0902', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0902;


  /*****************************************************************
   * 프로시저명 : PRC_CLOSE_H0903
   * 설    명   : (무)누리치매보험 일마감 집계 (TB_BT_DAILY_SUM)
   *****************************************************************/
  PROCEDURE PRC_CLOSE_H0903 (P_BASE_DT IN VARCHAR2) IS
      V_NEW_CNT      NUMBER;
      V_NEW_PREM     NUMBER;
      V_ISSUE_CNT    NUMBER;
      V_REJECT_CNT   NUMBER;
      V_CLAIM_AMT    NUMBER;
  BEGIN
      SELECT COUNT(*), NVL(SUM(PREMIUM), 0)
        INTO V_NEW_CNT, V_NEW_PREM
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0903'
         AND CONT_DT = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_ISSUE_CNT
        FROM TB_NB_STATUS_HIST H, TB_NB_CONTRACT A
       WHERE H.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0903'
         AND H.AFT_STAT_CD = '40'
         AND SUBSTR(H.CHG_DT, 1, 8) = P_BASE_DT;

      SELECT COUNT(*)
        INTO V_REJECT_CNT
        FROM TB_NB_CONTRACT
       WHERE PROD_CD = 'H0903'
         AND STAT_CD = '90'
         AND TO_CHAR(UPD_DT, 'YYYYMMDD') = P_BASE_DT;

      SELECT NVL(SUM(P.PAY_AMT), 0)
        INTO V_CLAIM_AMT
        FROM TB_CL_PAYMENT P, TB_CL_CLAIM C, TB_NB_CONTRACT A
       WHERE P.CLAIM_NO = C.CLAIM_NO
         AND C.CONT_NO = A.CONT_NO
         AND A.PROD_CD = 'H0903'
         AND P.PAY_DT = P_BASE_DT;

      DELETE FROM TB_BT_DAILY_SUM WHERE BASE_DT = P_BASE_DT AND PROD_CD = 'H0903';
      INSERT INTO TB_BT_DAILY_SUM (BASE_DT, PROD_CD, NEW_CNT, NEW_PREM, ISSUE_CNT, REJECT_CNT, CLAIM_AMT, REG_DT)
      VALUES (P_BASE_DT, 'H0903', V_NEW_CNT, V_NEW_PREM, V_ISSUE_CNT, V_REJECT_CNT, V_CLAIM_AMT, SYSDATE);
  END PRC_CLOSE_H0903;

END PKG_NB_CLOSE;
/
