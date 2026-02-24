# 05. Skills 상세 설계 프롬프트

> 각 skill 파일의 구체적인 내용을 설계할 때 사용한 프롬프트와 설계 의도.

---

## 프롬프트: writing-plans skill 상세 설계

```
writing-plans.md skill을 작성해줘.

핵심 원칙:
- 구현자가 프로젝트 맥락을 모른다고 가정
- 각 태스크는 2-5분 분량의 단일 행동
- "테스트 작성" → "실패 확인" → "구현" → "통과 확인" → "커밋" 각각이 별도 step
- 정확한 파일 경로, 완전한 코드, 실행 명령, 예상 출력 포함
- 계획 문서는 docs/plans/에 저장

이 skill이 중요한 이유:
AI가 코드를 작성하기 전에 전체 그림을 먼저 그리도록 강제한다.
"일단 코드부터" 접근을 방지하고, 설계 → 테스트 → 구현 순서를 보장한다.
```

## 프롬프트: test-driven-development skill 상세 설계

```
test-driven-development.md skill을 작성해줘.

핵심 원칙:
- "NO PRODUCTION CODE WITHOUT A FAILING TEST FIRST" 를 Iron Law로 명시
- 테스트가 실패하는 것을 직접 확인하지 않으면 올바른 테스트인지 알 수 없음
- Red-Green-Refactor 사이클을 명확하게 정의
- "나중에 테스트 작성", "수동으로 확인함" 같은 변명을 명시적으로 차단

이 프로젝트에서 특히 중요한 이유:
동시성 제어는 수동 테스트로 검증이 불가능하다.
"정원 1명에 100명 동시 신청 → 정확히 1명 성공"을 보장하려면
멀티스레드 테스트가 필수이며, 이를 TDD로 먼저 작성해야 한다.
```

## 프롬프트: verification-before-completion skill 상세 설계

```
verification-before-completion.md skill을 작성해줘.

핵심 원칙:
- "Evidence before claims, always" 를 핵심 원칙으로
- AI가 "아마 통과할 것이다", "코드를 보면 맞다" 같은 추측을 하지 못하게 차단
- 완료 주장 전에 반드시 검증 커맨드 실행 + 출력 결과 확인
- "should", "probably", "seems to" 사용 시 Red Flag로 표시

이 skill이 중요한 이유:
AI 에이전트의 가장 큰 약점은 "환각"이다.
코드를 보고 "이건 될 것이다"라고 판단하지만 실제로 실행하면 실패하는 경우가 많다.
이 skill은 AI가 주관적 판단이 아닌 객관적 증거로만 완료를 주장하도록 강제한다.
```

## 프롬프트: systematic-debugging skill 상세 설계

```
systematic-debugging.md skill을 작성해줘.

핵심 원칙:
- "ALWAYS find root cause before attempting fixes"
- 증상 수정이 아닌 근본 원인 해결
- 3회 수정 실패 시 아키텍처 자체를 재검토 (Three-Fix Rule)
- Phase별 접근: 조사 → 패턴 분석 → 가설 검증 → 구현

이 프로젝트에서 적용 예:
Spring Boot 4.x에서 패키지 구조가 변경되었을 때,
단순히 import를 이것저것 바꿔보는 대신
jar 파일 내부 클래스 목록을 직접 확인하여 근본 원인을 파악했다.
```

## 프롬프트: subagent-driven-development skill 상세 설계

```
subagent-driven-development.md skill을 작성해줘.

핵심 원칙:
- 태스크당 fresh 서브에이전트 디스패치 (컨텍스트 오염 방지)
- 2단계 리뷰: 스펙 준수 검토 → 코드 품질 검토
- 리뷰에서 발견된 이슈가 해결되기 전까지 다음 태스크 진행 금지

이 skill이 중요한 이유:
독립적인 태스크(엔티티 생성, 컨트롤러 구현 등)를 병렬로 처리할 때
각 서브에이전트가 이전 태스크의 실수에 영향받지 않도록 한다.
```

## 프롬프트: executing-plans / finishing-a-development-branch skill

```
executing-plans.md와 finishing-a-development-branch.md skill을 작성해줘.

executing-plans:
- 3개 태스크 단위 배치 실행
- 각 배치 완료 후 결과 보고
- 블로커 발생 시 즉시 중단

finishing-a-development-branch:
- 전체 테스트 통과 확인이 전제조건
- 4가지 옵션: 로컬 머지 / PR 생성 / 유지 / 삭제
- 테스트 실패 상태에서 절대 진행 금지
```

---

## Skills 간의 연결 구조

```
writing-plans ──→ executing-plans ──→ finishing-a-development-branch
                       │
                       ├── test-driven-development (각 태스크 내부)
                       ├── systematic-debugging (문제 발생 시)
                       ├── verification-before-completion (완료 검증)
                       └── subagent-driven-development (병렬 태스크)
```

이 구조를 통해 "계획 → 실행 → 검증 → 마무리"의 전체 개발 사이클이 체계적으로 관리된다.
