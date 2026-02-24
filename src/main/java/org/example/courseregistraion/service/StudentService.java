package org.example.courseregistraion.service;

import lombok.RequiredArgsConstructor;
import org.example.courseregistraion.domain.Student;
import org.example.courseregistraion.dto.StudentResponse;
import org.example.courseregistraion.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository studentRepository;

    public Page<StudentResponse> getStudents(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(StudentResponse::from);
    }
}
