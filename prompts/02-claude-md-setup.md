# 02. CLAUDE.md 에이전트 지침 작성 프롬프트

> 프로젝트 루트에 CLAUDE.md를 작성하여 AI 에이전트가 프로젝트 전반의 맥락을 이해하고 일관된 규칙을 따르도록 했다.

---

## 프롬프트

```
CLAUDE.md 파일을 작성해줘. 이 파일은 AI 에이전트(Claude Code)가 이 프로젝트에서 작업할 때
반드시 따라야 할 지침을 담는다.

포함할 내용:

1. 프로젝트 개요
   - 대학교 수강신청 REST API 서버
   - 동시성 제어가 핵심 요구사항, 정원 초과 절대 불가

2. 기술 스택
   - Java 17, Spring Boot 4.0.3, Gradle
   - 패키지: org.example.courseregistraion
   - 인메모리 DB (추후 결정)
   - JUnit 5 + Spring Boot Test

3. 빌드 & 실행 명령어
   - ./gradlew build, bootRun, test
   - curl http://localhost:8080/health

4. 프로젝트 구조
   - 레이어드 아키텍처: controller/service/repository/domain/dto/config/exception/init

5. 핵심 비즈니스 규칙
   - 동시성 제어: 정원 1명 남은 강좌에 100명 동시 신청 → 정확히 1명만 성공
   - 학점 제한: 최대 18학점
   - 시간 충돌: 같은 시간대 두 강좌 불가
   - 정원 관리: 절대 초과 불가

6. 데이터 규모
   - 학과 10+, 강좌 500+, 학생 10,000+, 교수 100+
   - 서버 시작 시 프로그래밍 로직으로 동적 생성
   - 현실적인 한국 대학 데이터 (김민준, 자료구조, 컴퓨터공학과 등)

7. Skills 적용 지침
   - .claude/skills/ 디렉토리의 7개 skill을 각각 언제, 어떻게 적용하는지 명시
   - 개발 워크플로우: writing-plans → executing-plans → TDD → debugging → verification → finishing

8. 코딩 컨벤션
   - Java 17 기능 활용 (record, sealed class 등)
   - Lombok 사용
   - conventional commits
   - REST API 일관된 JSON 형식

9. 제출물 구조
   - CLAUDE.md, README.md, docs/, prompts/, src/
```

## 의도

- **맥락 주입**: AI가 매 세션마다 프로젝트의 핵심 제약사항(동시성, 18학점, 시간 충돌)을 인지
- **Skills 연결**: CLAUDE.md에서 skills를 참조하여 전체 워크플로우가 연결되도록
- **일관성**: 어떤 세션에서든 동일한 코딩 컨벤션과 아키텍처 유지
- **평가 대비**: 제출물 구조를 명시하여 문서 누락 방지
