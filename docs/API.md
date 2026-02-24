# API 명세서

Base URL: `http://localhost:8080`

---

## 1. 헬스체크

### `GET /health`

서버 상태 확인.

**응답 200**:
```json
{
  "status": "UP"
}
```

---

## 2. 학생 목록

### `GET /api/students`

페이징된 학생 목록 조회.

**파라미터**:
| 이름 | 타입 | 필수 | 기본값 | 설명 |
|------|------|------|--------|------|
| page | int | N | 0 | 페이지 번호 |
| size | int | N | 20 | 페이지 크기 |

**응답 200**:
```json
{
  "content": [
    {
      "id": 1,
      "name": "김민준",
      "studentNumber": "202100010001",
      "departmentName": "컴퓨터공학과",
      "grade": 1
    }
  ],
  "totalElements": 10000,
  "totalPages": 500,
  "number": 0,
  "size": 20
}
```

---

## 3. 강좌 목록

### `GET /api/courses`

페이징된 강좌 목록 조회. 학과 필터 가능.

**파라미터**:
| 이름 | 타입 | 필수 | 기본값 | 설명 |
|------|------|------|--------|------|
| departmentId | long | N | - | 학과 ID 필터 |
| page | int | N | 0 | 페이지 번호 |
| size | int | N | 20 | 페이지 크기 |

**응답 200**:
```json
{
  "content": [
    {
      "id": 1,
      "name": "프로그래밍기초",
      "courseCode": "CSE010-01",
      "credit": 3,
      "capacity": 40,
      "enrolledCount": 5,
      "remainingSeats": 35,
      "section": 1,
      "departmentName": "컴퓨터공학과",
      "professorName": "김민준",
      "schedules": [
        {
          "dayOfWeek": "월",
          "startTime": "09:00",
          "endTime": "10:30"
        },
        {
          "dayOfWeek": "화",
          "startTime": "09:00",
          "endTime": "10:30"
        }
      ]
    }
  ],
  "totalElements": 600,
  "totalPages": 30,
  "number": 0,
  "size": 20
}
```

---

## 4. 교수 목록

### `GET /api/professors`

**파라미터**:
| 이름 | 타입 | 필수 | 기본값 | 설명 |
|------|------|------|--------|------|
| page | int | N | 0 | 페이지 번호 |
| size | int | N | 20 | 페이지 크기 |

**응답 200**:
```json
{
  "content": [
    {
      "id": 1,
      "name": "김민준",
      "departmentName": "컴퓨터공학과"
    }
  ],
  "totalElements": 120,
  "totalPages": 6
}
```

---

## 5. 수강신청

### `POST /api/registrations`

**요청**:
```json
{
  "studentId": 1,
  "courseId": 1
}
```

**응답 201** (성공):
```json
{
  "registrationId": 1,
  "studentId": 1,
  "studentName": "김민준",
  "courseId": 1,
  "courseName": "프로그래밍기초",
  "courseCode": "CSE010-01",
  "credit": 3,
  "registeredAt": "2026-02-24T17:00:00.000000"
}
```

**에러 응답**:

| 상태 코드 | code | 설명 |
|-----------|------|------|
| 404 | NOT_FOUND | 학생 또는 강좌를 찾을 수 없음 |
| 409 | DUPLICATE_REGISTRATION | 이미 수강신청한 강좌 |
| 409 | COURSE_FULL | 강좌 정원 초과 |
| 409 | CREDIT_LIMIT_EXCEEDED | 최대 학점(18) 초과 |
| 409 | SCHEDULE_CONFLICT | 시간표 충돌 |

```json
{
  "status": 409,
  "code": "COURSE_FULL",
  "message": "강좌 정원이 초과되었습니다."
}
```

---

## 6. 수강취소

### `DELETE /api/registrations`

**요청**:
```json
{
  "studentId": 1,
  "courseId": 1
}
```

**응답 204**: 본문 없음

**에러 응답**:
| 상태 코드 | code | 설명 |
|-----------|------|------|
| 404 | NOT_FOUND | 학생, 강좌, 또는 수강신청 내역을 찾을 수 없음 |

---

## 7. 시간표 조회

### `GET /api/registrations/timetable/{studentId}`

**경로 변수**:
| 이름 | 타입 | 설명 |
|------|------|------|
| studentId | long | 학생 ID |

**응답 200**:
```json
{
  "studentId": 1,
  "studentName": "김민준",
  "totalCredits": 9,
  "registrations": [
    {
      "registrationId": 1,
      "studentId": 1,
      "studentName": "김민준",
      "courseId": 1,
      "courseName": "프로그래밍기초",
      "courseCode": "CSE010-01",
      "credit": 3,
      "registeredAt": "2026-02-24T17:00:00.000000"
    }
  ]
}
```

**에러 응답**:
| 상태 코드 | code | 설명 |
|-----------|------|------|
| 404 | NOT_FOUND | 학생을 찾을 수 없음 |
