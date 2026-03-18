package org.example.examendesarrollointerfacesfinal.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
/*
DTO para representar la respuesta de error en formato JSON.
Contiene información sobre el error, un mensaje descriptivo y un código de estado HTTP.
 */
@Data
@AllArgsConstructor
public class ErrorResponseDTO {
    private String error;
    private String mensaje;
    private int codigo;
}