#!/usr/bin/env bash
# 새 원격(URL)으로 저장소를 "복제"하듯 모두 푸시하는 자동화 스크립트
#  - 모든 브랜치와 태그를 새 원격으로 푸시
#  - 옵션으로 현재 브랜치 업스트림 설정(-u)
#  - 옵션으로 새 원격을 기본 origin으로 전환(-d)
#
# 사용법:
#   chmod +x scripts/push_to_new_remote.sh
#   ./scripts/push_to_new_remote.sh <새_원격_URL> [옵션]
#
# 옵션:
#   -n, --name NAME            새 원격 이름(기본: new-origin)
#   -d, --default              푸시 후 새 원격을 기본 origin으로 전환
#   -u, --upstream             현재 체크아웃된 브랜치의 업스트림을 새 원격으로 설정
#   -f, --force                강제 푸시 사용(--force)
#       --set-url-if-exists    동일한 원격 이름이 존재하면 URL만 갱신하여 재사용
#   -h, --help                 도움말 출력
#
# 예시:
#   ./scripts/push_to_new_remote.sh https://github.com/org/new-repo.git -u
#   ./scripts/push_to_new_remote.sh git@github.com:org/new-repo.git -d -n backup-origin
#   ./scripts/push_to_new_remote.sh git@github.com:org/new-repo.git -d --set-url-if-exists
set -euo pipefail

usage() {
  cat <<'EOF'
사용법: scripts/push_to_new_remote.sh <새_원격_URL> [옵션]

옵션:
  -n, --name NAME            새 원격 이름(기본: new-origin)
  -d, --default              푸시 후 새 원격을 기본 origin으로 전환
  -u, --upstream             현재 체크아웃된 브랜치의 업스트림을 새 원격으로 설정
  -f, --force                강제 푸시 사용(--force)
      --set-url-if-exists    동일한 원격 이름이 존재하면 URL만 갱신하여 재사용
  -h, --help                 도움말 출력

예시:
  ./scripts/push_to_new_remote.sh https://github.com/org/new-repo.git -u
  ./scripts/push_to_new_remote.sh git@github.com:org/new-repo.git -d -n backup-origin
  ./scripts/push_to_new_remote.sh git@github.com:org/new-repo.git -d --set-url-if-exists
EOF
}

REMOTE_NAME="new-origin"
SET_DEFAULT=false
FORCE_FLAG=""
SET_UPSTREAM=false
SET_URL_IF_EXISTS=false
NEW_URL="${1-}"

if [[ "${1-}" == "-h" || "${1-}" == "--help" ]]; then
  usage
  exit 0
fi

# 인자 파싱
POSITIONAL=()
while [[ $# -gt 0 ]]; do
  case "$1" in
    -n|--name)
      [[ $# -ge 2 ]] || { echo "오류: --name 옵션에는 값이 필요합니다."; usage; exit 1; }
      REMOTE_NAME="$2"; shift 2;;
    -d|--default)
      SET_DEFAULT=true; shift;;
    -f|--force)
      FORCE_FLAG="--force"; shift;;
    -u|--upstream)
      SET_UPSTREAM=true; shift;;
    --set-url-if-exists)
      SET_URL_IF_EXISTS=true; shift;;
    -h|--help)
      usage; exit 0;;
    *)
      POSITIONAL+=("$1"); shift;;
  esac
done
set +u
if [[ ${#POSITIONAL[@]} -gt 0 ]]; then
  NEW_URL="${POSITIONAL[0]}"
fi
set -u

if [[ -z "${NEW_URL:-}" ]]; then
  echo "오류: <새_원격_URL>이 필요합니다."
  usage
  exit 1
fi

# 필수 도구 확인
if ! command -v git >/dev/null 2>&1; then
  echo "오류: git 이 설치되어 있지 않습니다."
  exit 1
fi

# Git 저장소 내부인지 확인
if ! git rev-parse --is-inside-work-tree >/dev/null 2>&1; then
  echo "오류: Git 저장소 디렉터리에서 실행하세요."
  exit 1
fi

echo "[1/4] 환경 확인..."
git --version
echo "- 현재 디렉터리: $(pwd)"
echo "- 현재 원격 목록:"
git remote -v || true

# 작업 트리 상태 안내(강제 푸시가 아닌 이상 영향은 없음)
if git status --porcelain | grep -q .; then
  echo "참고: 커밋되지 않은 변경사항이 있습니다. 필요시 커밋/스태시 후 진행하세요."
fi

echo
echo "[2/4] 원격 설정: ${REMOTE_NAME} -> ${NEW_URL}"
if git remote | grep -qx "${REMOTE_NAME}"; then
  if [[ "${SET_URL_IF_EXISTS}" == "true" ]]; then
    echo "- 기존 원격 '${REMOTE_NAME}' 발견: URL을 새 URL로 갱신합니다."
    git remote set-url "${REMOTE_NAME}" "${NEW_URL}"
  else
    echo "오류: 원격 '${REMOTE_NAME}' 가 이미 존재합니다. --name 로 다른 이름을 사용하거나 --set-url-if-exists 옵션을 사용하세요."
    exit 1
  fi
else
  git remote add "${REMOTE_NAME}" "${NEW_URL}"
fi

echo
echo "[3/4] 새 원격으로 전체 브랜치/태그 푸시"
echo "- 모든 브랜치 푸시 중..."
git push ${FORCE_FLAG} --all "${REMOTE_NAME}"
echo "- 모든 태그 푸시 중..."
git push ${FORCE_FLAG} --tags "${REMOTE_NAME}"

# 업스트림 설정
CURRENT_BRANCH="$(git branch --show-current || true)"
if [[ "${SET_UPSTREAM}" == "true" ]]; then
  if [[ -n "${CURRENT_BRANCH}" ]]; then
    echo "- 현재 브랜치(${CURRENT_BRANCH}) 업스트림을 '${REMOTE_NAME}/${CURRENT_BRANCH}' 로 설정"
    git push -u "${REMOTE_NAME}" "${CURRENT_BRANCH}"
  else
    echo "경고: 현재 HEAD가 detached 상태로 업스트림 설정을 생략합니다."
  fi
fi

echo
echo "[4/4] 마무리 작업"
if [[ "${SET_DEFAULT}" == "true" ]]; then
  if git remote | grep -qx origin; then
    echo "- 기존 origin 제거"
    git remote remove origin
  fi
  echo "- '${REMOTE_NAME}' 를 'origin' 으로 이름 변경"
  git remote rename "${REMOTE_NAME}" origin
  FINAL_REMOTE="origin"
else
  FINAL_REMOTE="${REMOTE_NAME}"
fi

echo
echo "새 원격 설정 결과:"
git remote -v

echo
echo "원격 '${FINAL_REMOTE}' 에서 참조 목록 확인:"
git ls-remote "${FINAL_REMOTE}" | head -n 20 || true

echo
echo "완료되었습니다."
echo "참고:"
echo " - 인증 오류가 나면 토큰/SSH 키 권한을 확인하세요."
echo " - 보호 브랜치 정책이 있는 경우 force-push가 차단될 수 있습니다."
echo " - Git LFS를 사용 중이라면 'git lfs install' 후 다시 푸시해야 할 수 있습니다."
