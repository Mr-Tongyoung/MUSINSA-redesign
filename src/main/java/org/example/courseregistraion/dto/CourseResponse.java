package org.example.courseregistraion.dto;

import org.example.courseregistraion.domain.Course;
import org.example.courseregistraion.domain.Schedule;

import java.util.List;

public record CourseResponse(
        Long id,
        String name,
        String courseCode,
        int credit,
        int capacity,
        int enrolledCount,
        int remainingSeats,
        int section,
        String departmentName,
        String professorName,
        List<ScheduleResponse> schedules
) {
    public static CourseResponse from(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getName(),
                course.getCourseCode(),
                course.getCredit(),
                course.getCapacity(),
                course.getEnrolledCount(),
                course.getCapacity() - course.getEnrolledCount(),
                course.getSection(),
                course.getDepartment().getName(),
                course.getProfessor().getName(),
                course.getSchedules().stream().map(ScheduleResponse::from).toList()
        );
    }

    public record ScheduleResponse(String dayOfWeek, String startTime, String endTime) {
        public static ScheduleResponse from(Schedule schedule) {
            return new ScheduleResponse(
                    schedule.getDayOfWeek().getKorean(),
                    schedule.getStartTime().toString(),
                    schedule.getEndTime().toString()
            );
        }
    }
}
