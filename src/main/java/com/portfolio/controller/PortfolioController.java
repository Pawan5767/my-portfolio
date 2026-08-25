package com.portfolio.controller;

import com.portfolio.model.ContactMessage;
import com.portfolio.model.ProfileInfo;
import com.portfolio.model.Project;
import com.portfolio.service.ContactService;
import com.portfolio.service.ProfileService;
import com.portfolio.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Unified Controller for Pawan Kumar's Developer Portfolio.
 * Handles view rendering and all portfolio API / download endpoints.
 */
@Controller
public class PortfolioController {

    private final ProfileService profileService;
    private final ProjectService projectService;
    private final ContactService contactService;

    public PortfolioController(ProfileService profileService,
                               ProjectService projectService,
                               ContactService contactService) {
        this.profileService = profileService;
        this.projectService = projectService;
        this.contactService = contactService;
    }

    // ==========================================
    // 1. MAIN PORTFOLIO VIEW (HTML TEMPLATE)
    // ==========================================
    @GetMapping("/pawan")
    public String index(Model model) {
        model.addAttribute("profile", profileService.getProfileInfo());
        model.addAttribute("skillCategories", profileService.getSkillCategories());
        model.addAttribute("experiences", profileService.getExperiences());
        model.addAttribute("projects", projectService.getAllProjects());
        model.addAttribute("categories", projectService.getCategories());
        model.addAttribute("stats", profileService.getProfileInfo().getStats());
        return "index";
    }

    // ==========================================
    // 2. CONTACT FORM SUBMISSION ENDPOINT
    // ==========================================
    @PostMapping("/api/contact")
    @ResponseBody
    public ResponseEntity<?> submitContact(@Valid @RequestBody ContactMessage message, BindingResult bindingResult) {
        Map<String, Object> response = new HashMap<>();

        if (bindingResult.hasErrors()) {
            Map<String, String> fieldErrors = new HashMap<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                fieldErrors.put(error.getField(), error.getDefaultMessage());
            }
            response.put("success", false);
            response.put("message", "Validation failed. Please correct the highlighted fields.");
            response.put("errors", fieldErrors);
            return ResponseEntity.badRequest().body(response);
        }

        boolean saved = contactService.saveMessage(message);
        if (saved) {
            response.put("success", true);
            response.put("message", "Thank you, " + message.getName() + "! Your message has been received. Pawan will get back to you soon.");
            response.put("timestamp", message.getTimestamp());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } else {
            response.put("success", false);
            response.put("message", "Could not process message. Please try again.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    // ==========================================
    // 3. PROJECT DATA ENDPOINTS
    // ==========================================
    @GetMapping("/api/projects")
    @ResponseBody
    public ResponseEntity<List<Project>> getProjects(@RequestParam(required = false) String search) {
        if (search != null && !search.trim().isEmpty()) {
            return ResponseEntity.ok(projectService.searchProjects(search));
        }
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/api/projects/{id}")
    @ResponseBody
    public ResponseEntity<Project> getProjectById(@PathVariable String id) {
        Optional<Project> project = projectService.getProjectById(id);
        return project.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ==========================================
    // 4. PROFILE & METRICS ENDPOINT
    // ==========================================
    @GetMapping("/api/profile")
    @ResponseBody
    public ResponseEntity<ProfileInfo> getProfile() {
        return ResponseEntity.ok(profileService.getProfileInfo());
    }

    // ==========================================
    // 5. RESUME ENDPOINTS
    // ==========================================
    @GetMapping("/api/resume")
    public RedirectView viewResumeOnline() {
        return new RedirectView("https://drive.google.com/file/d/1lcZLe0_8gqROrPq0-M18_m9KW8E4WSOF/view?usp=sharing");
    }

    @GetMapping("/api/resume/download")
    @ResponseBody
    public ResponseEntity<Resource> downloadResume() {
        String resumeContent = """
                ================================================================================
                                                 PAWAN KUMAR
                   Java Full-Stack Developer | Software Developer | Computer Science Engineer
                         pawankuamr.cse23@gmail.com | https://github.com/Pawan5767
                   LinkedIn: https://www.linkedin.com/in/pawan-kumar-03a18028a
                   Resume: https://drive.google.com/file/d/1lcZLe0_8gqROrPq0-M18_m9KW8E4WSOF/view?usp=sharing
                ================================================================================

                [CAREER OBJECTIVE]
                To start my career as a Software Developer / Java Full-Stack Developer, where I can
                apply my technical knowledge to real-world projects, contribute to a professional
                development team, learn new technologies, and continuously improve my software
                engineering skills.

                [EDUCATION]
                Bachelor of Technology (B.Tech) - Computer Science & Engineering
                Krishna Institute of Technology

                [TECHNICAL SKILLS]
                - Programming Languages: Java, C++, JavaScript, HTML, CSS
                - Backend Development: Java, Spring Boot, REST APIs, Maven, Thymeleaf
                - Frontend Development: HTML5, CSS3, JavaScript, Bootstrap, Responsive Web Design
                - Database: MySQL, SQL, DBMS
                - Development Tools: IntelliJ IDEA, VS Code, Git, GitHub, Postman, Maven, Ollama
                - Core Computer Science: Data Structures & Algorithms, Object-Oriented Programming (OOP),
                  Database Management Systems (DBMS), Operating Systems, Computer Networks, Software Engineering

                [PROJECT EXPERIENCE]
                * Full-Stack Developer / Project Developer | AI-Based Interview System
                  Technologies: Java | Spring Boot | HTML | CSS | JavaScript | Bootstrap | SQL | REST API | Ollama | Mistral
                  - Designed and developed responsive frontend pages using HTML, CSS, JavaScript, and Bootstrap.
                  - Implemented backend functionality and REST APIs using Java and Spring Boot.
                  - Implemented resume processing and dynamic interview question generation.
                  - Integrated local AI using Ollama and Mistral for automated real-time answer evaluation.
                  - Implemented voice interview functionality with Speech-to-Text and Text-to-Speech.
                  - Developed answer scoring, feedback generation, interview timer, and result summaries.

                [CAREER INTERESTS]
                - Java Development | Full-Stack Development | Software Development
                - Backend Development | Spring Boot Development | Web Application Development
                ================================================================================
                """;

        ByteArrayResource resource = new ByteArrayResource(resumeContent.getBytes(StandardCharsets.UTF_8));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"Pawan_Kumar_Resume.txt\"")
                .contentType(MediaType.TEXT_PLAIN)
                .contentLength(resource.contentLength())
                .body(resource);
    }
}
