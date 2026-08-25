package com.portfolio.model;

import java.util.List;

public class Project {
    private String id;
    private String title;
    private String subtitle;
    private String description;
    private String category; // "Full Stack", "Microservices & Cloud", "AI & Data", "Open Source"
    private List<String> techStack;
    private String githubUrl;
    private String liveDemoUrl;
    private String iconClass;
    private String gradient;
    private boolean featured;
    private List<String> keyFeatures;
    private String architectureDetails;
    private String metrics;

    public Project() {
    }

    public Project(String id, String title, String subtitle, String description, String category,
                   List<String> techStack, String githubUrl, String liveDemoUrl, String iconClass,
                   String gradient, boolean featured, List<String> keyFeatures,
                   String architectureDetails, String metrics) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.description = description;
        this.category = category;
        this.techStack = techStack;
        this.githubUrl = githubUrl;
        this.liveDemoUrl = liveDemoUrl;
        this.iconClass = iconClass;
        this.gradient = gradient;
        this.featured = featured;
        this.keyFeatures = keyFeatures;
        this.architectureDetails = architectureDetails;
        this.metrics = metrics;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public List<String> getTechStack() { return techStack; }
    public void setTechStack(List<String> techStack) { this.techStack = techStack; }

    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }

    public String getLiveDemoUrl() { return liveDemoUrl; }
    public void setLiveDemoUrl(String liveDemoUrl) { this.liveDemoUrl = liveDemoUrl; }

    public String getIconClass() { return iconClass; }
    public void setIconClass(String iconClass) { this.iconClass = iconClass; }

    public String getGradient() { return gradient; }
    public void setGradient(String gradient) { this.gradient = gradient; }

    public boolean isFeatured() { return featured; }
    public void setFeatured(boolean featured) { this.featured = featured; }

    public List<String> getKeyFeatures() { return keyFeatures; }
    public void setKeyFeatures(List<String> keyFeatures) { this.keyFeatures = keyFeatures; }

    public String getArchitectureDetails() { return architectureDetails; }
    public void setArchitectureDetails(String architectureDetails) { this.architectureDetails = architectureDetails; }

    public String getMetrics() { return metrics; }
    public void setMetrics(String metrics) { this.metrics = metrics; }
}
