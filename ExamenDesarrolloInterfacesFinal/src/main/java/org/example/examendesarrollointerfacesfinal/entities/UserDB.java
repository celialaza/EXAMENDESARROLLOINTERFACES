package org.example.examendesarrollointerfacesfinal.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/*
 * Clase que representa un usuario en la base de datos MongoDB.
 *Contiene información sobre el nombre de usuario, contraseña y rol del usuario.
 */

@Data
@Document(collection = "users")
public class UserDB {
    @Id
    private String id;
    private String username;
    private String password;
    private String role;
}