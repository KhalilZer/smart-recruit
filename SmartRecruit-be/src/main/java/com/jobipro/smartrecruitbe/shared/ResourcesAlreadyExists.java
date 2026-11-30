package com.jobipro.smartrecruitbe.shared;

public class ResourcesAlreadyExists extends RuntimeException {
    public ResourcesAlreadyExists(String message) {
        super(message);
    }
}
