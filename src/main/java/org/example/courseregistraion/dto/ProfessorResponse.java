package org.example.courseregistraion.dto;

import org.example.courseregistraion.domain.Professor;

public record ProfessorResponse(
        Long id,
        String name,
        String departmentName
) {
    public static ProfessorResponse from(Professor professor) {
        return new ProfessorResponse(
                professor.getId(),
                professor.getName(),
                professor.getDepartment().getName()
        );
    }
}
