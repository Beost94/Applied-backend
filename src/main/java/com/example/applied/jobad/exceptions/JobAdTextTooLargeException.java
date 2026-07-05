package com.example.applied.jobad.exceptions;


public class JobAdTextTooLargeException extends RuntimeException {

  public JobAdTextTooLargeException(int actualLength, int maxLength) {
    super("Job ad text is too large. Length: " + actualLength + ", max: " + maxLength);
  }
}
