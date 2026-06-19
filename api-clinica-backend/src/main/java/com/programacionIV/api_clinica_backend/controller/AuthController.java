package com.programacionIV.api_clinica_backend.controller;
import com.programacionIV.api_clinica_backend.entity.Usuario;
import com.programacionIV.api_clinica_backend.repository.UsuarioRepository;
import com.programacionIV.api_clinica_backend.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {
     private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthController(UsuarioRepository usuarioRepository, JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password) {
        Usuario usuario = new Usuario(username, passwordEncoder.encode(password), Set.of("ROLE_USER"));
        usuarioRepository.save(usuario);
        return "Usuario registrado";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        Usuario usuario = usuarioRepository.findByUsername(username);
        if (usuario != null && passwordEncoder.matches(password, usuario.getPassword())) {
            return jwtUtil.generarToken(username);
        }
        throw new RuntimeException("Credenciales inválidas");
    }
}
