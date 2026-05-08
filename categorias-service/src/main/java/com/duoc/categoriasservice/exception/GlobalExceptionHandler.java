package com.duoc.categoriasservice.exception;

import com.duoc.categoriasservice.dto.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CategoriaException.class)
    public ResponseEntity<ErrorResponse> manejarError(CategoriaException ex){
        ErrorResponse error = new ErrorResponse();
        error.setMensaje(ex.getMessage());
        error.setStatus(400);
        return ResponseEntity.badRequest().body(error);
    }
}