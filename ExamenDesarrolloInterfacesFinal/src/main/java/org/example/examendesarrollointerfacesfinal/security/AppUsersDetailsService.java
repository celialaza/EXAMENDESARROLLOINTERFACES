package org.example.examendesarrollointerfacesfinal.security;

import org.example.examendesarrollointerfacesfinal.entities.UserDB;
import org.example.examendesarrollointerfacesfinal.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails; // IMPORTANTE
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
/*
 * Servicio de detalles de usuario para la autenticación en Spring Security.
 * Implementa la interfaz UserDetailsService para cargar los detalles del usuario desde la base de datos MongoDB.
 * Utiliza el UserRepository para buscar usuarios por nombre de usuario y construir un objeto UserDetails con la información del usuario.
 */

@Service
public class AppUsersDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserDB user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        return User.withUsername(user.getUsername())
                .password("{noop}" +user.getPassword())
                .authorities(user.getRole())
                .build();
    }
}