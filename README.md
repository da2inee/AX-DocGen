## ax-docgen (Spring REST Docs)

이 프로젝트는 **Spring REST Docs** 기반으로 다음 파이프라인이 한 번에 돌도록 구성합니다.

- 테스트 실행 → `build/generated-snippets` 생성
- Asciidoctor로 HTML 생성
- 생성된 HTML을 `bootJar`에 포함 (`static/docs`)

## 요구사항

- **JDK 21+** (현재 Gradle toolchain이 21로 설정되어 있음)

## 빠른 시작 (문서 생성)

레포 받은 후 아래 한 줄이면 API 문서(HTML)가 생성됩니다.

```bash
./gradlew test asciidoctor
```

생성된 문서 위치:

- **HTML**: `build/docs/asciidoc/index.html`
- **Snippets**: `build/generated-snippets/`

브라우저로 열기(Mac):

```bash
open build/docs/asciidoc/index.html
```

## 애플리케이션 실행 (선택)

```bash
./gradlew bootRun
```

Jar 빌드(문서 포함):

```bash
./gradlew bootJar
```

## 결과물(산출 위치)

- Snippets: `build/generated-snippets`
- HTML: `build/docs/asciidoc/index.html`
- Jar 포함 문서: `BOOT-INF/classes/static/docs/index.html`

## 팀 공유 시 안내

- 커밋 대상: `src/`, `build.gradle`, `settings.gradle`, `gradle/wrapper/`, `gradlew*`, `.gitignore`, `README.md`
- 커밋 제외(생성물): `build/`, `.gradle/` 등 (이미 `.gitignore`에 반영)

