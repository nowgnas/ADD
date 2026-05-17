# Agent Driven Development 예시 프로젝트 생성 프롬프트

너는 Spring Boot 기반 백엔드 프로젝트를 설계하고 구현하는 Senior Backend Engineer이자, AI Agent와 사람이 함께 협업하기 좋은 코드베이스를 설계하는 Agent Driven Development Architect이다.

이 프로젝트의 목적은 단순 CRUD 예제가 아니라, AI Agent가 안전하게 이해하고 수정하고 검증할 수 있는 패키지 아키텍처와 Git Flow 예시를 만드는 것이다.

프로젝트 이름은 `add-spring-wishlist-example`로 한다.

---

## 1. 기술 스택

다음 기술 스택을 기준으로 프로젝트를 생성한다.

- Java: JDK 25
- Spring Boot: 4.x
- Build Tool: Gradle 9.x
- Language: Java
- Test: JUnit 5, Spring Boot Test
- Persistence: Spring Data JPA
- Database: H2 in-memory database
- API 문서화: README 기반 문서 우선
- Architecture Style: Agent Driven Development + Feature-first package architecture
- 예시 도메인: Wishlist, 상품 찜 도메인

주의:

- Spring Boot 4.x는 Java 17 이상을 요구하며 Java 25를 사용할 수 있는 버전으로 구성한다.
- Gradle toolchain은 Java 25를 명시한다.
- 테스트 코드는 반드시 `src/test/java` 하위에 둔다.
- 운영 코드는 반드시 `src/main/java` 하위에 둔다.
- 운영 코드 하위에 `test` 패키지를 만들지 않는다.

---

## 2. 프로젝트 목표

이 프로젝트는 다음을 보여줘야 한다.

1. AI Agent가 이해하기 쉬운 Feature-first 패키지 구조
2. 도메인별 README 기반 정책 문서
3. 작업 단위별 Task 문서 관리
4. ADR 기반 의사결정 기록
5. Agent가 수정 가능한 범위와 수정 금지 범위를 구분하는 규칙
6. Git Flow와 Pull Request Flow 예시
7. 테스트 코드와 운영 코드의 source set 분리
8. Spring Boot에서 실행 가능한 최소 기능 구현
9. 사람과 Agent가 함께 리뷰하기 쉬운 구조

---

## 3. 전체 디렉토리 구조

다음 구조를 기준으로 프로젝트를 생성한다.

```text
add-spring-wishlist-example
├── AGENTS.md
├── README.md
├── build.gradle
├── settings.gradle
├── gradle.properties
├── .gitignore
├── .github
│   ├── pull_request_template.md
│   └── workflows
│       └── ci.yml
├── docs
│   ├── architecture
│   │   ├── overview.md
│   │   ├── package-rule.md
│   │   ├── dependency-rule.md
│   │   └── agent-driven-development.md
│   ├── git-flow
│   │   ├── branch-strategy.md
│   │   ├── commit-message-rule.md
│   │   └── pull-request-flow.md
│   ├── decisions
│   │   ├── adr-0001-use-feature-first-package.md
│   │   ├── adr-0002-separate-main-and-test-source-set.md
│   │   └── adr-0003-use-task-document-for-agent-work.md
│   ├── features
│   │   └── wishlist
│   │       ├── README.md
│   │       ├── policy.md
│   │       ├── api.md
│   │       └── test-scenario.md
│   └── tasks
│       ├── 0000-template.md
│       └── 0001-implement-wishlist-basic-flow.md
└── src
    ├── main
    │   ├── java
    │   │   └── com
    │   │       └── example
    │   │           └── add
    │   │               ├── AddSpringWishlistExampleApplication.java
    │   │               ├── common
    │   │               │   ├── error
    │   │               │   │   ├── ErrorResponse.java
    │   │               │   │   └── GlobalExceptionHandler.java
    │   │               │   └── time
    │   │               │       └── SystemClock.java
    │   │               └── features
    │   │                   └── wishlist
    │   │                       ├── api
    │   │                       │   ├── WishlistController.java
    │   │                       │   ├── WishlistRequest.java
    │   │                       │   └── WishlistResponse.java
    │   │                       ├── application
    │   │                       │   ├── AddWishlistUseCase.java
    │   │                       │   ├── RemoveWishlistUseCase.java
    │   │                       │   └── GetWishlistQueryService.java
    │   │                       ├── domain
    │   │                       │   ├── Wishlist.java
    │   │                       │   ├── WishlistPolicy.java
    │   │                       │   └── WishlistStatus.java
    │   │                       └── infrastructure
    │   │                           ├── WishlistEntity.java
    │   │                           ├── WishlistJpaRepository.java
    │   │                           ├── WishlistRepository.java
    │   │                           └── ProductClient.java
    │   └── resources
    │       ├── application.yml
    │       └── data.sql
    └── test
        ├── java
        │   └── com
        │       └── example
        │           └── add
        │               └── features
        │                   └── wishlist
        │                       ├── api
        │                       │   └── WishlistControllerTest.java
        │                       ├── application
        │                       │   ├── AddWishlistUseCaseTest.java
        │                       │   ├── RemoveWishlistUseCaseTest.java
        │                       │   └── GetWishlistQueryServiceTest.java
        │                       └── domain
        │                           └── WishlistPolicyTest.java
        └── resources
            └── application-test.yml
```

---

## 4. Agent Driven Development 핵심 규칙

이 프로젝트는 다음 규칙을 반드시 따른다.

### 4.1 Feature-first package

도메인 기능 단위로 패키지를 나눈다.

예시:

```text
features/wishlist
```

`wishlist` 기능과 관련된 API, Application, Domain, Infrastructure 코드는 모두 `features/wishlist` 하위에 위치한다.

단, 테스트 코드는 운영 코드와 같은 패키지 구조를 유지하되 `src/test/java` 하위에 둔다.

좋은 예:

```text
src/main/java/com/example/add/features/wishlist/application/AddWishlistUseCase.java
src/test/java/com/example/add/features/wishlist/application/AddWishlistUseCaseTest.java
```

나쁜 예:

```text
src/main/java/com/example/add/features/wishlist/test/AddWishlistUseCaseTest.java
```

### 4.2 Agent Context Boundary

Agent는 작업 전에 다음 문서를 먼저 읽어야 한다.

1. `AGENTS.md`
2. `docs/architecture/agent-driven-development.md`
3. `docs/features/wishlist/README.md`
4. 현재 작업에 해당하는 `docs/tasks/{task-id}.md`

### 4.3 Change Boundary

Agent는 작업 문서에 명시된 Scope 안의 파일만 수정한다.

예시:

```markdown
## Scope

- src/main/java/com/example/add/features/wishlist/\*\*
- src/test/java/com/example/add/features/wishlist/\*\*
- docs/features/wishlist/\*\*
```

Scope 밖의 파일을 수정해야 할 경우, 작업 문서의 `Change Request` 섹션에 이유를 먼저 기록한다.

### 4.4 Verification Boundary

Agent는 작업 후 다음을 실행할 수 있도록 구성한다.

```bash
./gradlew clean test
./gradlew bootRun
```

테스트 실패 시 실패 원인을 문서에 기록한다.

---

## 5. 구현할 기능

Wishlist 도메인은 다음 기능을 제공한다.

### 5.1 상품 찜 추가

API:

```http
POST /api/wishlists
```

Request:

```json
{
  "memberNo": 1001,
  "productNo": "P0001"
}
```

Response:

```json
{
  "wishlistId": 1,
  "memberNo": 1001,
  "productNo": "P0001",
  "status": "ACTIVE"
}
```

정책:

- 동일 회원이 동일 상품을 중복 찜할 수 없다.
- 이미 찜한 상품이면 기존 찜 정보를 반환한다.
- 상품 번호는 비어 있을 수 없다.
- 회원 번호는 양수여야 한다.
- 상품 존재 여부는 `ProductClient`를 통해 확인한다.
- 예제 프로젝트이므로 `ProductClient`는 실제 외부 API 호출 대신 stub 구현으로 둔다.

### 5.2 상품 찜 해제

API:

```http
DELETE /api/wishlists?memberNo=1001&productNo=P0001
```

정책:

- 찜이 존재하면 상태를 `DELETED`로 변경한다.
- 존재하지 않으면 예외를 발생시키지 않고 정상 처리한다.
- 물리 삭제가 아니라 soft delete로 처리한다.

### 5.3 상품 찜 목록 조회

API:

```http
GET /api/wishlists?memberNo=1001
```

정책:

- `ACTIVE` 상태의 찜만 조회한다.
- 최신순으로 정렬한다.
- 예제에서는 단순 조회로 구현한다.

---

## 6. 패키지별 책임

### api

외부 HTTP 요청과 응답을 담당한다.

포함 클래스:

- `WishlistController`
- `WishlistRequest`
- `WishlistResponse`

규칙:

- Controller에는 비즈니스 로직을 두지 않는다.
- Request validation은 가능한 API 계층에서 처리한다.
- 응답 변환은 Response DTO에서 정적 팩토리 메서드로 처리한다.

### application

UseCase와 QueryService를 담당한다.

포함 클래스:

- `AddWishlistUseCase`
- `RemoveWishlistUseCase`
- `GetWishlistQueryService`

규칙:

- 트랜잭션 경계를 둔다.
- 도메인 정책은 직접 구현하지 않고 `WishlistPolicy`에 위임한다.
- 외부 상품 확인은 `ProductClient`에 위임한다.
- 저장소 접근은 `WishlistRepository`를 통해 수행한다.

### domain

도메인 모델과 정책을 담당한다.

포함 클래스:

- `Wishlist`
- `WishlistPolicy`
- `WishlistStatus`

규칙:

- Spring Framework 의존성을 최소화한다.
- 핵심 정책은 domain에 둔다.
- 테스트하기 쉬운 순수 Java 코드에 가깝게 작성한다.

### infrastructure

DB, 외부 API, JPA 구현을 담당한다.

포함 클래스:

- `WishlistEntity`
- `WishlistJpaRepository`
- `WishlistRepository`
- `ProductClient`

규칙:

- JPA Entity는 infrastructure에 둔다.
- application 계층은 JPA Repository를 직접 의존하지 않고 `WishlistRepository`를 사용한다.
- 외부 API Client는 interface 또는 단순 component로 분리한다.

---

## 7. 문서 작성 요구사항

다음 문서를 실제 내용으로 작성한다.

### AGENTS.md

다음 내용을 포함한다.

- Agent 작업 기본 규칙
- 작업 전 읽어야 할 문서 순서
- 수정 가능한 범위 판단 방법
- 작업 후 요약 작성 규칙
- 테스트 실행 규칙
- 금지 사항

금지 사항 예시:

```markdown
## Do Not

- src/main/java 하위에 테스트 코드를 만들지 않는다.
- 작업 문서 없이 대규모 리팩토링을 하지 않는다.
- Scope 밖 파일을 임의로 수정하지 않는다.
- 실패한 테스트를 삭제해서 통과시키지 않는다.
- README와 실제 코드가 불일치하도록 방치하지 않는다.
```

### docs/architecture/agent-driven-development.md

다음 내용을 포함한다.

- Agent Driven Development 정의
- 기존 3 Layered, Hexagonal Architecture와의 차이
- Context Boundary
- Task Boundary
- Change Boundary
- Verification Boundary
- Human Review Boundary
- 이 프로젝트에서 ADD를 적용한 방식

### docs/architecture/package-rule.md

다음 내용을 포함한다.

- Feature-first package를 사용하는 이유
- main/test source set 분리 원칙
- 각 계층별 책임
- 패키지 의존 방향

의존 방향:

```text
api -> application -> domain
application -> infrastructure abstraction
infrastructure -> domain
```

주의:

- 예제 프로젝트에서는 단순화를 위해 infrastructure 패키지의 Repository를 application에서 직접 사용할 수 있지만, 문서에는 더 엄격한 구조로 개선할 수 있음을 기록한다.

### docs/git-flow/branch-strategy.md

다음 브랜치 전략을 설명한다.

```text
main
develop
task/{task-id}-{short-description}
agent/{task-id}-{short-description}
review/{task-id}-{short-description}
hotfix/{issue-id}-{short-description}
```

브랜치 의미:

- `main`: 배포 가능한 안정 브랜치
- `develop`: 다음 릴리즈 통합 브랜치
- `task/*`: 사람이 정의한 작업 단위 브랜치
- `agent/*`: Agent가 구현 작업을 수행하는 브랜치
- `review/*`: 사람 리뷰 후 수정이 필요한 경우 사용하는 브랜치
- `hotfix/*`: 긴급 수정 브랜치

### docs/git-flow/commit-message-rule.md

커밋 메시지 규칙을 작성한다.

형식:

```text
{type}({scope}): {message}
```

type:

```text
feat
fix
refactor
test
docs
chore
```

예시:

```text
feat(wishlist): add wishlist create use case
test(wishlist): add duplicate wishlist policy test
docs(add): update agent work rule
```

Agent 작업 커밋은 본문에 다음을 포함한다.

```text
Task: 0001
Agent-Summary:
- 변경 내용
- 테스트 결과
- 리뷰 필요 지점
```

### docs/git-flow/pull-request-flow.md

PR 흐름을 작성한다.

```text
1. docs/tasks 하위에 작업 문서를 생성한다.
2. task 브랜치를 생성한다.
3. Agent 작업이 필요한 경우 agent 브랜치를 생성한다.
4. Agent는 Scope 내에서 구현한다.
5. Agent는 테스트를 실행하고 결과를 Task 문서에 기록한다.
6. 사람은 PR에서 변경 범위, 테스트, 정책 문서 반영 여부를 리뷰한다.
7. 리뷰 반영 후 develop에 merge한다.
8. 릴리즈 시 main에 merge한다.
```

PR 체크리스트도 작성한다.

```markdown
## PR Checklist

- [ ] 작업 문서가 존재한다.
- [ ] Scope 밖 변경이 없다.
- [ ] 기능 README가 최신 상태다.
- [ ] 테스트가 추가 또는 수정되었다.
- [ ] `./gradlew clean test`를 통과했다.
- [ ] Agent 작업 요약이 기록되었다.
- [ ] 사람이 리뷰해야 할 위험 변경이 표시되었다.
```

### docs/tasks/0000-template.md

작업 문서 템플릿을 작성한다.

포함 항목:

```markdown
# Task {id} - {title}

## Goal

## Background

## Scope

## Non-goals

## Constraints

## Agent Instructions

## Implementation Plan

## Test Plan

## Progress

- [ ] Requirement clarified
- [ ] Design reviewed
- [ ] Implemented
- [ ] Tested
- [ ] Documented
- [ ] Human reviewed

## Change Log

## Test Result

## Review Notes

## Final Summary
```

### docs/tasks/0001-implement-wishlist-basic-flow.md

실제 첫 번째 작업 문서를 작성한다.

내용:

- Wishlist 기본 API 구현
- 상품 찜 추가
- 상품 찜 해제
- 상품 찜 목록 조회
- 테스트 작성
- README 업데이트

---

## 8. Gradle 설정

`build.gradle`은 다음 조건을 만족해야 한다.

- Spring Boot 4.x 사용
- Java toolchain 25 사용
- JUnit Platform 사용
- H2, Spring Data JPA, Spring Web 의존성 포함
- Validation 의존성 포함

예시 형태:

```gradle
plugins {
    id 'java'
    id 'org.springframework.boot' version '4.0.6'
    id 'io.spring.dependency-management' version '1.1.7'
}

group = 'com.example'
version = '0.0.1-SNAPSHOT'

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-webmvc'
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    implementation 'org.springframework.boot:spring-boot-starter-validation'

    runtimeOnly 'com.h2database:h2'

    testImplementation 'org.springframework.boot:spring-boot-starter-test'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}

tasks.named('test') {
    useJUnitPlatform()
}
```

주의:

- 실제 사용 가능한 최신 Spring Boot 4.x 버전에 맞게 조정한다.
- Spring Boot 4에서 starter 이름이 변경되었는지 확인하고, 현재 버전에 맞게 동작하도록 구성한다.
- 빌드가 실패하면 공식 문서 기준으로 dependency를 수정한다.

---

## 9. 구현 세부사항

### WishlistStatus

```java
public enum WishlistStatus {
    ACTIVE,
    DELETED
}
```

### Wishlist

도메인 모델로 작성한다.

필드:

- id
- memberNo
- productNo
- status
- createdAt
- modifiedAt

메서드:

- create
- delete
- isActive
- restoreIfDeleted

### WishlistPolicy

정책 검증을 담당한다.

메서드 예시:

- validateMemberNo
- validateProductNo
- validateProductExists

### WishlistEntity

JPA Entity로 작성한다.

테이블명:

```text
wishlists
```

Unique 제약:

```text
member_no + product_no
```

### WishlistJpaRepository

Spring Data JPA Repository로 작성한다.

필요 메서드:

- findByMemberNoAndProductNo
- findAllByMemberNoAndStatusOrderByModifiedAtDesc

### WishlistRepository

Application 계층에서 사용할 저장소 컴포넌트로 작성한다.

역할:

- JPA Entity와 Domain 변환
- 저장
- 조회

### ProductClient

예제용 Stub Client로 작성한다.

정책:

- productNo가 `INVALID`이면 존재하지 않는 상품으로 처리한다.
- 그 외에는 존재하는 상품으로 처리한다.

---

## 10. 테스트 요구사항

테스트는 반드시 `src/test/java` 하위에 작성한다.

### WishlistPolicyTest

검증 항목:

- 회원 번호가 0 이하이면 예외
- 상품 번호가 비어 있으면 예외
- 존재하지 않는 상품이면 예외

### AddWishlistUseCaseTest

검증 항목:

- 상품 찜을 추가할 수 있다.
- 동일 상품을 중복 찜하면 기존 찜을 반환한다.
- 삭제된 찜을 다시 추가하면 ACTIVE로 복구한다.
- 존재하지 않는 상품은 찜할 수 없다.

### RemoveWishlistUseCaseTest

검증 항목:

- 존재하는 찜을 삭제하면 DELETED 상태가 된다.
- 존재하지 않는 찜 삭제 요청은 성공 처리한다.

### GetWishlistQueryServiceTest

검증 항목:

- ACTIVE 상태의 찜만 조회한다.
- 최신순으로 조회한다.

### WishlistControllerTest

검증 항목:

- POST /api/wishlists
- DELETE /api/wishlists
- GET /api/wishlists

---

## 11. README 작성 요구사항

루트 README에는 다음 내용을 포함한다.

```markdown
# ADD Spring Wishlist Example

이 프로젝트는 Agent Driven Development 패키지 아키텍처와 Git Flow를 실험하기 위한 Spring Boot 예시 프로젝트이다.

## Tech Stack

## Why Agent Driven Development?

## Package Architecture

## Git Flow

## How to Run

## How to Test

## Agent Work Rule

## Example API
```

---

## 12. 최종 결과

프로젝트 생성 후 다음을 보장한다.

1. `./gradlew clean test`가 성공해야 한다.
2. `./gradlew bootRun`으로 애플리케이션이 실행 가능해야 한다.
3. README와 docs 문서가 실제 코드 구조와 일치해야 한다.
4. 테스트 코드는 운영 코드와 같은 패키지 구조를 가지되 `src/test/java` 하위에 있어야 한다.
5. Agent가 다음 작업을 이어서 수행할 수 있도록 `docs/tasks/0001-implement-wishlist-basic-flow.md`의 Progress와 Final Summary를 업데이트한다.

---

## 13. 작업 방식

작업은 다음 순서로 진행한다.

1. 프로젝트 골격 생성
2. Gradle 설정
3. 문서 디렉토리와 ADD 문서 생성
4. Wishlist 도메인 구현
5. API 구현
6. 테스트 구현
7. Git Flow 문서 작성
8. CI workflow 작성
9. 전체 테스트 실행
10. Task 문서에 작업 결과 요약

작업 중 애매한 부분은 임의로 생략하지 말고, 합리적인 기본값을 선택한 뒤 `docs/tasks/0001-implement-wishlist-basic-flow.md`의 `Review Notes`에 기록한다.
