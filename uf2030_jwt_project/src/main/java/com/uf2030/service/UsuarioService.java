package com.uf2030.service;
import org.springframework.stereotype.Service;
import com.uf2030.repository.UsuarioRepository;
import com.uf2030.entity.Usuario;
import com.uf2030.exception.ResourceNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;
@Service
public class UsuarioService {
    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;
    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder){this.repo=repo;this.encoder=encoder;}
    public Usuario create(Usuario u){
        if(repo.findByEmail(u.getEmail()).isPresent()) throw new IllegalArgumentException("Email já existe");
        u.setSenha(encoder.encode(u.getSenha()));
        return repo.save(u);
    }
    public List<Usuario> all(){return repo.findAll();}
    public Usuario get(Long id){ return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado")); }
    public Usuario update(Long id, Usuario d){ Usuario u = get(id); u.setNome(d.getNome()); return repo.save(u); }
    public void delete(Long id){ repo.delete(get(id)); }
}
