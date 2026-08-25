package com.portfolio.model;

import java.util.List;

public class Experience {
    private String role;
    private String company;
    private String companyUrl;
    private String period;
    private String location;
    private String type; // "Full-time", "Contract"
    private String summary;
    private List<String> achievements;
    private List<String> techStack;
    private boolean current;

    public Experience() {}

    public Experience(String role, String company, String companyUrl, String period, String location,
                      String type, String summary, List<String> achievements, List<String> techStack,
                      boolean current) {
        this.role = role;
        this.company = company;
        this.companyUrl = companyUrl;
        this.period = period;
        this.location = location;
        this.type = type;
        this.summary = summary;
        this.achievements = achievements;
        this.techStack = techStack;
        this.current = current;
    }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getCompanyUrl() { return companyUrl; }
    public void setCompanyUrl(String companyUrl) { this.companyUrl = companyUrl; }

    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public List<String> getAchievements() { return achievements; }
    public void setAchievements(List<String> achievements) { this.achievements = achievements; }

    public List<String> getTechStack() { return techStack; }
    public void setTechStack(List<String> techStack) { this.techStack = techStack; }

    public boolean isCurrent() { return current; }
    public void setCurrent(boolean current) { this.current = current; }
}
