package com.cakes.controller.dto;

import jakarta.validation.constraints.NotBlank;

public class SaborDto {

    private Long idSabor;

    @NotBlank(message = "Obrigatório informar o nome do sabor")
    private String nomeSabor;


    public Long getIdSabor() {
        return idSabor;
    }

    public void setIdSabor(Long idSabor) {
        this.idSabor = idSabor;
    }

    public String getNomeSabor() {
        return nomeSabor;
    }

    public void setNomeSabor(String nomeSabor) {
        this.nomeSabor = nomeSabor;
    }
}