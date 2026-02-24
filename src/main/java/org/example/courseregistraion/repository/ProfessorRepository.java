package org.example.courseregistraion.repository;

import org.example.courseregistraion.domain.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}
