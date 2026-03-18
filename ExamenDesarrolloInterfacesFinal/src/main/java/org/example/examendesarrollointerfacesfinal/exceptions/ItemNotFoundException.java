package org.example.examendesarrollointerfacesfinal.exceptions;

/*
Excepción personalizada que se lanza cuando no se encuentra un item con un ID específico.
Extiende RuntimeException para permitir que sea una excepción no verificada.
 */
public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String id) {
        super("No se ha encontrado el item con ID: " + id);
    }
}