package org.example.courseregistraion.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String courseCode;

    @Column(nullable = false)
    private int credit;

    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false)
    private int enrolledCount;

    @Column(nullable = false)
    private int section;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professor_id", nullable = false)
    private Professor professor;

    @ElementCollection
    @CollectionTable(name = "course_schedules", joinColumns = @JoinColumn(name = "course_id"))
    private List<Schedule> schedules = new ArrayList<>();

    public Course(String name, String courseCode, int credit, int capacity, int section,
                  Department department, Professor professor, List<Schedule> schedules) {
        this.name = name;
        this.courseCode = courseCode;
        this.credit = credit;
        this.capacity = capacity;
        this.enrolledCount = 0;
        this.section = section;
        this.department = department;
        this.professor = professor;
        this.schedules = schedules;
    }

    public boolean isFull() {
        return enrolledCount >= capacity;
    }

    public void incrementEnrolledCount() {
        if (isFull()) {
            throw new IllegalStateException("강좌 정원이 초과되었습니다.");
        }
        this.enrolledCount++;
    }

    public void decrementEnrolledCount() {
        if (this.enrolledCount <= 0) {
            throw new IllegalStateException("수강 인원이 0명입니다.");
        }
        this.enrolledCount--;
    }

    public boolean hasScheduleConflictWith(Course other) {
        for (Schedule s1 : this.schedules) {
            for (Schedule s2 : other.getSchedules()) {
                if (s1.conflictsWith(s2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
