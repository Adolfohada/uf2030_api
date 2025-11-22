package com.uf2030.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import com.uf2030.repository.UsuarioRepository;
import com.uf2030.entity.Usuario;
import com.uf2030.security.JwtUtils;
import org.springframework.security.crypto.password.PasswordEncoder;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils){
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body){
        String email = body.get("email");
        String senha = body.get("senha");
        return usuarioRepository.findByEmail(email)
            .map(u -> {
                if (passwordEncoder.matches(senha, u.getSenha())) {
                    String token = jwtUtils.generateToken(u.getEmail());
                    return ResponseEntity.ok(Map.of("token", token, "tipo", "Bearer"));
                } else {
                    return ResponseEntity.status(401).body(Map.of("message", "Credenciais inválidas"));
                }
            })
            .orElseGet(() -> ResponseEntity.status(401).body(Map.of("message", "Credenciais inválidas")));
    }
}
