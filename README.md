# 대학교 수강신청 시스템

동시성 제어가 핵심인 대학교 수강신청 REST API 서버.

## 기술 스택

- Java 17, Spring Boot 4.0.3, Spring Data JPA
- H2 인메모리 DB
- Gradle 빌드

## 빌드 & 실행

```bash
# 빌드
./gradlew build

# 테스트 실행
./gradlew test

# 서버 실행
./gradlew bootRun

# 헬스체크
curl http://localhost:8080/health
```

## API 엔드포인트

| Method | Endpoint | 설명 |
|--------|----------|------|
| GET | `/health` | 헬스체크 |
| GET | `/api/students?page=0&size=20` | 학생 목록 (페이징) |
| GET | `/api/courses?departmentId=1&page=0&size=20` | 강좌 목록 (학과필터, 페이징) |
| GET | `/api/professors?page=0&size=20` | 교수 목록 (페이징) |
| POST | `/api/registrations` | 수강신청 |
| DELETE | `/api/registrations` | 수강취소 |
| GET | `/api/registrations/timetable/{studentId}` | 시간표 조회 |

## 사용 예시

```bash
# 수강신청
curl -X POST http://localhost:8080/api/registrations \
  -H "Content-Type: application/json" \
  -d '{"studentId": 1, "courseId": 1}'

# 시간표 조회
curl http://localhost:8080/api/registrations/timetable/1

# 수강취소
curl -X DELETE http://localhost:8080/api/registrations \
  -H "Content-Type: application/json" \
  -d '{"studentId": 1, "courseId": 1}'
```

## 초기 데이터

서버 시작 시 자동 생성:
- 15개 학과 (컴퓨터공학과, 경영학과 등)
- 120명+ 교수
- 600개+ 강좌
- 10,000명 학생

## 핵심 비즈니스 규칙

1. **동시성 제어**: 비관적 락(`SELECT FOR UPDATE`)으로 정원 초과 방지
2. **학점 제한**: 학생당 최대 18학점
3. **시간 충돌**: 동일 시간대 중복 수강 불가
4. **정원 관리**: `enrolledCount`로 실시간 잔여석 관리

## 프로젝트 구조

```
src/main/java/org/example/courseregistraion/
├── controller/     # REST 컨트롤러
├── service/        # 비즈니스 로직 + 동시성 제어
├── repository/     # JPA 리포지토리
├── domain/         # 엔티티 (Department, Professor, Student, Course, Registration)
├── dto/            # 요청/응답 DTO (record)
├── exception/      # BusinessException + GlobalExceptionHandler
└── init/           # DataInitializer (초기 데이터 생성)
```
