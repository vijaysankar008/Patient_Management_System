package com.patience.app.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
        Map<String,String> errorsMap=new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> errorsMap.put(error.getField(),error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errorsMap);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String,String>> handleEmailAlreadyExistsException(EmailAlreadyExistsException exception){
        Map<String,String> errorsMap=new HashMap<>();
        log.warn("Email Already Exists{}",exception.getMessage());
        errorsMap.put("Message","Entered Email ID is Already Exists");
        return ResponseEntity.badRequest().body(errorsMap);
    }

    @ExceptionHandler(PatienNotFoundException.class)
    public ResponseEntity<Map<String,String>> handlePatientNotFoundException(PatienNotFoundException exception){
        Map<String,String> errorsMap=new HashMap<>();
        log.warn("Email Already Exists{}",exception.getMessage());
        errorsMap.put("Message","Entered Email ID is Already Exists");
        return ResponseEntity.badRequest().body(errorsMap);
    }
}
