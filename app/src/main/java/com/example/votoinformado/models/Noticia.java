package com.example.votoinformado.models;

public class Noticia {
    private String titulo;
    private String link;
    private String descricao;
    private String data;
    private String imagemUrl;


    public Noticia(String titulo, String link, String descricao, String data, String imagemUrl) {
        this.titulo = titulo;
        this.link = link;
        this.descricao = descricao;
        this.data = data;
        this.imagemUrl = imagemUrl;

    }

    public String getTitulo() { return titulo; }
    public String getLink() { return link; }
    public String getDescricao() { return descricao; }
    public String getData() { return data; }
    public String getImg() { return imagemUrl; }

}
