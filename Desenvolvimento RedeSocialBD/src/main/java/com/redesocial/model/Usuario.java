package com.redesocial.model;

import java.time.LocalDate;

public class Usuario {
    private int id;
    private String nome;
    private String email;
    private String username;
    private String senha;
    private String fotoPerfil;
    private String bio;
    private LocalDate dataCadastro;

    public Usuario() {
    }

    public Usuario(int id, String nome, String email, String username, String senha, String fotoPerfil, String bio, LocalDate dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.username = username;
        this.senha = senha;
        this.fotoPerfil = fotoPerfil;
        this.bio = bio;
        this.dataCadastro = dataCadastro;
    }

    public Usuario(String nome, String email, String username, String senha, String fotoPerfil, String bio, LocalDate dataCadastro) {
        this(0, nome, email, username, senha, fotoPerfil, bio, dataCadastro);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getFotoPerfil() {
        return fotoPerfil;
    }

    public void setFotoPerfil(String fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    @Override
    public String toString() {
        return String.format("Usuario{id=%d, nome='%s', email='%s', username='%s', fotoPerfil='%s', bio='%s', dataCadastro=%s}",
                id, nome, email, username, fotoPerfil, bio, dataCadastro);
    }
}
