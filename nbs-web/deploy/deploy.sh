#!/bin/sh
# NBS 운영 배포 스크립트 (JEUS). 사용 : ./deploy.sh {dev|stg|prd}
ENV=$1
if [ -z "$ENV" ]; then
  echo "usage: deploy.sh {dev|stg|prd}"; exit 1
fi
cd `dirname $0`/..
mvn -q clean package -DskipTests
cp src/main/resources/egovframework/egovProps/env/$ENV/*.properties target/nbs/WEB-INF/classes/egovframework/egovProps/
cd target/nbs && jar cf ../nbs.war .
scp ../nbs.war jeus@nbs-was01:/app/jeus/deploy/nbs.war
scp ../nbs.war jeus@nbs-was02:/app/jeus/deploy/nbs.war
ssh jeus@nbs-was01 "jeusadmin -u administrator -p jeus1234 redeploy nbs"
ssh jeus@nbs-was02 "jeusadmin -u administrator -p jeus1234 redeploy nbs"
