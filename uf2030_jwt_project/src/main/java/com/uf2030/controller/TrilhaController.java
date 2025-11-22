package com.uf2030.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import com.uf2030.entity.Trilha;
import com.uf2030.service.TrilhaService;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/trilhas")
public class TrilhaController {
    private final TrilhaService service;
    public TrilhaController(TrilhaService service){this.service=service;}
    @PostMapping public ResponseEntity<Trilha> create(@Valid @RequestBody Trilha t){ return ResponseEntity.status(201).body(service.create(t)); }
    @GetMapping public List<Trilha> all(){ return service.all(); }
    @GetMapping("/{id}") public Trilha get(@PathVariable Long id){ return service.get(id); }
    @PutMapping("/{id}") public Trilha update(@PathVariable Long id, @Valid @RequestBody Trilha t){ return service.update(id,t); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}
