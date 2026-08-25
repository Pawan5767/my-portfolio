package com.portfolio.model;

import java.util.List;

public class SkillCategory {
    private String name;
    private String icon;
    private String description;
    private List<Skill> skills;

    public SkillCategory() {}

    public SkillCategory(String name, String icon, String description, List<Skill> skills) {
        this.name = name;
        this.icon = icon;
        this.description = description;
        this.skills = skills;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Skill> getSkills() { return skills; }
    public void setSkills(List<Skill> skills) { this.skills = skills; }

    public static class Skill {
        private String name;
        private int proficiency; // 0 to 100
        private String level; // "Expert", "Advanced", "Proficient"
        private String experience; // e.g. "4+ Years"
        private String icon;

        public Skill() {}

        public Skill(String name, int proficiency, String level, String experience, String icon) {
            this.name = name;
            this.proficiency = proficiency;
            this.level = level;
            this.experience = experience;
            this.icon = icon;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public int getProficiency() { return proficiency; }
        public void setProficiency(int proficiency) { this.proficiency = proficiency; }

        public String getLevel() { return level; }
        public void setLevel(String level) { this.level = level; }

        public String getExperience() { return experience; }
        public void setExperience(String experience) { this.experience = experience; }

        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
    }
}
