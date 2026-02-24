package org.example.courseregistraion.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseregistraion.dto.RegistrationRequest;
import org.example.courseregistraion.dto.RegistrationResponse;
import org.example.courseregistraion.dto.TimetableResponse;
import org.example.courseregistraion.service.RegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/registrations")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping
    public ResponseEntity<RegistrationResponse> register(@RequestBody RegistrationRequest request) {
        RegistrationResponse response = registrationService.register(request.studentId(), request.courseId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping
    public ResponseEntity<Void> cancel(@RequestBody RegistrationRequest request) {
        registrationService.cancel(request.studentId(), request.courseId());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/timetable/{studentId}")
    public ResponseEntity<TimetableResponse> getTimetable(@PathVariable Long studentId) {
        return ResponseEntity.ok(registrationService.getTimetable(studentId));
    }
}
