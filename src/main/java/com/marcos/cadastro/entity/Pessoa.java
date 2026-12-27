package com.marcos.cadastro.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

// Tabela nova para não conflitar com as colunas antigas de "pessoas"
@Entity
@Table(name = "cadastros")
public class Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private LocalDate dataNascimento;
    private String nacionalidade;
    private int score;
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Status status;
    @Column(length = 500)
    private String motivos;
    private LocalDateTime criadoEm = LocalDateTime.now();

    public Integer getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String v) { nome = v; }
    public String getCpf() { return cpf; }
    public void setCpf(String v) { cpf = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { email = v; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String v) { telefone = v; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate v) { dataNascimento = v; }
    public String getNacionalidade() { return nacionalidade; }
    public void setNacionalidade(String v) { nacionalidade = v; }
    public int getScore() { return score; }
    public void setScore(int v) { score = v; }
    public Status getStatus() { return status; }
    public void setStatus(Status v) { status = v; }
    public String getMotivos() { return motivos; }
    public void setMotivos(String v) { motivos = v; }
}
