#!/usr/bin/env bash
set -euo pipefail

GRADLE_VERSION="${GRADLE_VERSION:-8.12.1}"
BASE_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

GRADLE_HOME="${BASE_DIR}/.gradle-local/gradle-${GRADLE_VERSION}"
GRADLE_BIN="${GRADLE_HOME}/bin/gradle"

if [[ ! -x "${GRADLE_BIN}" ]]; then
  mkdir -p "${BASE_DIR}/.gradle-local"
  ZIP="${BASE_DIR}/.gradle-local/gradle-${GRADLE_VERSION}-bin.zip"

  if [[ ! -f "${ZIP}" ]]; then
    echo "Downloading Gradle ${GRADLE_VERSION}..."
    curl -fsSL -o "${ZIP}" "https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip"
  fi

  echo "Installing Gradle ${GRADLE_VERSION}..."
  rm -rf "${GRADLE_HOME}"
  unzip -q -o "${ZIP}" -d "${BASE_DIR}/.gradle-local"
fi

exec "${GRADLE_BIN}" -p "${BASE_DIR}" "$@"

