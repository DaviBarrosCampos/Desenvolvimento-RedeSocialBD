package com.redesocial.model;

import java.time.LocalDateTime;

public class Publicacao {
    private int id;
    private String legenda;
    private LocalDateTime dataPublicacao;
    private String tipo;
    private String localizacao;
    private int idUsuario;

    public Publicacao() {
    }

    public Publicacao(int id, String legenda, LocalDateTime dataPublicacao, String tipo, String localizacao, int idUsuario) {
        this.id = id;
        this.legenda = legenda;
        this.dataPublicacao = dataPublicacao;
        this.tipo = tipo;
        this.localizacao = localizacao;
        this.idUsuario = idUsuario;
    }

    public Publicacao(String legenda, LocalDateTime dataPublicacao, String tipo, String localizacao, int idUsuario) {
        this(0, legenda, dataPublicacao, tipo, localizacao, idUsuario);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLegenda() {
        return legenda;
    }

    public void setLegenda(String legenda) {
        this.legenda = legenda;
    }

    public LocalDateTime getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(LocalDateTime dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    @Override
    public String toString() {
        return String.format("Publicacao{id=%d, legenda='%s', dataPublicacao=%s, tipo='%s', localizacao='%s', idUsuario=%d}",
                id, legenda, dataPublicacao, tipo, localizacao, idUsuario);
    }
}
