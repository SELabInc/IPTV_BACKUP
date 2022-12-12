#  방송 솔루션 관리 시스템 프로토타입

## 개발환경 
- jdk11
- spring boot
- jpa
- mariadb (mariadb://192.168.100.2:3306/IptvDB)

## branch 설명
-   prod (배포)
- feature/jar 내부망용 jar 파일설정 (selab 구글 드라이브 프로젝트/iptv 솔루션 내부의 iptv 내부망셋팅 참고)

## https://iptv.selab.cloud/
- selabdev 기본계정 사용

## 배포
* Dockerfile, run_docker.sh 사용하여 Docker 배포
* port 31000