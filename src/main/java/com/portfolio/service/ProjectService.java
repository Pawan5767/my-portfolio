package com.portfolio.service;

import com.portfolio.model.Project;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProjectService {

    private final List<Project> projects = new ArrayList<>();

    public ProjectService() {
        initProjects();
    }

    private void initProjects() {
        projects.add(new Project(
                "ai-interview-system",
                "AI-Based Interview System",
                "AI-Powered Voice & Resume-Driven Technical and HR Mock Interview Platform",
                "An AI-powered web application designed to help students and job seekers practice technical and HR interviews. The application allows users to upload their resume, automatically analyzes candidate skills and projects to generate custom questions, conducts interviews through a voice-based interface (Speech-to-Text & Text-to-Speech), and provides AI-driven answer scoring and feedback using local AI models (Ollama + Mistral).",
                "AI & Full Stack",
                Arrays.asList("Java", "Spring Boot", "Thymeleaf", "Ollama", "Mistral AI", "MySQL", "REST APIs", "JavaScript", "HTML", "CSS", "Bootstrap", "Maven"),
                "https://github.com/Pawan5767/AI-Based-Interview-System",
                "https://github.com/Pawan5767/AI-Based-Interview-System",
                "fa-robot",
                "linear-gradient(135deg, #6366f1 0%, #a855f7 100%)",
                true,
                Arrays.asList(
                        "Resume upload and resume-based question generation",
                        "Dynamic interview questions (Technical questions & HR questions)",
                        "Voice-based interview with Speech-to-Text and Text-to-Speech",
                        "AI answer evaluation, scoring, and feedback generation",
                        "Interview navigation (Skip Question, Next Question, End Interview) with timer and final result"
                ),
                "Designed and developed frontend pages using HTML, CSS, JavaScript, and Bootstrap. Implemented backend functionality and REST API endpoints using Java and Spring Boot. Integrated local AI using Ollama and Mistral for automated real-time answer evaluation and scoring.",
                "Voice-Based AI | Resume-Driven | Instant Scoring & Feedback"
        ));
    }

    public List<Project> getAllProjects() {
        return new ArrayList<>(projects);
    }

    public List<Project> getFeaturedProjects() {
        return new ArrayList<>(projects);
    }

    public List<Project> getProjectsByCategory(String category) {
        return new ArrayList<>(projects);
    }

    public Optional<Project> getProjectById(String id) {
        return projects.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public List<String> getCategories() {
        return Arrays.asList("All", "AI & Full Stack");
    }

    public List<Project> searchProjects(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllProjects();
        }
        String q = query.toLowerCase().trim();
        return projects.stream()
                .filter(p -> p.getTitle().toLowerCase().contains(q)
                        || p.getDescription().toLowerCase().contains(q)
                        || p.getTechStack().stream().anyMatch(t -> t.toLowerCase().contains(q)))
                .collect(Collectors.toList());
    }
}
