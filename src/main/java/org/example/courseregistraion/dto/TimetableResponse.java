package org.example.courseregistraion.dto;

import java.util.List;

public record TimetableResponse(
        Long studentId,
        String studentName,
        int totalCredits,
        List<RegistrationResponse> registrations
) {
}
