package org.example.courseregistraion.repository;

import org.example.courseregistraion.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
