package org.example.courseregistraion.repository;

import jakarta.persistence.LockModeType;
import org.example.courseregistraion.domain.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM Course c WHERE c.id = :id")
    Optional<Course> findByIdWithLock(@Param("id") Long id);

    @Query("SELECT c FROM Course c JOIN FETCH c.department JOIN FETCH c.professor WHERE c.department.id = :departmentId")
    Page<Course> findByDepartmentId(@Param("departmentId") Long departmentId, Pageable pageable);

    @Query("SELECT c FROM Course c JOIN FETCH c.department JOIN FETCH c.professor")
    Page<Course> findAllWithDetails(Pageable pageable);
}
