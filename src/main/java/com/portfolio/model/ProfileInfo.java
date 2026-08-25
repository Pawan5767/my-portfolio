package com.portfolio.model;

import java.util.List;
import java.util.Map;

public class ProfileInfo {
    private String name;
    private String title;
    private String headline;
    private String bio;
    private String email;
    private String location;
    private String availability;
    private String githubUsername;
    private String githubUrl;
    private String linkedinUrl;
    private String twitterUrl;
    private String resumeUrl;
    private Map<String, String> stats;
    private List<String> coreCompetencies;
    private List<GitHubRepo> pinnedRepos;

    public ProfileInfo() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getHeadline() { return headline; }
    public void setHeadline(String headline) { this.headline = headline; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }

    public String getGithubUsername() { return githubUsername; }
    public void setGithubUsername(String githubUsername) { this.githubUsername = githubUsername; }

    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }

    public String getLinkedinUrl() { return linkedinUrl; }
    public void setLinkedinUrl(String linkedinUrl) { this.linkedinUrl = linkedinUrl; }

    public String getTwitterUrl() { return twitterUrl; }
    public void setTwitterUrl(String twitterUrl) { this.twitterUrl = twitterUrl; }

    public String getResumeUrl() { return resumeUrl; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }

    public Map<String, String> getStats() { return stats; }
    public void setStats(Map<String, String> stats) { this.stats = stats; }

    public List<String> getCoreCompetencies() { return coreCompetencies; }
    public void setCoreCompetencies(List<String> coreCompetencies) { this.coreCompetencies = coreCompetencies; }

    public List<GitHubRepo> getPinnedRepos() { return pinnedRepos; }
    public void setPinnedRepos(List<GitHubRepo> pinnedRepos) { this.pinnedRepos = pinnedRepos; }
}
