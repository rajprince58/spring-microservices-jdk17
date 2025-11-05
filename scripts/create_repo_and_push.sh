#!/usr/bin/env bash
# Creates a GitHub repo and pushes the current project to feature/init branch.
# Requires gh CLI (https://cli.github.com/) and that you're authenticated.
set -euo pipefail

OWNER="${1:-rajprince58}"
REPO="${2:-spring-microservices-jdk17}"
BRANCH="${3:-feature/init}"

if ! command -v gh >/dev/null 2>&1; then
  echo "Install GitHub CLI (gh) and authenticate first: https://cli.github.com/"
  exit 1
fi

echo "Creating GitHub repo ${OWNER}/${REPO} (public) ..."
gh repo create "${OWNER}/${REPO}" --public --confirm

git init
git checkout -b "${BRANCH}"
git add .
git commit -m "chore: initial scaffold"
git branch -M main
git remote add origin "https://github.com/${OWNER}/${REPO}.git"
git push -u origin "${BRANCH}"
echo "Pushed branch ${BRANCH} to https://github.com/${OWNER}/${REPO}"
echo "Download ZIP: https://github.com/${OWNER}/${REPO}/archive/refs/heads/${BRANCH}.zip"
