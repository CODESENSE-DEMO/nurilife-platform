# fis-web — 누리생명 회계·결산시스템

Financial Information System. 공통 기능은 [nls-common](../nls-common/README.md)을 쓴다.

## 업무 모듈

| 모듈 | 업무 | 대상 |
|---|---|---|
| `gl` | 총계정 | 회계전표, 계정과목, 예산, 결산작업 |
| `ap` | 지급 | 지급요청, 거래처, 이체파일 |
| `ar` | 채권 | 미수채권, 가수금 |
| `fa` | 고정자산 | 고정자산, 자산처분 |
| `iv` | 투자자산 | 채권투자, 수익증권, 대출자산 |
| `rs` | 준비금 | 책임준비금, 미보고발생손해액, 이연신계약비 |
| `tx` | 세무 | 세금계산서, 원천세, 부가세신고 |

- 처리 흐름 : 작성 → 승인요청 → 승인 → 전기완료
- 기한 30일이 지난 미처리 건은 배치(`XxxBatchJob.checkOverdue`)가 찾는다.
- 전표는 요청자와 승인자가 달라야 하고, 마감된 월에는 전기할 수 없다.

## 핵심 계산 (`core`)

| 클래스 | 내용 |
|---|---|
| `SlipBalance` | 분개 대차 검증, 조직 간 차액을 본지점 계정으로 자동 정리 |
| `Depreciation` | 정액법/정률법 월별 상각표 (마지막 달에 단수차 정리) |
| `DacAmortization` | 신계약비 이연상각 (최장 7년, 해지 시 일시상각) |
| `ChainLadder` | 지급보험금 진전추이로 IBNR 추산 |

## 클래스 규칙

| 이름 | 역할 |
|---|---|
| `XxxDAO`, `XxxService`, `XxxController` | 테이블 단위 등록/조회/수정/삭제 |
| `XxxFlow` | 상태 전이 규칙 |
| `XxxValidator` | 입력값과 항목 간 업무 규칙, 산식 |
| `XxxProcService` | 상태 처리, 결재, 정정, 집계, 월마감, 대사 |
| `XxxIfRecord` | 연계파일 레코드 (고정길이 MS949) |
| `XxxBatchJob` | 배치 진입점 |
| `core` 패키지 | 이 시스템에만 있는 계산 로직 |

## 실행 (로컬)

```bash
# 저장소 루트에서
mvn -pl nls-common,fis-web -am install
mvn -pl fis-web jetty:run      # http://localhost:8081/fis/
```

개발 계정은 `admin`, `user01`~`user05` 이고 비밀번호는 모두 `nls1234!` 다 (로컬 H2 전용).
