import jakarta.persistence.*;

package com.example.projetos.domain;


@Entity
public class Colaborador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String papel; // DESENVOLVEDOR, ANALISTA, DESIGNER

    public Colaborador() {}

    public Colaborador(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getPapel() { return papel; }
    public void setPapel(String papel) { this.papel = papel; }
}