package com.example.applied.jobad.exceptions;

public class JobAdAlreadyExistsException extends RuntimeException {

    public JobAdAlreadyExistsException(String url) {
        super("Job ad already exists for URL: " + url);
    }
}