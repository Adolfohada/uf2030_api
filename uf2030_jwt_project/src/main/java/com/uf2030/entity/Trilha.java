package com.uf2030.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;
@Entity
@Table(name = "trilhas")
public class Trilha {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank private String titulo;
    @Column(length=2000) private String descricao;
    private String nivel;
    private Integer duracaoHoras;
    @ElementCollection private List<String> competencias;
    private boolean ativo = true;
    public Trilha() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitulo(){return titulo;} public void setTitulo(String titulo){this.titulo=titulo;}
    public String getDescricao(){return descricao;} public void setDescricao(String d){this.descricao=d;}
    public String getNivel(){return nivel;} public void setNivel(String n){this.nivel=n;}
    public Integer getDuracaoHoras(){return duracaoHoras;} public void setDuracaoHoras(Integer h){this.duracaoHoras=h;}
    public java.util.List<String> getCompetencias(){return competencias;} public void setCompetencias(java.util.List<String> c){this.competencias=c;}
    public boolean isAtivo(){return ativo;} public void setAtivo(boolean a){this.ativo=a;}
}
