package org.example.courseregistraion.service;

import lombok.RequiredArgsConstructor;
import org.example.courseregistraion.domain.Course;
import org.example.courseregistraion.domain.Registration;
import org.example.courseregistraion.domain.Student;
import org.example.courseregistraion.dto.RegistrationResponse;
import org.example.courseregistraion.dto.TimetableResponse;
import org.example.courseregistraion.exception.BusinessException;
import org.example.courseregistraion.repository.CourseRepository;
import org.example.courseregistraion.repository.RegistrationRepository;
import org.example.courseregistraion.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private static final int MAX_CREDITS = 18;

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final RegistrationRepository registrationRepository;

    @Transactional
    public RegistrationResponse register(Long studentId, Long courseId) {
        // 1. 학생 존재 확인
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> BusinessException.notFound("학생을 찾을 수 없습니다. ID: " + studentId));

        // 2. 비관적 락으로 강좌 조회
        Course course = courseRepository.findByIdWithLock(courseId)
                .orElseThrow(() -> BusinessException.notFound("강좌를 찾을 수 없습니다. ID: " + courseId));

        // 3. 중복 신청 검사
        if (registrationRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw BusinessException.conflict("DUPLICATE_REGISTRATION", "이미 수강신청한 강좌입니다.");
        }

        // 4. 정원 초과 검사
        if (course.isFull()) {
            throw BusinessException.conflict("COURSE_FULL", "강좌 정원이 초과되었습니다.");
        }

        // 5. 학점 제한 검사
        int currentCredits = registrationRepository.sumCreditsByStudentId(studentId);
        if (currentCredits + course.getCredit() > MAX_CREDITS) {
            throw BusinessException.conflict("CREDIT_LIMIT_EXCEEDED",
                    "최대 학점(%d)을 초과합니다. 현재: %d학점, 신청: %d학점".formatted(MAX_CREDITS, currentCredits, course.getCredit()));
        }

        // 6. 시간 충돌 검사
        List<Registration> existingRegistrations = registrationRepository.findByStudentIdWithCourseDetails(studentId);
        for (Registration existing : existingRegistrations) {
            if (course.hasScheduleConflictWith(existing.getCourse())) {
                throw BusinessException.conflict("SCHEDULE_CONFLICT",
                        "'%s' 강좌와 시간이 충돌합니다.".formatted(existing.getCourse().getName()));
            }
        }

        // 7. 등록 + enrolledCount++
        course.incrementEnrolledCount();
        Registration registration = new Registration(student, course);
        registrationRepository.save(registration);

        return RegistrationResponse.from(registration);
    }

    @Transactional
    public void cancel(Long studentId, Long courseId) {
        // 학생 존재 확인
        studentRepository.findById(studentId)
                .orElseThrow(() -> BusinessException.notFound("학생을 찾을 수 없습니다. ID: " + studentId));

        // 비관적 락으로 강좌 조회
        Course course = courseRepository.findByIdWithLock(courseId)
                .orElseThrow(() -> BusinessException.notFound("강좌를 찾을 수 없습니다. ID: " + courseId));

        // 등록 존재 확인
        Registration registration = registrationRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() -> BusinessException.notFound("수강신청 내역을 찾을 수 없습니다."));

        // 삭제 + enrolledCount--
        course.decrementEnrolledCount();
        registrationRepository.delete(registration);
    }

    @Transactional(readOnly = true)
    public TimetableResponse getTimetable(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> BusinessException.notFound("학생을 찾을 수 없습니다. ID: " + studentId));

        List<Registration> registrations = registrationRepository.findByStudentIdWithCourseDetails(studentId);
        int totalCredits = registrations.stream()
                .mapToInt(r -> r.getCourse().getCredit())
                .sum();

        List<RegistrationResponse> responses = registrations.stream()
                .map(RegistrationResponse::from)
                .toList();

        return new TimetableResponse(student.getId(), student.getName(), totalCredits, responses);
    }
}
