package com.portfolio;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.model.ContactMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PortfolioApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void testIndexPageLoads() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("profile"))
                .andExpect(model().attributeExists("skillCategories"))
                .andExpect(model().attributeExists("projects"))
                .andExpect(model().attributeExists("experiences"))
                .andExpect(content().string(containsString("Pawan Kumar")))
                .andExpect(content().string(containsString("AI-Based Interview System")));
    }

    @Test
    void testGetProjectsApi() throws Exception {
        mockMvc.perform(get("/api/projects"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value("ai-interview-system"))
                .andExpect(jsonPath("$[0].title").value("AI-Based Interview System"));
    }

    @Test
    void testGetProjectById() throws Exception {
        mockMvc.perform(get("/api/projects/ai-interview-system"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("ai-interview-system"))
                .andExpect(jsonPath("$.title").value("AI-Based Interview System"));
    }

    @Test
    void testContactSubmissionSuccess() throws Exception {
        ContactMessage message = new ContactMessage(
                "Alex Hunter",
                "alex.hunter@techcompany.com",
                "Software Engineer Opportunity",
                "Hi Pawan, we reviewed your AI-Based Interview System and would like to invite you for an interview."
        );

        mockMvc.perform(post("/api/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(message)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    void testContactSubmissionValidationError() throws Exception {
        ContactMessage invalidMessage = new ContactMessage(
                "",
                "invalid-email",
                "",
                "short"
        );

        mockMvc.perform(post("/api/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidMessage)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errors").exists());
    }

    @Test
    void testResumeDownloadEndpoint() throws Exception {
        mockMvc.perform(get("/api/resume/download"))
                .andExpect(status().isOk())
                .andExpect(header().exists("Content-Disposition"))
                .andExpect(content().contentType(MediaType.TEXT_PLAIN))
                .andExpect(content().string(containsString("PAWAN KUMAR")));
    }
}
