# nls-common — 전사 공통 모듈

회계(`fis-web`), 영업지원(`sfa-web`), 콜센터(`ccs-web`), 고객포털(`cpt-web`), 정보계(`dws-web`)가 함께 쓰는 JAR.
여기를 고치면 다섯 시스템이 모두 영향을 받으므로 루트에서 전체 테스트를 돌린다.

| 패키지 | 내용 |
|---|---|
| `vo` | 조회조건/페이징 VO, 로그인 세션 VO, 처리요청 VO |
| `util` | 금액(`AmtUtil`), 일자(`DtUtil`), 검증(`ValidUtil`), 마스킹(`MaskUtil`), 비밀번호 해시(`PasswordUtil`) |
| `flow` | 업무 상태 전이 규칙(`FlowRule`) |
| `io` | 고정길이 전문/파일 레코드(`FixedRecord`) |
| `batch` | 배치 실행 결과(`BatchResult`) |
| `login`, `web` | 로그인, 인증 인터셉터, 페이징 렌더러 |

NBS(`nbs-*`)는 이 모듈보다 먼저 만들어져 자체 `CmmUtil` 을 쓴다.
