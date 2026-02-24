package org.example.courseregistraion.dto;

import org.example.courseregistraion.domain.Student;

public record StudentResponse(
        Long id,
        String name,
        String studentNumber,
        String departmentName,
        int grade
) {
    public static StudentResponse from(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getStudentNumber(),
                student.getDepartment().getName(),
                student.getGrade()
        );
    }
}
