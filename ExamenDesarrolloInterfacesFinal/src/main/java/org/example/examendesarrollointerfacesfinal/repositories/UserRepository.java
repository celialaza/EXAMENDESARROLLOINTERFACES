package org.example.examendesarrollointerfacesfinal.repositories;

import org.example.examendesarrollointerfacesfinal.entities.UserDB;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
/*
 * Repositorio para gestionar las operaciones de acceso a datos relacionadas con los usuarios en MongoDB.
 * Proporciona métodos para buscar usuarios por nombre de usuario.
 */

@Repository
public interface UserRepository extends MongoRepository<UserDB, String> {
    Optional<UserDB> findByUsername(String username);
}