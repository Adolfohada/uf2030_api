package com.uf2030.service;
import org.springframework.stereotype.Service;
import com.uf2030.repository.TrilhaRepository;
import com.uf2030.entity.Trilha;
import com.uf2030.exception.ResourceNotFoundException;
import java.util.List;
@Service
public class TrilhaService {
    private final TrilhaRepository repo;
    public TrilhaService(TrilhaRepository repo){this.repo=repo;}
    public Trilha create(Trilha t){return repo.save(t);}
    public List<Trilha> all(){return repo.findAll();}
    public Trilha get(Long id){ return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Trilha não encontrada")); }
    public Trilha update(Long id, Trilha d){ Trilha t = get(id); t.setTitulo(d.getTitulo()); t.setDescricao(d.getDescricao()); t.setDuracaoHoras(d.getDuracaoHoras()); t.setCompetencias(d.getCompetencias()); t.setNivel(d.getNivel()); t.setAtivo(d.isAtivo()); return repo.save(t); }
    public void delete(Long id){ repo.delete(get(id)); }
}
