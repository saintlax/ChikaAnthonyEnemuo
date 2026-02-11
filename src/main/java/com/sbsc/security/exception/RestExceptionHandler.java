package com.sbsc.security.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<?> handleAccessDenied(NoItemException ex) {
        return ResponseEntity.status(403).body(Map.of("Forbidden", "Access Denied"));
    }

//    @ExceptionHandler({IllegalStateException.class, IllegalArgumentException.class})
//    public ResponseEntity<?> handleConflict(RuntimeException ex) {
//        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", ex.getMessage()));
//    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<?> handleUnauthorized(MethodArgumentNotValidException ex) {
        return ResponseEntity.status(401).body(Map.of("UNAUTHORIZED", "Authentication required"));
    }
}
