package com.cakes.controller.dto;

import com.cakes.domain.Sabor;
import com.cakes.domain.enums.UnidadeMedida;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public class ProdutoDto {

    private Long id;

    @NotBlank(message = "Obrigatório informar o nome")
    private String nome_produto;

    @NotNull(message = "Obrigatório informar o valor")
    private BigDecimal valor_produto;

    @NotBlank(message = "Obrigatório informar a unidade de medida")
    private UnidadeMedida unidade_medida;

    private List<Sabor> sabores;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome_produto() {
        return nome_produto;
    }

    public void setNome_produto(String nome_produto) {
        this.nome_produto = nome_produto;
    }

    public List<Sabor> getSabores() {
        return sabores;
    }

    public void setSabores(List<Sabor> sabores) {
        this.sabores = sabores;
    }

    public UnidadeMedida getUnidade_medida() {
        return unidade_medida;
    }

    public void setUnidade_medida(UnidadeMedida unidade_medida) {
        this.unidade_medida = unidade_medida;
    }

    public BigDecimal getValor_produto() {
        return valor_produto;
    }

    public void setValor_produto(BigDecimal valor_produto) {
        this.valor_produto = valor_produto;
    }
}
