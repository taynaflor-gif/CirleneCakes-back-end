package com.cakes.controller.dto;

import jakarta.validation.constraints.NotNull;

public class SaborProdutoDto {

    private Long idProduto;

    @NotNull(message = "ID do sabor")
    private Long idSabor;

    private ImagemDto imagemDto;

    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public Long getIdSabor() {
        return idSabor;
    }

    public void setIdSabor(Long idSabor) {
        this.idSabor = idSabor;
    }

    public ImagemDto getImagemDto() {
        return imagemDto;
    }

    public void setImagemDto(ImagemDto imagemDto) {
        this.imagemDto = imagemDto;
    }
}
