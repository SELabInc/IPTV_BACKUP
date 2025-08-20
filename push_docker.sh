#!/bin/bash

REPO_URL=docker.selab.cloud
TAG=${1}
IGNORE_PUSH_LATEST=${2}

# artifactId 추출 및 이미지명 생성
ARTIFACT_ID=$(mvn help:evaluate -Dexpression=project.artifactId -q -DforceStdout)
IMAGE_NAME=$(echo "$ARTIFACT_ID" | tr '[:upper:]' '[:lower:]')

# 태그 세팅 (입력 인자가 있다면 인자사용, 없다면 pom.xml에서 가져옴 여기서 SNAPSHOT인 경우 SNAPSHOT은 제거됨
if [ -z "${TAG}" ]; then
    TAG=`mvn org.apache.maven.plugins:maven-help-plugin:2.1.1:evaluate -Dexpression=project.version | sed -n -e '/^\[.*\]/ !{ /^[0-9]/ { p; q } }' | sed 's/-SNAPSHOT$//g'`
fi

docker login $REPO_URL -u selabdev -p vlftnqhdks12#

echo "build docker image $IMAGE_NAME:$TAG.."
docker build --no-cache . -t $REPO_URL/$IMAGE_NAME:$TAG

echo "push docker image $IMAGE_NAME:$TAG to $REPO_URL.."
docker push $REPO_URL/$IMAGE_NAME:$TAG

# 2번째 인자가 없다면 latest로도 푸시하여 오버라이드
if [ -z "${IGNORE_PUSH_LATEST}"]; then
  echo "tag docker image $IMAGE_NAME:latest.."
  docker tag $REPO_URL/$IMAGE_NAME:$TAG $REPO_URL/$IMAGE_NAME:latest

  echo "push docker image $IMAGE_NAME:latest to $REPO_URL.."
  docker push $REPO_URL/$IMAGE_NAME:latest
fi


