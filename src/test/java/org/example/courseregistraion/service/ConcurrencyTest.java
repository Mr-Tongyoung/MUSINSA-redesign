package org.example.courseregistraion.service;

import org.example.courseregistraion.domain.Course;
import org.example.courseregistraion.repository.CourseRepository;
import org.example.courseregistraion.repository.RegistrationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ConcurrencyTest {

    @Autowired
    private RegistrationService registrationService;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void concurrentRegistration_capacity1_exactlyOneSucceeds() throws InterruptedException {
        // Given: 강좌 ID 10의 정원을 1, enrolledCount를 0으로 설정
        Long testCourseId = 10L;
        jdbcTemplate.update("UPDATE courses SET capacity = 1, enrolled_count = 0 WHERE id = ?", testCourseId);

        int threadCount = 100;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch readyLatch = new CountDownLatch(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1);
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failCount = new AtomicInteger(0);

        // When: 100명의 학생이 동시에 신청
        for (int i = 0; i < threadCount; i++) {
            long studentId = 100 + i; // 학생 ID 100~199
            executor.submit(() -> {
                readyLatch.countDown();
                try {
                    startLatch.await();
                    registrationService.register(studentId, testCourseId);
                    successCount.incrementAndGet();
                } catch (Exception e) {
                    failCount.incrementAndGet();
                }
            });
        }

        readyLatch.await();
        startLatch.countDown(); // 동시 시작!
        executor.shutdown();
        executor.awaitTermination(30, TimeUnit.SECONDS);

        // Then: 정확히 1명만 성공
        assertThat(successCount.get()).isEqualTo(1);
        assertThat(failCount.get()).isEqualTo(threadCount - 1);

        // DB 상태 검증
        Course updatedCourse = courseRepository.findById(testCourseId).orElseThrow();
        assertThat(updatedCourse.getEnrolledCount()).isEqualTo(1);
        assertThat(updatedCourse.isFull()).isTrue();

        // 등록 레코드도 정확히 1개
        long registrationCount = registrationRepository.findAll().stream()
                .filter(r -> r.getCourse().getId().equals(testCourseId))
                .count();
        assertThat(registrationCount).isEqualTo(1);
    }

    @Test
    void concurrentRegistration_capacity30_exactly30Succeed() throws InterruptedException {
        // Given: 강좌 ID 20의 정원을 30, enrolledCount를 0으로 설정
        Long testCourseId = 20L;
        jdbcTemplate.update("UPDATE courses SET capacity = 30, enrolled_count = 0 WHERE id = ?", testCourseId);

        int threadCount = 100;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch readyLatch = new CountDownLatch(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1);
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failCount = new AtomicInteger(0);

        // When: 100명 동시 신청
        for (int i = 0; i < threadCount; i++) {
            long studentId = 500 + i; // 학생 ID 500~599
            executor.submit(() -> {
                readyLatch.countDown();
                try {
                    startLatch.await();
                    registrationService.register(studentId, testCourseId);
                    successCount.incrementAndGet();
                } catch (Exception e) {
                    failCount.incrementAndGet();
                }
            });
        }

        readyLatch.await();
        startLatch.countDown();
        executor.shutdown();
        executor.awaitTermination(30, TimeUnit.SECONDS);

        // Then: 정확히 30명 성공
        assertThat(successCount.get()).isEqualTo(30);
        assertThat(failCount.get()).isEqualTo(70);

        // DB 상태 검증
        Course updatedCourse = courseRepository.findById(testCourseId).orElseThrow();
        assertThat(updatedCourse.getEnrolledCount()).isEqualTo(30);
        assertThat(updatedCourse.isFull()).isTrue();
    }
}
