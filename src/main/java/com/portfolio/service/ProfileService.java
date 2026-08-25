package com.portfolio.service;

import com.portfolio.model.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProfileService {

    private final ProfileInfo profileInfo = new ProfileInfo();
    private final List<SkillCategory> skillCategories = new ArrayList<>();
    private final List<Experience> experiences = new ArrayList<>();

    public ProfileService() {
        initProfile();
        initSkills();
        initExperience();
    }

    private void initProfile() {
        profileInfo.setName("Pawan Kumar");
        profileInfo.setTitle("Java Full-Stack Developer | Software Developer");
        profileInfo.setHeadline("Aspiring Java Full-Stack Developer specializing in Spring Boot, REST APIs, Database Management, and Practical Web Applications.");
        profileInfo.setBio("I am a Computer Science student and aspiring Java Full-Stack Developer with a strong interest in software development and building practical web applications. I enjoy solving programming problems, developing user-friendly applications, and learning modern technologies. My technical interests include Java, Spring Boot, HTML, CSS, JavaScript, SQL, REST APIs, and Full-Stack Web Development. I have developed projects involving AI integration, voice-based applications, backend APIs, databases, and web technologies.");
        profileInfo.setEmail("pawankuamr.cse23@gmail.com");
        profileInfo.setLocation("India");
        profileInfo.setAvailability("Available for Software Developer & Java Full-Stack Roles");
        profileInfo.setGithubUsername("Pawan5767");
        profileInfo.setGithubUrl("https://github.com/Pawan5767");
        profileInfo.setLinkedinUrl("https://www.linkedin.com/in/pawan-kumar-03a18028a?utm_source=share_via&utm_content=profile&utm_medium=member_android");
        profileInfo.setResumeUrl("https://drive.google.com/file/d/1lcZLe0_8gqROrPq0-M18_m9KW8E4WSOF/view?usp=sharing");

        Map<String, String> stats = new LinkedHashMap<>();
        stats.put("primaryStack", "Java & Spring Boot");
        stats.put("project", "AI Interview System");
        stats.put("degree", "B.Tech CSE");
        stats.put("college", "Krishna Institute of Tech");
        profileInfo.setStats(stats);

        profileInfo.setCoreCompetencies(Arrays.asList(
                "Frontend Development",
                "Backend Development",
                "REST API Development",
                "Database Management",
                "AI Integration",
                "Voice-Based Applications",
                "Java Programming",
                "Application Deployment",
                "Debugging & Testing"
        ));

        // Requirement #3: Only AI-Based Interview System in featured repositories
        profileInfo.setPinnedRepos(Collections.singletonList(
                new GitHubRepo("AI-Based-Interview-System",
                        "AI-Based Interview System is an AI-powered web application to help students and job seekers practice technical and HR interviews with voice evaluation and resume analysis.",
                        "Java",
                        "#b07219",
                        18,
                        6,
                        "https://github.com/Pawan5767/AI-Based-Interview-System",
                        Arrays.asList("java", "spring-boot", "thymeleaf", "ollama", "mistral", "speech-to-text", "voice-interview", "mysql", "rest-api", "bootstrap"))
        ));
    }

    private void initSkills() {
        // Programming Languages
        List<SkillCategory.Skill> programmingLanguages = Arrays.asList(
                new SkillCategory.Skill("Java", 0, "", "", "fa-brands fa-java"),
                new SkillCategory.Skill("C++", 0, "", "", "fa-solid fa-code"),
                new SkillCategory.Skill("JavaScript", 0, "", "", "fa-brands fa-js"),
                new SkillCategory.Skill("HTML", 0, "", "", "fa-brands fa-html5"),
                new SkillCategory.Skill("CSS", 0, "", "", "fa-brands fa-css3-alt")
        );
        skillCategories.add(new SkillCategory("Programming Languages", "fa-solid fa-code", "Core programming and markup languages", programmingLanguages));

        // Backend Development
        List<SkillCategory.Skill> backendSkills = Arrays.asList(
                new SkillCategory.Skill("Java", 0, "", "", "fa-brands fa-java"),
                new SkillCategory.Skill("Spring Boot", 0, "", "", "fa-solid fa-leaf"),
                new SkillCategory.Skill("REST APIs", 0, "", "", "fa-solid fa-arrows-rotate"),
                new SkillCategory.Skill("Maven", 0, "", "", "fa-solid fa-box-open"),
                new SkillCategory.Skill("Thymeleaf", 0, "", "", "fa-solid fa-code")
        );
        skillCategories.add(new SkillCategory("Backend Development", "fa-solid fa-server", "Server-side architecture and web services", backendSkills));

        // Frontend Development
        List<SkillCategory.Skill> frontendSkills = Arrays.asList(
                new SkillCategory.Skill("HTML5", 0, "", "", "fa-brands fa-html5"),
                new SkillCategory.Skill("CSS3", 0, "", "", "fa-brands fa-css3-alt"),
                new SkillCategory.Skill("JavaScript", 0, "", "", "fa-brands fa-js"),
                new SkillCategory.Skill("Bootstrap", 0, "", "", "fa-brands fa-bootstrap"),
                new SkillCategory.Skill("Responsive Web Design", 0, "", "", "fa-solid fa-mobile-screen")
        );
        skillCategories.add(new SkillCategory("Frontend Development", "fa-solid fa-palette", "User interfaces and responsive layouts", frontendSkills));

        // Database
        List<SkillCategory.Skill> dbSkills = Arrays.asList(
                new SkillCategory.Skill("MySQL", 0, "", "", "fa-solid fa-database"),
                new SkillCategory.Skill("SQL", 0, "", "", "fa-solid fa-table"),
                new SkillCategory.Skill("DBMS", 0, "", "", "fa-solid fa-hard-drive")
        );
        skillCategories.add(new SkillCategory("Database", "fa-solid fa-database", "Data storage and relational database management", dbSkills));

        // Development Tools
        List<SkillCategory.Skill> toolSkills = Arrays.asList(
                new SkillCategory.Skill("IntelliJ IDEA", 0, "", "", "fa-solid fa-laptop-code"),
                new SkillCategory.Skill("VS Code", 0, "", "", "fa-solid fa-code"),
                new SkillCategory.Skill("Git", 0, "", "", "fa-brands fa-git-alt"),
                new SkillCategory.Skill("GitHub", 0, "", "", "fa-brands fa-github"),
                new SkillCategory.Skill("Postman", 0, "", "", "fa-solid fa-rocket"),
                new SkillCategory.Skill("Maven", 0, "", "", "fa-solid fa-box-open"),
                new SkillCategory.Skill("Ollama", 0, "", "", "fa-solid fa-robot")
        );
        skillCategories.add(new SkillCategory("Development Tools", "fa-solid fa-screwdriver-wrench", "IDE, version control, API testing, and AI tools", toolSkills));

        // Core Computer Science
        List<SkillCategory.Skill> coreSkills = Arrays.asList(
                new SkillCategory.Skill("Data Structures & Algorithms", 0, "", "", "fa-solid fa-network-wired"),
                new SkillCategory.Skill("Object-Oriented Programming", 0, "", "", "fa-solid fa-cubes"),
                new SkillCategory.Skill("Database Management Systems", 0, "", "", "fa-solid fa-database"),
                new SkillCategory.Skill("Operating Systems", 0, "", "", "fa-solid fa-microchip"),
                new SkillCategory.Skill("Computer Networks", 0, "", "", "fa-solid fa-globe"),
                new SkillCategory.Skill("Software Engineering", 0, "", "", "fa-solid fa-diagram-project"),
                new SkillCategory.Skill("Web Technologies", 0, "", "", "fa-solid fa-window-maximize")
        );
        skillCategories.add(new SkillCategory("Core Computer Science", "fa-solid fa-brain", "Fundamental CS principles and software engineering", coreSkills));
    }

    private void initExperience() {
        // Requirement #4: Only one field remains: Full-Stack Developer / Project Developer AI-Based Interview System Project
        experiences.add(new Experience(
                "Full-Stack Developer / Project Developer",
                "AI-Based Interview System Project",
                "https://github.com/Pawan5767/AI-Based-Interview-System",
                "Project / Practical Experience",
                "India",
                "Project",
                "Full-Stack development and end-to-end implementation of the AI-Based Interview System web application.",
                Arrays.asList(
                        "Designed the application interface and developed responsive frontend pages using HTML, CSS, JavaScript, and Bootstrap.",
                        "Implemented backend functionality and created REST API endpoints using Java and Spring Boot.",
                        "Implemented resume processing and developed dynamic interview question generation based on candidate skills.",
                        "Integrated local AI using Ollama and Mistral for automated real-time answer evaluation, scoring, and feedback generation.",
                        "Implemented voice-based interview functionality with Speech-to-Text (STT) and Text-to-Speech (TTS).",
                        "Implemented interview navigation (Skip Question, Next Question, End Interview), interview timer, and final result summary.",
                        "Tested and debugged the application, fixed backend/frontend errors, and worked on deployment and documentation."
                ),
                Arrays.asList("Java", "Spring Boot", "HTML", "CSS", "JavaScript", "Bootstrap", "SQL", "REST API", "Ollama", "Mistral"),
                true
        ));
    }

    public ProfileInfo getProfileInfo() {
        return profileInfo;
    }

    public List<SkillCategory> getSkillCategories() {
        return new ArrayList<>(skillCategories);
    }

    public List<Experience> getExperiences() {
        return new ArrayList<>(experiences);
    }
}
