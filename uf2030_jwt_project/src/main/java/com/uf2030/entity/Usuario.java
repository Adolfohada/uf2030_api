package com.uf2030.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String nome;
    @Email @NotBlank @Column(unique = true) private String email;
    @NotBlank private String senha;
    private String roles = "ROLE_USER";
    private LocalDateTime dataCadastro = LocalDateTime.now();
    public Usuario() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getSenha(){return senha;} public void setSenha(String senha){this.senha=senha;}
    public String getRoles(){return roles;} public void setRoles(String roles){this.roles=roles;}
    public LocalDateTime getDataCadastro(){return dataCadastro;} public void setDataCadastro(LocalDateTime d){this.dataCadastro=d;}
}
