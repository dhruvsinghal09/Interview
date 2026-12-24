package org.example.exceptions;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleResouceNotFoundException(ResourceNotFoundException ex) {
        return problem(ex.getMessage());
    }

    private ProblemDetail problem(String message) {
        return ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(404), message);
    }
}
