package org.example.courseregistraion.repository;

import org.example.courseregistraion.domain.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    Optional<Registration> findByStudentIdAndCourseId(Long studentId, Long courseId);

    @Query("SELECT r FROM Registration r JOIN FETCH r.course c JOIN FETCH c.department JOIN FETCH c.professor WHERE r.student.id = :studentId")
    List<Registration> findByStudentIdWithCourseDetails(@Param("studentId") Long studentId);

    @Query("SELECT COALESCE(SUM(r.course.credit), 0) FROM Registration r WHERE r.student.id = :studentId")
    int sumCreditsByStudentId(@Param("studentId") Long studentId);
}
