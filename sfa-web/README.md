# sfa-web — 누리생명 영업지원시스템

Sales Force Automation. 공통 기능은 [nls-common](../nls-common/README.md)을 쓴다.

## 업무 모듈

| 모듈 | 업무 | 대상 |
|---|---|---|
| `ld` | 가망고객 | 가망고객, 소개, DB구매 |
| `ac` | 영업활동 | 방문활동, 가입설계, 영업일정, 고객메모 |
| `cm` | 캠페인 | 캠페인, 시책, 고객이벤트 |
| `pf` | 실적·수수료 | 모집수수료, 환수, 영업목표, 시상 |
| `ed` | 교육 | 교육과정, 수강신청, 판매자격 |
| `rm` | 위촉·조직 | 위촉, 해촉, 계약이관 |

- 처리 흐름 : 등록 → 배정 → 진행 → 완료 → 종결
- 기한 14일이 지난 미처리 건은 배치(`XxxBatchJob.checkOverdue`)가 찾는다.
## 핵심 계산 (`core`)

| 클래스 | 내용 |
|---|---|
| `CommissionCalculator` | 모집수수료 분급표와 초년도 한도(월보험료 12배), 유지개월별 환수액 |
| `LeadAssigner` | 가망고객을 지역과 잔여 처리량을 보고 설계사에게 배정 |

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
mvn -pl nls-common,sfa-web -am install
mvn -pl sfa-web jetty:run      # http://localhost:8082/sfa/
```

개발 계정은 `admin`, `user01`~`user05` 이고 비밀번호는 모두 `nls1234!` 다 (로컬 H2 전용).
