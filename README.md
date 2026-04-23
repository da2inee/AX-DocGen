## ax-docgen (Spring REST Docs)

이 프로젝트는 **Spring REST Docs** 기반으로 다음 파이프라인이 한 번에 돌도록 구성합니다.

- 테스트 실행 → `build/generated-snippets` 생성
- Asciidoctor로 HTML 생성
- 생성된 HTML을 `bootJar`에 포함 (`static/docs`)

### 로컬 실행

Java 17이 설치되어 있어야 합니다.

Gradle이 설치되어 있으면:

```bash
gradle test asciidoctor bootJar
```

Gradle이 설치되어 있지 않으면, 아래처럼 “임시 Gradle 다운로드” 방식으로 실행할 수 있습니다.

```bash
bash ./tools/gradle.sh test asciidoctor bootJar
```

### 결과물

- Snippets: `build/generated-snippets`
- HTML: `build/docs/asciidoc/index.html`
- Jar 포함 문서: `BOOT-INF/classes/static/docs/index.html`

