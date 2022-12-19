#  방송 솔루션 관리 시스템 입니다.

## 개발환경 
- jdk11
- spring boot
- jpa
- mariadb (mariadb://192.168.100.2:3306/IptvDB)

## 데이터베이스
- deploy 경로 내부의 schema.sql data.sql 파일로 기본 데이터 셋팅

## branch 설명
-   prod (배포)
-   main 내부망용 프로젝트입니다. (세부 사항은 selab 구글 드라이브 프로젝트/iptv 솔루션 내부의 iptv 내부망셋팅 참고)

## https://iptv.selab.cloud/
- selabdev 기본계정 사용

## 배포
* Dockerfile, run_docker.sh 사용하여 Docker 배포
* port 31000