package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario registrar(Usuario usuario) throws Exception {
        Optional<Usuario> existe = usuarioRepository.findByCorreo(usuario.getCorreo());
        if (existe.isPresent()) {
            throw new Exception("Usuario ya existe");
        }
        return usuarioRepository.save(usuario);
    }

    public Usuario iniciarSesion(String correo, String contrasena) throws Exception {
        return usuarioRepository.findByCorreoAndContrasena(correo, contrasena)
                .orElseThrow(() -> new Exception("Usuario no encontrado"));
    }
}
