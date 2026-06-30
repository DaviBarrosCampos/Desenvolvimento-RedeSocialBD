package com.redesocial.model;

import java.time.LocalDateTime;

public class Curtida {
    private int id;
    private LocalDateTime dataCurtida;
    private int idUsuario;
    private int idPublicacao;

    public Curtida() {
    }

    public Curtida(int id, LocalDateTime dataCurtida, int idUsuario, int idPublicacao) {
        this.id = id;
        this.dataCurtida = dataCurtida;
        this.idUsuario = idUsuario;
        this.idPublicacao = idPublicacao;
    }

    public Curtida(LocalDateTime dataCurtida, int idUsuario, int idPublicacao) {
        this(0, dataCurtida, idUsuario, idPublicacao);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDataCurtida() {
        return dataCurtida;
    }

    public void setDataCurtida(LocalDateTime dataCurtida) {
        this.dataCurtida = dataCurtida;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdPublicacao() {
        return idPublicacao;
    }

    public void setIdPublicacao(int idPublicacao) {
        this.idPublicacao = idPublicacao;
    }

    @Override
    public String toString() {
        return String.format("Curtida{id=%d, dataCurtida=%s, idUsuario=%d, idPublicacao=%d}",
                id, dataCurtida, idUsuario, idPublicacao);
    }
}
