package org.example.courseregistraion.dto;

import org.example.courseregistraion.domain.Registration;

import java.time.LocalDateTime;

public record RegistrationResponse(
        Long registrationId,
        Long studentId,
        String studentName,
        Long courseId,
        String courseName,
        String courseCode,
        int credit,
        LocalDateTime registeredAt
) {
    public static RegistrationResponse from(Registration registration) {
        return new RegistrationResponse(
                registration.getId(),
                registration.getStudent().getId(),
                registration.getStudent().getName(),
                registration.getCourse().getId(),
                registration.getCourse().getName(),
                registration.getCourse().getCourseCode(),
                registration.getCourse().getCredit(),
                registration.getRegisteredAt()
        );
    }
}
