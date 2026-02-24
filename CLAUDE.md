# 대학교 수강신청 시스템 - AI 에이전트 지침

## 프로젝트 개요

대학교 수강신청 REST API 서버. 동시성 제어가 핵심 요구사항이며, 정원 초과는 절대 불가.

## 기술 스택

| 항목 | 내용 |
|------|------|
| 언어 | Java 17 |
| 프레임워크 | Spring Boot 4.0.3 |
| 빌드 | Gradle |
| 패키지 | `org.example.courseregistraion` |
| DB | 인메모리 (추후 결정) |
| 테스트 | JUnit 5 + Spring Boot Test |

## 빌드 & 실행

```bash
# 빌드
./gradlew build

# 실행
./gradlew bootRun

# 테스트
./gradlew test

# 헬스체크 확인
curl http://localhost:8080/health
```

## 프로젝트 구조

```
src/main/java/org/example/courseregistraion/
├── controller/     # REST 컨트롤러
├── service/        # 비즈니스 로직 + 동시성 제어
├── repository/     # 데이터 접근 계층
├── domain/         # 엔티티/모델
├── dto/            # 요청/응답 DTO
├── config/         # 설정 클래스
├── exception/      # 예외 처리
└── init/           # 초기 데이터 생성
```

## 핵심 비즈니스 규칙

1. **동시성 제어**: 정원 1명 남은 강좌에 100명 동시 신청 시 정확히 1명만 성공
2. **학점 제한**: 학생당 최대 18학점
3. **시간 충돌**: 같은 시간대에 두 개 강좌 수강 불가
4. **정원 관리**: 절대 정원 초과 불가

## 데이터 규모

| 항목 | 최소 수량 |
|------|----------|
| 학과 | 10개 |
| 강좌 | 500개 |
| 학생 | 10,000명 |
| 교수 | 100명 |

- 데이터는 서버 시작 시 프로그래밍 로직으로 동적 생성 (정적 파일 불가)
- 현실적인 한국 대학 데이터 (김민준, 자료구조, 컴퓨터공학과 등)
- 1분 이내 생성 완료

## 제출물 구조

```
project-root/
├── CLAUDE.md                ← 이 파일
├── README.md                ← 빌드/실행 방법
├── docs/
│   ├── REQUIREMENTS.md      ← 요구사항 분석 + 설계 결정
│   └── API.md               ← API 명세서
├── prompts/                 ← 프롬프트 이력
└── src/                     ← 소스 코드
```

---

# Skills 적용 지침

## 사용 가능한 Skills

`.claude/skills/` 디렉토리에 7개 skill이 등록되어 있다. 각 skill은 특정 상황에서 반드시 적용한다.

### 1. writing-plans (계획 수립)

**적용 시점:** 코드 작성 전, 요구사항 분석 및 구현 계획 수립 단계
**사용 방법:**
- PROBLEM.md를 분석하여 bite-sized 태스크로 분해
- `docs/plans/YYYY-MM-DD-<feature-name>.md`에 계획 저장
- 각 태스크에 정확한 파일 경로, 코드, 테스트 명령, 커밋 메시지 포함
- DRY, YAGNI, TDD, 빈번한 커밋 원칙 준수

### 2. executing-plans (계획 실행)

**적용 시점:** 작성된 계획을 실제로 구현할 때
**사용 방법:**
- 계획을 3개 태스크 단위 배치로 실행
- 각 배치 완료 후 결과 보고 및 피드백 반영
- 블로커 발생 시 즉시 중단하고 명확화 요청

### 3. test-driven-development (TDD)

**적용 시점:** 모든 코드 작성 시 (특히 동시성 제어, 비즈니스 규칙)
**사용 방법:**
- Red-Green-Refactor 사이클 엄수
- 프로덕션 코드 작성 전 반드시 실패하는 테스트 먼저 작성
- 테스트가 실패하는 것을 직접 확인한 후에만 구현 코드 작성
- 동시성 테스트: 멀티스레드로 동시 수강신청 시 정확히 정원만큼만 성공하는지 검증

**이 프로젝트에서의 TDD 우선순위:**
```
1순위: 동시성 제어 (정원 초과 방지)
2순위: 학점 제한 (18학점 초과 방지)
3순위: 시간 충돌 검증
4순위: 수강신청/취소 기본 흐름
5순위: 조회 API
```

### 4. systematic-debugging (체계적 디버깅)

**적용 시점:** 테스트 실패, 빌드 오류, 동시성 버그 등 문제 발생 시
**사용 방법:**
- 수정 시도 전에 반드시 근본 원인 분석 먼저
- 에러 메시지 전체 읽기 → 재현 → 최근 변경 확인 → 데이터 흐름 추적
- 3회 수정 실패 시 아키텍처 자체를 재검토

### 5. verification-before-completion (완료 전 검증)

**적용 시점:** 작업 완료를 선언하기 전, 커밋 전, 다음 태스크로 넘어가기 전
**사용 방법:**
- "완료", "성공", "통과" 등의 단어를 사용하기 전에 반드시 검증 커맨드 실행
- 검증 체크리스트:
  ```bash
  ./gradlew build          # 빌드 성공 확인
  ./gradlew test           # 전체 테스트 통과 확인
  ./gradlew bootRun &      # 서버 기동 확인
  curl localhost:8080/health  # 헬스체크 응답 확인
  ```
- "should pass", "probably works" 같은 추측 표현 금지
- 증거(실행 결과) 없이 완료 주장 금지

### 6. subagent-driven-development (서브에이전트 개발)

**적용 시점:** 독립적인 태스크를 병렬로 처리할 때
**사용 방법:**
- 태스크당 fresh 서브에이전트 디스패치
- 2단계 리뷰: 스펙 준수 검토 → 코드 품질 검토
- 리뷰 이슈 해결 전 다음 태스크 진행 금지

### 7. finishing-a-development-branch (브랜치 마무리)

**적용 시점:** 기능 구현 완료 후 최종 마무리
**사용 방법:**
- 전체 테스트 스위트 실행 → 통과 확인
- 4가지 옵션 제시: 로컬 머지 / PR 생성 / 유지 / 삭제
- 테스트 실패 상태에서 절대 진행하지 않음

---

## 개발 워크플로우

전체 개발 흐름에서 skill 적용 순서:

```
[1] writing-plans
    └─ PROBLEM.md 분석 → 구현 계획 수립 → docs/plans/에 저장

[2] executing-plans + subagent-driven-development
    └─ 계획을 태스크 단위로 실행 (배치 3개씩)

[3] test-driven-development (각 태스크 내부)
    └─ RED: 실패 테스트 → GREEN: 최소 구현 → REFACTOR: 정리

[4] systematic-debugging (문제 발생 시)
    └─ 근본 원인 분석 → 가설 수립 → 최소 변경 → 검증

[5] verification-before-completion (각 태스크/배치 완료 시)
    └─ 빌드 → 테스트 → 서버 기동 → 헬스체크 → 증거 확인

[6] finishing-a-development-branch (전체 구현 완료 시)
    └─ 전체 테스트 → 커밋 정리 → 최종 확인
```

## 코딩 컨벤션

- Java 17 기능 활용 (record, sealed class, pattern matching 등)
- Lombok 사용 가능 (`@Getter`, `@Builder`, `@RequiredArgsConstructor` 등)
- REST API 응답은 일관된 JSON 형식
- 에러 응답은 HTTP 상태 코드 + 에러 메시지 본문
- 패키지 구조는 레이어드 아키텍처 (controller/service/repository/domain)
- 커밋 메시지: conventional commits (feat:, fix:, test:, docs:, refactor:)
