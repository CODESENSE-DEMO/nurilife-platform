# ccs-web — 누리생명 콜센터시스템

Contact Center System. 공통 기능은 [nls-common](../nls-common/README.md)을 쓴다.

## 업무 모듈

| 모듈 | 업무 | 대상 |
|---|---|---|
| `cb` | 콜 | 인바운드콜, 아웃바운드콜, 콜백, ARS시나리오 |
| `vc` | 민원 | 민원, 분쟁조정, 고객의소리, 개선과제 |
| `ct` | 상담 | 상담이력, 업무의뢰, 상담스크립트, 지식정보 |
| `sm` | 메시지 | 문자발송, 우편발송, 메시지템플릿 |
| `qa` | 품질 | 상담품질평가, 녹취 |
| `ws` | 인력 | 근무계획, 스킬그룹, 콜예측 |

- 처리 흐름 : 접수 → 배정 → 처리중 → 처리완료 → 종결
- 기한 7일이 지난 미처리 건은 배치(`XxxBatchJob.checkOverdue`)가 찾는다.
## 핵심 계산 (`core`)

| 클래스 | 내용 |
|---|---|
| `CallRouter` | 고객 등급과 대기시간으로 순서를 정하고, 업무 스킬이 맞는 상담원 중 가장 오래 쉰 사람에게 연결 |
| `SlaClock` | 업무시간(평일 09~18시, 휴일 제외) 기준 처리기한과 경과시간 |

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
mvn -pl nls-common,ccs-web -am install
mvn -pl ccs-web jetty:run      # http://localhost:8083/ccs/
```

개발 계정은 `admin`, `user01`~`user05` 이고 비밀번호는 모두 `nls1234!` 다 (로컬 H2 전용).
