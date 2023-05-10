# 누리생명 NBS (신계약/심사/계약유지)

누리생명 NBS 관련 프로젝트 저장소. SVN 에서 이관하면서 프로젝트를 폴더째 옮겼다.

| 폴더 | 프로젝트 | 내용 |
|---|---|---|
| [nbs-web](nbs-web/README.md) | 신계약/심사 웹 (WAR) | 전자정부 3.10, 청약·심사·보험료·보험금·계약유지 화면 |
| [nbs-batch](nbs-batch/README.md) | 통합 배치 (JAR) | 수금·실효·해약환급금·만기·연금·수수료 등 월배치 |
| [nbs-if](nbs-if/README.md) | 대외기관 전문 연계 (JAR) | 신용정보원·금융결제원·생보협회·실손청구·국세청 전문 (소스 MS949) |
| [nbs-db](nbs-db/README.md) | DB 객체 (PL/SQL) | 해약/만기/부활 계산, 일마감, 수수료 패키지 (MS949) |
| 산출물 | 설계 문서 | 테이블정의서, 인터페이스정의서, 사업방법서 요약, 화면설계서 |

```bash
mvn test                 # 세 프로젝트 전체 빌드 + 테스트
mvn -pl nbs-web jetty:run   # 웹 로컬 실행 -> http://localhost:8080/nbs/
```

JDK 8 이상, Maven 3, 인터넷(최초 1회 전자정부 저장소 `maven.egovframe.go.kr` 접근).
