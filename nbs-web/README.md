# NBS — 누리생명 신계약/심사 시스템

New Business & Underwriting System. 영업점·심사팀이 쓰는 내부 시스템으로 청약 접수, 자동심사, 보험료 계산, 보험금 지급 계산, 일마감 배치를 처리한다.

- 1차 구축 : 2011.03 (공통·시스템·상품·고객·신계약·심사)
- 2차 고도화 : 2016.05 (보험료 엔진 분리, 모집·수납·보험금·배치)
- 3차 고도화 : 2019.04 (계약유지)
- 현재 버전 : 3.8.2

## 기술 구성

| 구분 | 내용 |
|---|---|
| 프레임워크 | 전자정부 표준프레임워크 실행환경 3.10 (Spring 4.3.25, XML 설정) |
| 언어 | Java 8 소스 레벨 |
| 화면 | JSP + JSTL + Spring form 태그, 전자정부 페이징 태그 |
| 데이터 | MyBatis 3.4 (DAO 방식 `EgovAbstractMapper` / Mapper 인터페이스 방식 혼용) |
| DB | 운영 Oracle 11g (JNDI `jdbc/nbsDS`) / 로컬 H2 메모리 DB (Oracle 호환 모드) |
| 빌드 | Maven, WAR (`nbs.war`) |
| WAS | 운영 JEUS / 로컬 Jetty 9.4 (maven 플러그인) |

## 실행 (로컬)

JDK 8 이상, Maven 3, 인터넷(최초 1회 전자정부 저장소 `maven.egovframe.go.kr` 에서 의존성 다운로드).

```bash
mvn clean package      # 빌드 + 테스트
mvn jetty:run          # http://localhost:8080/nbs/
```

기동 시 `src/main/resources/db/schema.sql`, `data.sql` 로 H2 에 테이블과 샘플 데이터가 만들어진다. 재기동하면 초기화된다.

### 개발 계정 (로컬 H2 전용)

| 아이디 | 비밀번호 | 권한 | 심사자 등급 |
|---|---|---|---|
| admin | nbs1234! | ADMIN | 3 (심사팀장) |
| uw01 | nbs1234! | UW | 1 (심사역) |
| uw02 | nbs1234! | UW | 2 (책임심사역) |
| nb01 | nbs1234! | NB (영업점) | - |

### 주요 화면

| 화면 | URL |
|---|---|
| 청약 목록 / 통합조회 | `/nb/contract.do?cmd=list` |
| 청약 상세 (심사·승인·철회) | `/nb/contract.do?cmd=detail&contNo=NB202403040001` |
| 심사 대기 목록 | `/uw/judgeWaitList.do` |
| 보험금 지급 계산 | `/cl/claimPay/calc.do?claimNo=CL202403150002` |
| 일마감 수동 실행 | `/bt/runDailyClose.do` |
| 기준정보 CRUD | 상단 메뉴 (상품, 고객, 설계사, 수납, 계약유지 등 69개 테이블) |

## 소스 구조

```
src/main/java/kr/co/nurilife/nbs/
  {업무}/service/          VO, Service 인터페이스, 상수
  {업무}/service/impl/     ServiceImpl, DAO 또는 Mapper
  {업무}/web/              Controller
src/main/resources/egovframework/
  spring/                  context-*.xml (공통, 데이터소스, 매퍼, 트랜잭션, AOP, 프로퍼티)
  sqlmap/mappers/{업무}/   *_SQL.xml
src/main/webapp/WEB-INF/
  config/egovframework/springmvc/dispatcher-servlet.xml
  jsp/{업무}/
```

| 업무 코드 | 이름 | 비고 |
|---|---|---|
| cmm | 공통 | 공통코드, 첨부파일, 공통 유틸 |
| sy | 시스템관리 | 사용자, 권한, 메뉴, 로그인 |
| pd | 상품 | 상품 40종, 특약, 요율, 고지항목 |
| cs | 고객 | 고객, 주소, 계좌, 동의 |
| nb | 신계약 | 청약, 피보험자, 수익자, 특약, 고지, 서류 |
| uw | 심사 | 자동심사 룰, 보류, 부담보, 할증, 심사권한 |
| pm | 보험료 | 보험료 계산, 요율표 |
| ag | 모집 | 설계사, 조직, 수수료 |
| rc | 수납 | 수납, 환급, 자동이체 |
| cl | 보험금 | 청구, 지급 계산, 조사 |
| bt | 배치 | 일마감 (월배치는 별도 프로젝트 nbs-batch) |
| pa | 계약유지 | 배서, 해약, 부활, 실효, 약관대출, 만기, 연금, 민원 (2019 3차 고도화) |

## 참고

- 트랜잭션은 `context-transaction.xml` 에서 `*Impl` 메서드 이름 패턴으로 건다 (`select*`, `retrieve*` 는 읽기 전용).
- 개발 로그는 `${java.io.tmpdir}/nbs/nbs.log` 에도 남는다.
- 운영 반영은 형상관리 승인 후 WAR 배포 (배포 절차는 운영 매뉴얼 참고).
