package com.example.autotc.model;

import java.util.List;

public class TestCase {
    private String id;
    private String title;
    private String description;
    private List<String> steps;
    private String expectedResult;

    public TestCase() {}

    public TestCase(String id, String title, String description, List<String> steps, String expectedResult) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.steps = steps;
        this.expectedResult = expectedResult;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getSteps() { return steps; }
    public void setSteps(List<String> steps) { this.steps = steps; }

    public String getExpectedResult() { return expectedResult; }
    public void setExpectedResult(String expectedResult) { this.expectedResult = expectedResult; }

    @Override
    public String toString() {
        return "TestCase{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", steps=" + steps +
                ", expectedResult='" + expectedResult + '\'' +
                '}';
    }
}
