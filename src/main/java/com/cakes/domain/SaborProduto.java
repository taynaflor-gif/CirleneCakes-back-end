package com.cakes.domain;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "SABOR_PRODUTO")
public class SaborProduto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_sabor_produto")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSaborProduto;

    @ManyToOne
    @JoinColumn(name = "id_produto")
    private Produto produto;


    @ManyToOne
    @JoinColumn(name = "id_sabor")
    private Sabor sabor;

    public SaborProduto() {
        super();
    }

    @ManyToOne
    @JoinColumn(name = "id_imagem")
    private Imagem imagem;

    public SaborProduto(Long idSaborProduto, Produto produto, Sabor sabor, Imagem imagem) {
        this.idSaborProduto = idSaborProduto;
        this.produto = produto;
        this.sabor = sabor;
        this.imagem = imagem;
    }

    public Long getIdSaborProduto() {
        return idSaborProduto;
    }

    public void setIdSaborProduto(Long idSaborProduto) {
        this.idSaborProduto = idSaborProduto;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Sabor getSabor() {
        return sabor;
    }

    public void setSabor(Sabor sabor) {
        this.sabor = sabor;
    }

    public Imagem getImagem() {
        return imagem;
    }

    public void setImagem(Imagem imagem) {
        this.imagem = imagem;
    }
}
