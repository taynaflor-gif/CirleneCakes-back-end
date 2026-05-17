package com.cakes.controller.dto;

import jakarta.validation.constraints.NotBlank;

public class SaborDto {

    @NotBlank(message = "Obrigatório informar o nome do sabor")
    private String nome_sabor;

}
