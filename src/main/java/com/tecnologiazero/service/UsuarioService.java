package com.tecnologiazero.service;

import com.tecnologiazero.model.Usuario;
import com.tecnologiazero.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean hayUsuarios() { return repository.count() > 0; }

    public Usuario registrar(String usuario, String password, String rol) {
        if (usuario == null || usuario.isBlank() || password == null || password.isBlank()) {
            throw new RuntimeException("Usuario y contraseña son obligatorios");
        }

        Usuario nuevo = new Usuario();
        nuevo.setUsuario(usuario);
        nuevo.setPasswordHash(passwordEncoder.encode(password));
        nuevo.setRol(rol == null || rol.isBlank() ? "ADMIN" : rol);

        return repository.save(nuevo);
    }

    public Usuario autenticar(String usuario, String password) {
        Usuario encontrado = repository.findByUsuario(usuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(password, encontrado.getPasswordHash())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return encontrado;
    }
}
