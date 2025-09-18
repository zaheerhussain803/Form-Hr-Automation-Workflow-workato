package com.workato.com.Payloads;

import com.fasterxml.jackson.annotation.JsonProperty;

public class JobApplicationRequest {

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Email")
    private String email;

    @JsonProperty("Role")
    private String role;

    @JsonProperty("Job_Field")
    private String jobField;

    public JobApplicationRequest() {}

    public JobApplicationRequest(String name, String email, String role, String jobField) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.jobField = jobField;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getJobField() {
        return jobField;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setJobField(String jobField) {
        this.jobField = jobField;
    }
}
