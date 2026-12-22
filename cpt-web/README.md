# cpt-web — 누리생명 고객포털

Customer Portal. 공통 기능은 [nls-common](../nls-common/README.md)을 쓴다.

## 업무 모듈

| 모듈 | 업무 | 대상 |
|---|---|---|
| `mb` | 회원 | 포털회원, 약관동의, 등록기기 |
| `my` | 나의계약 | 계약정보변경, 증명서발급, 해약환급금조회 |
| `rq` | 신청 | 보험금청구, 보험계약대출신청, 해약신청, 온라인문의, 상담예약 |
| `py` | 납입·지급 | 온라인납입, 자동이체신청, 환급금지급 |
| `bd` | 안내 | 공지사항, 자주묻는질문, 배너 |
| `sc` | 보안 | 로그인기록, 인증번호발급, 이상거래탐지 |

- 처리 흐름 : 신청 → 본인확인 → 접수 → 처리완료
- 기한 10일이 지난 미처리 건은 배치(`XxxBatchJob.checkOverdue`)가 찾는다.
## 핵심 계산 (`core`)

| 클래스 | 내용 |
|---|---|
| `OtpChallenge` | 6자리 인증번호 (3분, 5회 오류 시 폐기, 1회용) |
| `PasswordPolicy` | 회원 비밀번호 규칙 |
| `SurrenderSimulator` | 해약환급금(해지공제 반영)과 약관대출 한도 |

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
mvn -pl nls-common,cpt-web -am install
mvn -pl cpt-web jetty:run      # http://localhost:8084/cpt/
```

개발 계정은 `admin`, `user01`~`user05` 이고 비밀번호는 모두 `nls1234!` 다 (로컬 H2 전용).
