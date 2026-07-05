package com.example.applied.jobad.exceptions;

public class JobAdFetchException extends RuntimeException{

    public JobAdFetchException(String url){
        super("Failed to fetch job ad for url: " + url);
    }
}
