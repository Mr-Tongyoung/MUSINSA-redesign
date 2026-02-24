package org.example.courseregistraion.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CourseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getCourses_returnsPagedResults() throws Exception {
        mockMvc.perform(get("/api/courses").param("page", "0").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content.length()").value(5))
                .andExpect(jsonPath("$.content[0].name").isString())
                .andExpect(jsonPath("$.content[0].courseCode").isString())
                .andExpect(jsonPath("$.content[0].credit").isNumber())
                .andExpect(jsonPath("$.content[0].capacity").isNumber())
                .andExpect(jsonPath("$.content[0].departmentName").isString())
                .andExpect(jsonPath("$.content[0].professorName").isString());
    }

    @Test
    void getCourses_filterByDepartment() throws Exception {
        mockMvc.perform(get("/api/courses").param("departmentId", "1").param("size", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].departmentName").value("컴퓨터공학과"));
    }
}
