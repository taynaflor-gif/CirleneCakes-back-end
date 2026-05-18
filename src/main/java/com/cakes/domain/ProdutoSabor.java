package com.cakes.domain;

import java.io.Serializable;

import jakarta.persistence.*;

@Entity
@Table(name = "PRODUTO_SABOR")
public class ProdutoSabor implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_produto_sabor")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProdutoSabor;

    @ManyToOne
    @JoinColumn(name = "id_produto")
    private Produto produto;

    @ManyToOne
    @JoinColumn(name = "id_sabor")
    private Sabor sabor;

    public ProdutoSabor() {
        super();
    }

    public ProdutoSabor(Long idProdutoSabor, Produto produto, Sabor sabor) {
        this.idProdutoSabor = idProdutoSabor;
        this.produto = produto;
        this.sabor = sabor;
    }

    public Long getIdProdutoSabor() {
        return idProdutoSabor;
    }

    public void setIdProdutoSabor(Long idProdutoSabor) {
        this.idProdutoSabor = idProdutoSabor;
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

}
