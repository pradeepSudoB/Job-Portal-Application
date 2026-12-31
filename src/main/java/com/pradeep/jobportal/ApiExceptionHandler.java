package com.pradeep.jobportal;

import java.util.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(NoSuchElementException.class)
    ResponseEntity<?> notFound(Exception e) { return error(HttpStatus.NOT_FOUND, e.getMessage()); }

    @ExceptionHandler(IllegalStateException.class)
    ResponseEntity<?> conflict(Exception e) { return error(HttpStatus.CONFLICT, e.getMessage()); }

    @ExceptionHandler(DataIntegrityViolationException.class)
    ResponseEntity<?> duplicate(Exception e) { return error(HttpStatus.CONFLICT, "Already exists"); }

    @ExceptionHandler(UnauthorizedException.class)
    ResponseEntity<?> unauthorized(Exception e) { return error(HttpStatus.UNAUTHORIZED, e.getMessage()); }

    @ExceptionHandler(SecurityException.class)
    ResponseEntity<?> denied(Exception e) { return error(HttpStatus.FORBIDDEN, e.getMessage()); }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<?> invalid(MethodArgumentNotValidException e) {
        var f = e.getBindingResult().getFieldErrors().get(0);
        return error(HttpStatus.BAD_REQUEST, f.getField() + " " + f.getDefaultMessage());
    }

    private ResponseEntity<?> error(HttpStatus s, String m) { return ResponseEntity.status(s).body(Map.of("error", m)); }
}
