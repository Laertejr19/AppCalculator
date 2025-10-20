package com.example.appcalculator;

import java.io.Serializable;
import java.util.UUID;

public class Pessoa implements Serializable {
    private String id;
    private String nome;
    private String email;
    private String senhaHash;

    public Pessoa(String nome, String email, String senhaHash) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.email = email;
        this.senhaHash = senhaHash;
    }

    public Pessoa() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }
}
