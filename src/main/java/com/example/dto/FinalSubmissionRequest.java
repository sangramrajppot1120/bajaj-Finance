package com.example.dto;

public class FinalSubmissionRequest {

    private String query;

    // No-arg constructor
    public FinalSubmissionRequest() {
    }

    // Constructor with query
    public FinalSubmissionRequest(String query) {
        this.query = query;
    }

    // Getter & Setter
    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }
}
