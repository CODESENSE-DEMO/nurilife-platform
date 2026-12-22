# dws-web — 누리생명 정보계시스템

Data Warehouse System. 공통 기능은 [nls-common](../nls-common/README.md)을 쓴다.

## 업무 모듈

| 모듈 | 업무 | 대상 |
|---|---|---|
| `st` | 수집 | 적재작업, 원천파일, 변경분수집 |
| `dm` | 차원 | 고객차원, 상품차원, 조직차원 |
| `ft` | 팩트 | 계약팩트, 보험금팩트, 수입보험료팩트, 설계사실적팩트 |
| `rp` | 보고서 | 정형보고서, 감독보고, 보고서구독 |
| `kp` | 지표 | 핵심지표, 리스크지표, 유지율지표 |
| `dq` | 품질 | 품질규칙, 품질점검결과 |
| `gv` | 거버넌스 | 컬럼메타, 데이터권한 |

- 처리 흐름 : 대기 → 추출 → 정제 → 적재 → 검증완료
- 기한 2일이 지난 미처리 건은 배치(`XxxBatchJob.checkOverdue`)가 찾는다.
## 핵심 계산 (`core`)

| 클래스 | 내용 |
|---|---|
| `KpiFormula` | 지표 산식 문자열 계산 (사칙연산, 괄호, 변수). 스크립트 엔진을 쓰지 않는다 |
| `Persistency` | 회차별(13/25/37…) 계약 유지율 |
| `SnapshotDiff` | 두 시점 스냅샷의 추가/삭제/변경 비교 |

## 클래스 규칙

| 이름 | 역할 |
|---|---|
| `XxxMapper`, `XxxService`, `XxxController` | 테이블 단위 등록/조회/수정/삭제 |
| `XxxFlow` | 상태 전이 규칙 |
| `XxxValidator` | 입력값과 항목 간 업무 규칙, 산식 |
| `XxxProcService` | 상태 처리, 결재, 정정, 집계, 월마감, 대사 |
| `XxxIfRecord` | 연계파일 레코드 (고정길이 MS949) |
| `XxxBatchJob` | 배치 진입점 |
| `core` 패키지 | 이 시스템에만 있는 계산 로직 |

## 실행 (로컬)

```bash
# 저장소 루트에서
mvn -pl nls-common,dws-web -am install
mvn -pl dws-web jetty:run      # http://localhost:8085/dws/
```

개발 계정은 `admin`, `user01`~`user05` 이고 비밀번호는 모두 `nls1234!` 다 (로컬 H2 전용).
