package com.navera.navera_backend.shared;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

@ControllerAdvice
public class GlobalExceptionResponse {

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<GlobaleResponse<?>> HandleNoResourseException(NoResourceFoundException ex) {
        List<GlobaleResponse.ErrorItem> errors = List.of(
                new GlobaleResponse.ErrorItem("Resourse not found")
        );
        return new ResponseEntity<>(new GlobaleResponse<>(errors), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CustomResonseException.class)
    public ResponseEntity<GlobaleResponse<?>> HandleCustomResException(CustomResonseException ex) {
        List<GlobaleResponse.ErrorItem> errors = List.of(
                new GlobaleResponse.ErrorItem(ex.getMessage())
        );
        return new ResponseEntity<>(new GlobaleResponse<>(errors), HttpStatus.resolve(ex.getCode()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GlobaleResponse<?>> HandleValidationException(MethodArgumentNotValidException ex) {
        var errors = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> new GlobaleResponse.ErrorItem(err.getField() + " " + err.getDefaultMessage())).toList();
        return new ResponseEntity<>(new GlobaleResponse<>(errors), HttpStatus.BAD_REQUEST);
    }
}

