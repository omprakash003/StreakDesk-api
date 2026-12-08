package com.om.streakdesk.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(ResourceExists.class)
    public ResponseEntity<String>ResourceExists(ResourceExists r){
        return new ResponseEntity<>(r.getMessage(), HttpStatus.CONFLICT);
    }
    @ExceptionHandler(AuthorityException.class)
    public ResponseEntity<String>AuthorityException(AuthorityException r){
        return new ResponseEntity<>(r.getMessage(),HttpStatus.UNAUTHORIZED);

    }
}
