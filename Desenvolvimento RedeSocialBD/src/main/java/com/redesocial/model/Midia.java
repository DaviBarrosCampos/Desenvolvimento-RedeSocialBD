package com.redesocial.model;

public class Midia {
    private int id;
    private String tipo;
    private String urlArquivo;
    private int idPublicacao;

    public Midia() {
    }

    public Midia(int id, String tipo, String urlArquivo, int idPublicacao) {
        this.id = id;
        this.tipo = tipo;
        this.urlArquivo = urlArquivo;
        this.idPublicacao = idPublicacao;
    }

    public Midia(String tipo, String urlArquivo, int idPublicacao) {
        this(0, tipo, urlArquivo, idPublicacao);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getUrlArquivo() {
        return urlArquivo;
    }

    public void setUrlArquivo(String urlArquivo) {
        this.urlArquivo = urlArquivo;
    }

    public int getIdPublicacao() {
        return idPublicacao;
    }

    @Override
    public String toString() {
        return String.format("Midia{id=%d, tipo='%s', urlArquivo='%s', idPublicacao=%d}",
                id, tipo, urlArquivo, idPublicacao);
    }
}
