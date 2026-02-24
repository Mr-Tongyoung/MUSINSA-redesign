# 04. 구현 실행 프롬프트

> executing-plans + test-driven-development skill을 적용하여 계획을 실행했다.

---

## 프롬프트

```
수립된 구현 계획을 실행해줘.

executing-plans skill을 사용해서:
- 계획을 Phase별로 순서대로 실행
- 각 Phase에서 test-driven-development skill 적용 (RED → GREEN → REFACTOR)
- verification-before-completion skill로 각 Phase 완료 시 검증

Phase 1부터 시작:
1. build.gradle에 spring-boot-starter-data-jpa, h2 의존성 추가
2. application.yaml에 H2/JPA 설정
3. GET /health 엔드포인트 TDD로 구현
   - RED: 테스트 먼저 작성 → 실패 확인
   - GREEN: HealthController 구현 → 테스트 통과 확인

이후 Phase 2~10까지 순서대로 진행.
각 Phase 완료 시 ./gradlew build && ./gradlew test로 검증.
```

## TDD 적용 기록

### Phase 1: 헬스체크 TDD

```
RED:   HealthControllerTest.healthCheck_returnsOk() → 404 (컨트롤러 없음)
GREEN: HealthController 생성 → 200 OK {"status":"UP"}
```

### Phase 2-3: 도메인 + Repository

- Department, Professor, Student, Course, Schedule, DayOfWeekEnum, Registration 엔티티 생성
- CourseRepository.findByIdWithLock() — `@Lock(PESSIMISTIC_WRITE)` 적용
- `./gradlew compileJava` → BUILD SUCCESSFUL

### Phase 4: 데이터 초기화

- DataInitializer (CommandLineRunner)
- 15개 학과, 120+ 교수, 600+ 강좌, 10,000명 학생
- 한국어 이름: 성(20) × 이름1(20) × 이름2(20) 조합

### Phase 5-8: API 구현 + 테스트

- StudentController, CourseController, ProfessorController, RegistrationController
- RegistrationService: 비관적 락 → 중복검사 → 정원검사 → 학점검사 → 시간충돌검사
- 전체 테스트: HealthControllerTest, StudentControllerTest, CourseControllerTest,
  ProfessorControllerTest, RegistrationControllerTest

### Phase 9: 동시성 테스트

```
ConcurrencyTest.concurrentRegistration_capacity1_exactlyOneSucceeds()
  → 100 스레드, 정원 1명 → 정확히 1명 성공, 99명 실패 ✓

ConcurrencyTest.concurrentRegistration_capacity30_exactly30Succeed()
  → 100 스레드, 정원 30명 → 정확히 30명 성공, 70명 실패 ✓
```

## systematic-debugging 적용 기록

### 이슈 1: Spring Boot 4.x 패키지 변경

- **증상**: `AutoConfigureMockMvc` import 에러
- **근본 원인**: Spring Boot 4.0.3에서 패키지 구조 변경
  - 기존: `org.springframework.boot.test.autoconfigure.web.servlet`
  - 변경: `org.springframework.boot.webmvc.test.autoconfigure`
- **해결**: jar 내부 클래스 목록 확인 → 올바른 패키지로 import 수정

### 이슈 2: 동시성 테스트 TransactionRequiredException

- **증상**: `findByIdWithLock()` 호출 시 트랜잭션 없음 에러
- **근본 원인**: 테스트 setUp에서 `@Transactional` 없이 비관적 락 메서드 호출
- **해결**: JdbcTemplate으로 직접 UPDATE SQL 실행하여 테스트 데이터 설정

## verification-before-completion 적용 기록

```
✓ ./gradlew build → BUILD SUCCESSFUL
✓ ./gradlew test --rerun → BUILD SUCCESSFUL (전체 테스트 통과)
✓ ./gradlew bootRun → 서버 기동 성공
✓ curl http://localhost:8080/health → {"status":"UP"}
✓ curl /api/students?size=2 → 10,000명, 김민준 (컴퓨터공학과)
✓ curl /api/courses?size=1 → 600개 강좌
✓ POST /api/registrations → 201 Created
✓ GET /api/registrations/timetable/1 → totalCredits: 3
✓ DELETE /api/registrations → 204 No Content
```
