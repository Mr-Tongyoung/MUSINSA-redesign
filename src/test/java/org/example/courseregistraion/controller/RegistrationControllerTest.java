package org.example.courseregistraion.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RegistrationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void register_success() throws Exception {
        mockMvc.perform(post("/api/registrations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId": 1, "courseId": 1}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.registrationId").isNumber())
                .andExpect(jsonPath("$.studentName").isString())
                .andExpect(jsonPath("$.courseName").isString());
    }

    @Test
    void register_duplicateRegistration_returns409() throws Exception {
        // First registration
        mockMvc.perform(post("/api/registrations")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"studentId": 2, "courseId": 1}
                        """));

        // Duplicate
        mockMvc.perform(post("/api/registrations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId": 2, "courseId": 1}
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("DUPLICATE_REGISTRATION"));
    }

    @Test
    void register_studentNotFound_returns404() throws Exception {
        mockMvc.perform(post("/api/registrations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId": 999999, "courseId": 1}
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void register_courseNotFound_returns404() throws Exception {
        mockMvc.perform(post("/api/registrations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId": 1, "courseId": 999999}
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void cancel_success() throws Exception {
        // Register first
        mockMvc.perform(post("/api/registrations")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"studentId": 3, "courseId": 1}
                        """));

        // Cancel
        mockMvc.perform(delete("/api/registrations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId": 3, "courseId": 1}
                                """))
                .andExpect(status().isNoContent());
    }

    @Test
    void cancel_notRegistered_returns404() throws Exception {
        mockMvc.perform(delete("/api/registrations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId": 5, "courseId": 5}
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void getTimetable_success() throws Exception {
        // Register a course first
        mockMvc.perform(post("/api/registrations")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"studentId": 4, "courseId": 1}
                        """));

        mockMvc.perform(get("/api/registrations/timetable/4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value(4))
                .andExpect(jsonPath("$.studentName").isString())
                .andExpect(jsonPath("$.totalCredits").isNumber())
                .andExpect(jsonPath("$.registrations").isArray());
    }

    @Test
    void getTimetable_studentNotFound_returns404() throws Exception {
        mockMvc.perform(get("/api/registrations/timetable/999999"))
                .andExpect(status().isNotFound());
    }
}
