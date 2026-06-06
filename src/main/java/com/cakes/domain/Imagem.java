package com.cakes.domain;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.OffsetDateTime;

@Entity
@Table(name = "IMAGEM")
public class Imagem implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_imagem")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idImagem;

    @Column(name = "nome_imagem")
    private String nomeImagem;

    @Column(name = "imagem_url")
    private String imagemUrl;

    @Column(name = "data_criacao")
    private OffsetDateTime dataCriacao;

    public Imagem() {}

    public Long getIdImagem() { return idImagem; }
    public void setIdImagem(Long idImagem) { this.idImagem = idImagem; }

    public String getNomeImagem() { return nomeImagem; }
    public void setNomeImagem(String nomeImagem) { this.nomeImagem = nomeImagem; }

    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }

    public OffsetDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(OffsetDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
}