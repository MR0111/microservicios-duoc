package com.duoc.proveedoresservice.exception;

import com.duoc.proveedoresservice.dto.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ProveedorException.class)
    public ResponseEntity<ErrorResponse> manejarError(ProveedorException ex){
        ErrorResponse error = new ErrorResponse();
        error.setMensaje(ex.getMessage());
        error.setStatus(400);
        return ResponseEntity.badRequest().body(error);
    }
}