package com.cakes.controller.dto;

import com.cakes.domain.Sabor;
import com.cakes.domain.enums.UnidadeMedida;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public class ProdutoDto {

    private Long idProduto;

    @NotBlank(message = "Obrigatório informar o nome")
    private String nomeProduto;

    @NotNull(message = "Obrigatório informar o valor")
    private BigDecimal valorProduto;

    @NotBlank(message = "Obrigatório informar a unidade de medida")
    private UnidadeMedida unidadeMedida;

    private List<Sabor> sabores;

    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public BigDecimal getValorProduto() {
        return valorProduto;
    }

    public void setValorProduto(BigDecimal valorProduto) {
        this.valorProduto = valorProduto;
    }

    public UnidadeMedida getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(UnidadeMedida unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public List<Sabor> getSabores() {
        return sabores;
    }

    public void setSabores(List<Sabor> sabores) {
        this.sabores = sabores;
    }
}
