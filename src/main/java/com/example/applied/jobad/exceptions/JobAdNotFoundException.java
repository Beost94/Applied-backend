package com.example.applied.jobad.exceptions;

public class JobAdNotFoundException extends RuntimeException {
    public JobAdNotFoundException(Long id) {
        super("Job ad not found with id: " + id);
    }
}