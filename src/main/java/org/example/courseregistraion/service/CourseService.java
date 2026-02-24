package org.example.courseregistraion.service;

import lombok.RequiredArgsConstructor;
import org.example.courseregistraion.dto.CourseResponse;
import org.example.courseregistraion.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseService {

    private final CourseRepository courseRepository;

    public Page<CourseResponse> getCourses(Long departmentId, Pageable pageable) {
        if (departmentId != null) {
            return courseRepository.findByDepartmentId(departmentId, pageable)
                    .map(CourseResponse::from);
        }
        return courseRepository.findAllWithDetails(pageable)
                .map(CourseResponse::from);
    }
}
