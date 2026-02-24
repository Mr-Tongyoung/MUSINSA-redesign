# 01. Skills 구성 프롬프트

> 프로젝트 시작 전, Claude Code의 `.claude/skills/` 디렉토리에 7개의 개발 워크플로우 skill을 구성했다.
> 각 skill은 특정 개발 상황에서 자동으로 적용되어 일관된 품질을 보장한다.

---

## 프롬프트: Skills 디렉토리 구성

```
.claude/skills/ 디렉토리에 다음 7개 skill을 생성해줘.
각 skill은 특정 개발 상황에서 Claude가 반드시 따라야 할 워크플로우를 정의한다.

1. writing-plans.md
   - 코드 작성 전 구현 계획 수립용
   - PROBLEM.md를 분석하여 bite-sized 태스크로 분해
   - docs/plans/YYYY-MM-DD-<feature-name>.md에 계획 저장
   - 각 태스크에 정확한 파일 경로, 코드, 테스트 명령, 커밋 메시지 포함
   - DRY, YAGNI, TDD, 빈번한 커밋 원칙

2. executing-plans.md
   - 작성된 계획을 실제로 구현할 때 사용
   - 3개 태스크 단위 배치로 실행
   - 각 배치 완료 후 결과 보고 및 피드백 반영
   - 블로커 발생 시 즉시 중단

3. test-driven-development.md
   - 모든 코드 작성 시 적용
   - Red-Green-Refactor 사이클 엄수
   - 프로덕션 코드 작성 전 반드시 실패하는 테스트 먼저 작성
   - 테스트가 실패하는 것을 직접 확인한 후에만 구현

4. systematic-debugging.md
   - 테스트 실패, 빌드 오류, 동시성 버그 등 문제 발생 시
   - 수정 시도 전에 반드시 근본 원인 분석 먼저
   - 에러 메시지 전체 읽기 → 재현 → 최근 변경 확인 → 데이터 흐름 추적
   - 3회 수정 실패 시 아키텍처 재검토

5. verification-before-completion.md
   - 작업 완료 선언 전, 커밋 전, 다음 태스크로 넘어가기 전
   - "완료", "성공", "통과" 등의 단어 사용 전 반드시 검증 커맨드 실행
   - "should pass", "probably works" 같은 추측 표현 금지
   - 증거(실행 결과) 없이 완료 주장 금지

6. subagent-driven-development.md
   - 독립적인 태스크를 병렬로 처리할 때
   - 태스크당 fresh 서브에이전트 디스패치
   - 2단계 리뷰: 스펙 준수 검토 → 코드 품질 검토

7. finishing-a-development-branch.md
   - 기능 구현 완료 후 최종 마무리
   - 전체 테스트 스위트 실행 → 통과 확인
   - 4가지 옵션 제시: 로컬 머지 / PR 생성 / 유지 / 삭제
```

## 의도

- **일관성**: 어떤 세션에서든 동일한 개발 프로세스 적용
- **품질 보장**: TDD, 검증, 체계적 디버깅이 습관이 아닌 시스템으로 강제
- **AI 환각 방지**: verification-before-completion skill이 "아마 될 것이다" 같은 추측을 차단
- **워크플로우 체계화**: writing-plans → executing-plans → TDD → verification 순서로 자연스럽게 흘러가도록 설계

## 생성된 파일

```
.claude/skills/
├── writing-plans.md
├── executing-plans.md
├── test-driven-development.md
├── systematic-debugging.md
├── verification-before-completion.md
├── subagent-driven-development.md
└── finishing-a-development-branch.md
```
