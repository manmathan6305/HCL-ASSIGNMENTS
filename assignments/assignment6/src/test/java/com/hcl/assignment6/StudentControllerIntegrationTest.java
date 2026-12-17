package com.hcl.assignment6;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcl.assignment6.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void listsSeededStudentsAndFiltersByDepartment() throws Exception {
        mockMvc.perform(get("/api/v1/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))));

        mockMvc.perform(get("/api/v1/students").param("department", "CSE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].department").value("CSE"));
    }

    @Test
    void createsUpdatesPatchesAndDeletesStudentLifecycle() throws Exception {
        String createJson = """
                {
                  "rollCode": "S201",
                  "fullName": "Priya Kulkarni",
                  "email": "priya.kulkarni@hcluniv.edu",
                  "department": "IT",
                  "marks": 84,
                  "gpa": 8.40
                }
                """;

        MvcResult createResult = mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/api/v1/students/")))
                .andExpect(jsonPath("$.rollCode").value("S201"))
                .andExpect(jsonPath("$.grade").value("A"))
                .andReturn();

        JsonNode createdNode = objectMapper.readTree(createResult.getResponse().getContentAsString());
        long createdId = createdNode.get("id").asLong();

        // GET by ID
        mockMvc.perform(get("/api/v1/students/{id}", createdId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Priya Kulkarni"));

        // PUT full replacement
        String putJson = """
                {
                  "rollCode": "S201",
                  "fullName": "Priya K. Deshmukh",
                  "email": "priya.d@hcluniv.edu",
                  "department": "CSE",
                  "marks": 78,
                  "gpa": 7.80
                }
                """;

        mockMvc.perform(put("/api/v1/students/{id}", createdId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(putJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Priya K. Deshmukh"))
                .andExpect(jsonPath("$.department").value("CSE"))
                .andExpect(jsonPath("$.grade").value("B"));

        // PATCH partial update (marks and gpa only)
        String patchJson = """
                {
                  "marks": 93,
                  "gpa": 9.30
                }
                """;

        mockMvc.perform(patch("/api/v1/students/{id}", createdId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(patchJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Priya K. Deshmukh"))
                .andExpect(jsonPath("$.marks").value(93))
                .andExpect(jsonPath("$.grade").value("A+"));

        // DELETE and confirm 404 afterwards
        mockMvc.perform(delete("/api/v1/students/{id}", createdId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/students/{id}", createdId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"));
    }

    @Test
    void rejectsInvalidInputWithStructuredControllerAdviceResponse() throws Exception {
        String invalidJson = """
                {
                  "rollCode": "BAD",
                  "fullName": "",
                  "email": "not-an-email",
                  "department": "IT",
                  "marks": 150,
                  "gpa": 12.50
                }
                """;

        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.fieldErrors.rollCode").exists())
                .andExpect(jsonPath("$.fieldErrors.fullName").exists())
                .andExpect(jsonPath("$.fieldErrors.email").exists())
                .andExpect(jsonPath("$.fieldErrors.marks").exists())
                .andExpect(jsonPath("$.fieldErrors.gpa").exists());
    }

    @Test
    void rejectsDuplicateRollCodeWithConflict() throws Exception {
        String duplicateJson = """
                {
                  "rollCode": "S101",
                  "fullName": "Duplicate Student",
                  "email": "unique.student@hcluniv.edu",
                  "department": "CSE",
                  "marks": 75,
                  "gpa": 7.50
                }
                """;

        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(duplicateJson))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.message", containsString("S101")));
    }

    @Test
    void exposesOpenApiSpecForAllEndpoints() throws Exception {
        MvcResult result = mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.openapi").exists())
                .andExpect(jsonPath("$.info.title").value("Student Management REST API"))
                .andExpect(jsonPath("$.paths['/api/v1/students']").exists())
                .andExpect(jsonPath("$.paths['/api/v1/students/{id}']").exists())
                .andReturn();

        String specJson = result.getResponse().getContentAsString();
        assertTrue(specJson.contains("\"patch\""));
        assertTrue(specJson.contains("\"StudentResponse\""));
        assertTrue(studentRepository.count() >= 5);
    }
}
