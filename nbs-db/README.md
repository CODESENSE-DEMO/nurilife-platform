# nbs-db - NBS DB 객체 (PL/SQL)

운영 NBSDB 의 패키지·잡 스크립트. 운영 DB 에서 내려받은 그대로 형상관리한다. **파일 인코딩은 MS949**.

| 패키지 | 내용 | 호출처 |
|---|---|---|
| PKG_PA_SETTLE | 해약환급금/만기환급금/부활 계산 (상품별 프로시저) | nbs-web `/pa/settle/*.do` (PaSettleDAO) |
| PKG_NB_CLOSE | 신계약 일마감 집계 | DB 잡 NBS_DAILY_CLOSE |
| PKG_AG_COMM | 모집수수료 발생/환수 | DB 잡 NBS_COMM_MONTHLY |
| PKG_CMM_UTIL | 보험나이, 코드명, 마스킹 등 공통 함수 | 각 패키지, 리포트 SQL |

로컬 H2 에서는 컴파일·실행되지 않는다 (Oracle 전용). 로컬에서 해약 화면을 열면 프로시저 호출 오류가 난다.
