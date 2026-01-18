package com.example.autotc.model;

public class TestResult {
  private final String testName;
  private final String status;
  private final String details;

  public TestResult(String testName, String status, String details) {
    this.testName = testName;
    this.status = status;
    this.details = details;
  }

  public String getTestName() { return testName; }
  public String getStatus() { return status; }
  public String getDetails() { return details; }
}
