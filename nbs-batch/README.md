# nbs-batch — NBS 통합 배치

월말 통합 배치. 2012년 일마감 배치를 업무별로 나누지 않고 한 클래스(`NbsUnifiedBatch`)에 계속 추가해 왔다.
상품 40종 x 업무 8종(수금, 실효, 해약환급금, 만기, 연금, 수수료, 휴면보험금, 통계)이 상품별 메서드로 들어 있다.

| 항목 | 내용 |
|---|---|
| 실행 | `java -jar nbs-batch.jar {JOB_ID 또는 ALL} [yyyyMMdd]` (운영 Control-M NBSB01) |
| 프레임워크 | Spring 4.3 (XML), JdbcTemplate — SQL 은 소스 안에 문자열로 있다 |
| DB | 운영 Oracle NBSDB / 로컬 H2 (nbs-web 과 같은 스키마 + `batch-schema.sql`) |

```bash
mvn test       # 전체 배치를 H2 샘플 데이터로 한 번 실행
```
