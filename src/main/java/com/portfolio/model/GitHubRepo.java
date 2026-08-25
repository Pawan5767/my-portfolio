package com.portfolio.model;

import java.util.List;

public class GitHubRepo {
    private String name;
    private String description;
    private String language;
    private String languageColor;
    private int stars;
    private int forks;
    private String htmlUrl;
    private List<String> topics;

    public GitHubRepo() {}

    public GitHubRepo(String name, String description, String language, String languageColor,
                      int stars, int forks, String htmlUrl, List<String> topics) {
        this.name = name;
        this.description = description;
        this.language = language;
        this.languageColor = languageColor;
        this.stars = stars;
        this.forks = forks;
        this.htmlUrl = htmlUrl;
        this.topics = topics;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getLanguageColor() { return languageColor; }
    public void setLanguageColor(String languageColor) { this.languageColor = languageColor; }

    public int getStars() { return stars; }
    public void setStars(int stars) { this.stars = stars; }

    public int getForks() { return forks; }
    public void setForks(int forks) { this.forks = forks; }

    public String getHtmlUrl() { return htmlUrl; }
    public void setHtmlUrl(String htmlUrl) { this.htmlUrl = htmlUrl; }

    public List<String> getTopics() { return topics; }
    public void setTopics(List<String> topics) { this.topics = topics; }
}
