package org.example.courseregistraion.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseregistraion.dto.ProfessorResponse;
import org.example.courseregistraion.service.ProfessorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/professors")
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorService professorService;

    @GetMapping
    public ResponseEntity<Page<ProfessorResponse>> getProfessors(
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(professorService.getProfessors(pageable));
    }
}
