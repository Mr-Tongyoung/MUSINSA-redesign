package org.example.courseregistraion.repository;

import org.example.courseregistraion.domain.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
