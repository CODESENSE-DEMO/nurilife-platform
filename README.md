# 누리생명 업무시스템

누리생명 업무시스템 모노레포. NBS(신계약/심사/계약유지)를 SVN 에서 폴더째 이관했고, 이후 회계·영업지원·콜센터·고객포털·정보계를 같은 저장소로 모았다.

| 폴더 | 프로젝트 | 내용 |
|---|---|---|
| [nbs-web](nbs-web/README.md) | 신계약/심사 웹 (WAR) | 전자정부 3.10, 청약·심사·보험료·보험금·계약유지 화면 |
| [nbs-batch](nbs-batch/README.md) | 통합 배치 (JAR) | 수금·실효·해약환급금·만기·연금·수수료 등 월배치 |
| [nbs-if](nbs-if/README.md) | 대외기관 전문 연계 (JAR) | 신용정보원·금융결제원·생보협회·실손청구·국세청 전문 (소스 MS949) |
| [nbs-db](nbs-db/README.md) | DB 객체 (PL/SQL) | 해약/만기/부활 계산, 일마감, 수수료 패키지 (MS949) |
| [nls-common](nls-common/README.md) | 전사 공통 (JAR) | 로그인, 금액·일자·검증 유틸, 상태 전이, 고정길이 레코드 |
| [fis-web](fis-web/README.md) | 회계·결산 (WAR) | 전표, 지급, 미수, 고정자산, 투자, 준비금, 세무 |
| [sfa-web](sfa-web/README.md) | 영업지원 (WAR) | 가망고객, 활동, 캠페인, 수수료·실적, 교육, 모집조직 |
| [ccs-web](ccs-web/README.md) | 콜센터 (WAR) | 인바운드·콜백, 민원·VOC, 상담, 발송, 통화품질, 인력 |
| [cpt-web](cpt-web/README.md) | 고객포털 (WAR) | 회원, 내 계약, 온라인 신청, 납입, 게시판, 보안 |
| [dws-web](dws-web/README.md) | 정보계 (WAR) | 적재, 차원·사실 테이블, 보고서, KPI, 데이터 품질 |
| 산출물 | 설계 문서 | 테이블정의서, 인터페이스정의서, 사업방법서 요약, 화면설계서 |

```bash
mvn test                 # 전체 빌드 + 테스트
mvn -pl nbs-web jetty:run   # 웹 로컬 실행 -> http://localhost:8080/nbs/
```

`fis` 8081, `sfa` 8082, `ccs` 8083, `cpt` 8084, `dws` 8085 포트를 쓴다. 이 다섯은 `nls-common` 이 먼저 설치되어 있어야 하므로 각 README 의 실행 방법을 따른다.

JDK 8 이상, Maven 3, 인터넷(최초 1회 전자정부 저장소 `maven.egovframe.go.kr` 접근).
