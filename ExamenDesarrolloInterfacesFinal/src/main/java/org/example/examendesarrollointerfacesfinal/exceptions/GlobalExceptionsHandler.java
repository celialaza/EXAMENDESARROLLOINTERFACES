package org.example.examendesarrollointerfacesfinal.exceptions;

import org.example.examendesarrollointerfacesfinal.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/*
 * GlobalExceptionsHandler.java
 * Maneja las excepciones globales de la aplicación y devuelve respuestas de error personalizadas.
 * Autor: Celia Laza fernández

 */
@RestControllerAdvice
public class GlobalExceptionsHandler {

    @ExceptionHandler(ItemNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleItemNotFound(ItemNotFoundException ex) {
        ErrorResponseDTO error = new ErrorResponseDTO(
                "Item no encontrado",
                ex.getMessage(),
                404
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleAllExceptions(Exception ex) {
        ErrorResponseDTO error = new ErrorResponseDTO(
                "Error General",
                ex.getMessage(),
                500
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}