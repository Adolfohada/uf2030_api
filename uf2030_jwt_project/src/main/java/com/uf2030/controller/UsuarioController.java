package com.uf2030.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import com.uf2030.entity.Usuario;
import com.uf2030.service.UsuarioService;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service){this.service=service;}
    @PostMapping public ResponseEntity<Usuario> create(@Valid @RequestBody Usuario u){ return ResponseEntity.status(201).body(service.create(u)); }
    @GetMapping public List<Usuario> all(){ return service.all(); }
    @GetMapping("/{id}") public Usuario get(@PathVariable Long id){ return service.get(id); }
    @PutMapping("/{id}") public Usuario update(@PathVariable Long id, @Valid @RequestBody Usuario u){ return service.update(id,u); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}
