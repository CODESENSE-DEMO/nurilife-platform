/******************************************************************************
 * 패키지명 : PKG_AG_COMM
 * 설    명 : 모집수수료 발생/환수 (DB 잡 NBS_COMM_MONTHLY, 매월 1일 01:00)
 * DB       : NBSDB (스키마 NBSAPP)
 * 인코딩   : MS949 (운영 DB 서버 툴에서 그대로 내려받은 파일)
 * 배포     : DBA 승인 후 수동 컴파일 (SQL*Plus @파일명)
 ******************************************************************************/
CREATE OR REPLACE PACKAGE BODY NBSAPP.PKG_AG_COMM AS

  PROCEDURE PRC_COMM_MONTHLY (P_BASE_YM IN VARCHAR2) IS
  BEGIN
      PRC_COMM_L0101(P_BASE_YM);
      PRC_COMM_L0102(P_BASE_YM);
      PRC_COMM_L0103(P_BASE_YM);
      PRC_COMM_L0104(P_BASE_YM);
      PRC_COMM_L0105(P_BASE_YM);
      PRC_COMM_L0106(P_BASE_YM);
      PRC_COMM_L0201(P_BASE_YM);
      PRC_COMM_L0202(P_BASE_YM);
      PRC_COMM_L0203(P_BASE_YM);
      PRC_COMM_L0204(P_BASE_YM);
      PRC_COMM_L0205(P_BASE_YM);
      PRC_COMM_H0301(P_BASE_YM);
      PRC_COMM_H0302(P_BASE_YM);
      PRC_COMM_H0303(P_BASE_YM);
      PRC_COMM_H0304(P_BASE_YM);
      PRC_COMM_H0305(P_BASE_YM);
      PRC_COMM_H0306(P_BASE_YM);
      PRC_COMM_H0401(P_BASE_YM);
      PRC_COMM_H0402(P_BASE_YM);
      PRC_COMM_H0403(P_BASE_YM);
      PRC_COMM_H0404(P_BASE_YM);
      PRC_COMM_H0501(P_BASE_YM);
      PRC_COMM_H0502(P_BASE_YM);
      PRC_COMM_H0503(P_BASE_YM);
      PRC_COMM_H0504(P_BASE_YM);
      PRC_COMM_H0505(P_BASE_YM);
      PRC_COMM_H0601(P_BASE_YM);
      PRC_COMM_H0602(P_BASE_YM);
      PRC_COMM_H0603(P_BASE_YM);
      PRC_COMM_H0604(P_BASE_YM);
      PRC_COMM_A0701(P_BASE_YM);
      PRC_COMM_A0702(P_BASE_YM);
      PRC_COMM_A0703(P_BASE_YM);
      PRC_COMM_A0704(P_BASE_YM);
      PRC_COMM_S0801(P_BASE_YM);
      PRC_COMM_S0802(P_BASE_YM);
      PRC_COMM_S0803(P_BASE_YM);
      PRC_COMM_H0901(P_BASE_YM);
      PRC_COMM_H0902(P_BASE_YM);
      PRC_COMM_H0903(P_BASE_YM);
      COMMIT;
  END PRC_COMM_MONTHLY;

  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0101
   * 설    명   : (무)누리든든종신보험 모집수수료 발생 (월납보험료 x 320%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0101 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0101'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 320 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 320 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 320, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0101;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0102
   * 설    명   : (무)누리평생종신보험 모집수수료 발생 (월납보험료 x 320%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0102 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0102'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 320 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 320 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 320, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0102;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0103
   * 설    명   : (무)누리스마트종신보험 모집수수료 발생 (월납보험료 x 320%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0103 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0103'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 320 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 320 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 320, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0103;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0104
   * 설    명   : (무)누리하이브리드종신보험 모집수수료 발생 (월납보험료 x 320%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0104 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0104'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 320 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 320 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 320, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0104;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0105
   * 설    명   : (무)누리경영인정기종신보험 모집수수료 발생 (월납보험료 x 320%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0105 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0105'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 320 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 320 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 320, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0105;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0106
   * 설    명   : (무)누리간편종신보험 모집수수료 발생 (월납보험료 x 320%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0106 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0106'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 320 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 320 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 320, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0106;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0201
   * 설    명   : (무)누리든든정기보험 모집수수료 발생 (월납보험료 x 260%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0201 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0201'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 260 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 260 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 260, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0201;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0202
   * 설    명   : (무)누리가족사랑정기보험 모집수수료 발생 (월납보험료 x 260%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0202 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0202'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 260 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 260 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 260, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0202;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0203
   * 설    명   : (무)누리체증형정기보험 모집수수료 발생 (월납보험료 x 260%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0203 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0203'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 260 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 260 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 260, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0203;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0204
   * 설    명   : (무)누리온라인정기보험 모집수수료 발생 (월납보험료 x 260%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0204 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0204'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 260 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 260 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 260, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0204;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_L0205
   * 설    명   : (무)누리대출안심정기보험 모집수수료 발생 (월납보험료 x 260%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_L0205 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'L0205'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 260 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 260 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 260, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_L0205;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0301
   * 설    명   : (무)누리암보험 모집수수료 발생 (월납보험료 x 420%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0301 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0301'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 420 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 420 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 420, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0301;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0302
   * 설    명   : (무)누리든든암보험 모집수수료 발생 (월납보험료 x 420%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0302 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0302'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 420 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 420 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 420, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0302;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0303
   * 설    명   : (무)누리간편암보험 모집수수료 발생 (월납보험료 x 420%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0303 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0303'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 420 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 420 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 420, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0303;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0304
   * 설    명   : (무)누리재진단암보험 모집수수료 발생 (월납보험료 x 420%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0304 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0304'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 420 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 420 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 420, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0304;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0305
   * 설    명   : (무)누리표적항암보험 모집수수료 발생 (월납보험료 x 420%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0305 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0305'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 420 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 420 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 420, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0305;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0306
   * 설    명   : (무)누리여성암보험 모집수수료 발생 (월납보험료 x 420%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0306 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0306'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 420 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 420 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 420, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0306;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0401
   * 설    명   : (무)누리CI보험 모집수수료 발생 (월납보험료 x 390%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0401 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0401'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 390 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 390 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 390, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0401;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0402
   * 설    명   : (무)누리3대질병보험 모집수수료 발생 (월납보험료 x 390%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0402 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0402'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 390 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 390 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 390, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0402;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0403
   * 설    명   : (무)누리뇌심장든든보험 모집수수료 발생 (월납보험료 x 390%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0403 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0403'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 390 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 390 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 390, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0403;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0404
   * 설    명   : (무)누리간편3대질병보험 모집수수료 발생 (월납보험료 x 390%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0404 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0404'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 390 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 390 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 390, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0404;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0501
   * 설    명   : 누리실손의료비보험 모집수수료 발생 (월납보험료 x 70%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0501 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0501'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 70 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 70 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 70, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0501;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0502
   * 설    명   : 누리실손의료비보험II 모집수수료 발생 (월납보험료 x 70%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0502 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0502'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 70 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 70 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 70, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0502;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0503
   * 설    명   : 누리착한실손의료비보험 모집수수료 발생 (월납보험료 x 70%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0503 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0503'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 70 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 70 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 70, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0503;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0504
   * 설    명   : 누리4세대실손의료비보험 모집수수료 발생 (월납보험료 x 70%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0504 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0504'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 70 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 70 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 70, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0504;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0505
   * 설    명   : 누리유병력자실손의료비보험 모집수수료 발생 (월납보험료 x 70%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0505 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0505'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 70 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 70 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 70, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0505;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0601
   * 설    명   : (무)누리우리아이보험 모집수수료 발생 (월납보험료 x 360%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0601 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0601'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 360 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 360 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 360, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0601;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0602
   * 설    명   : (무)누리태아보험 모집수수료 발생 (월납보험료 x 360%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0602 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0602'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 360 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 360 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 360, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0602;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0603
   * 설    명   : (무)누리아이든든보험 모집수수료 발생 (월납보험료 x 360%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0603 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0603'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 360 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 360 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 360, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0603;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0604
   * 설    명   : (무)누리청소년보험 모집수수료 발생 (월납보험료 x 360%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0604 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0604'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 360 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 360 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 360, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0604;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_A0701
   * 설    명   : 누리연금저축보험 모집수수료 발생 (월납보험료 x 130%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_A0701 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'A0701'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 130 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 130 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 130, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_A0701;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_A0702
   * 설    명   : 누리즉시연금보험 모집수수료 발생 (월납보험료 x 130%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_A0702 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'A0702'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 130 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 130 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 130, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_A0702;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_A0703
   * 설    명   : 누리개인연금보험 모집수수료 발생 (월납보험료 x 130%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_A0703 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'A0703'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 130 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 130 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 130, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_A0703;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_A0704
   * 설    명   : 누리세제적격연금보험 모집수수료 발생 (월납보험료 x 130%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_A0704 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'A0704'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 130 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 130 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 130, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_A0704;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_S0801
   * 설    명   : 누리저축보험 모집수수료 발생 (월납보험료 x 90%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_S0801 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'S0801'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 90 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 90 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 90, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_S0801;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_S0802
   * 설    명   : 누리비과세저축보험 모집수수료 발생 (월납보험료 x 90%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_S0802 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'S0802'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 90 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 90 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 90, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_S0802;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_S0803
   * 설    명   : 누리목돈마련저축보험 모집수수료 발생 (월납보험료 x 90%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_S0803 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'S0803'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 90 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 90 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 90, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_S0803;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0901
   * 설    명   : (무)누리치아보험 모집수수료 발생 (월납보험료 x 310%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0901 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0901'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 310 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 310 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 310, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0901;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0902
   * 설    명   : (무)누리간병보험 모집수수료 발생 (월납보험료 x 310%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0902 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0902'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 310 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 310 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 310, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0902;


  /*****************************************************************
   * 프로시저명 : PRC_COMM_H0903
   * 설    명   : (무)누리치매보험 모집수수료 발생 (월납보험료 x 310%, 환수 포함)
   *****************************************************************/
  PROCEDURE PRC_COMM_H0903 (P_BASE_YM IN VARCHAR2) IS
      CURSOR C_CONT IS
          SELECT A.CONT_NO, A.AGENT_CD, A.PREMIUM, A.STAT_CD, A.CONT_DT
            FROM TB_NB_CONTRACT A
           WHERE A.PROD_CD = 'H0903'
             AND A.AGENT_CD IS NOT NULL
             AND A.STAT_CD IN ('40', '60', '70');
      V_AMT          NUMBER(15);
      V_MM           NUMBER(5);
  BEGIN
      FOR R IN C_CONT LOOP
          V_MM := TRUNC(MONTHS_BETWEEN(TO_DATE(P_BASE_YM || '01', 'YYYYMMDD'), TO_DATE(R.CONT_DT, 'YYYYMMDD')));
          IF R.STAT_CD = '40' AND V_MM < 36 THEN
              V_AMT := TRUNC(R.PREMIUM * 310 / 100 / 36);
          ELSIF R.STAT_CD IN ('60', '70') AND V_MM < 12 THEN
              -- 1년 이내 철회/실효 : 기지급 수수료 환수
              V_AMT := -TRUNC(R.PREMIUM * 310 / 100 * V_MM / 36);
          ELSE
              V_AMT := 0;
          END IF;

          IF V_AMT <> 0 THEN
              INSERT INTO TB_AG_COMMISSION (AGENT_CD, COMM_YM, CONT_NO, COMM_TYPE_CD, BASE_PREMIUM, COMM_RATE, COMM_AMT, PAY_YN, REG_ID, REG_DT)
              VALUES (R.AGENT_CD, P_BASE_YM, R.CONT_NO, CASE WHEN V_AMT > 0 THEN '01' ELSE '09' END, R.PREMIUM, 310, V_AMT, 'N', 'PLSQL', SYSDATE);
          END IF;
      END LOOP;
  END PRC_COMM_H0903;

END PKG_AG_COMM;
/
