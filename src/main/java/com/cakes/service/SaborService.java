package com.cakes.service;

import com.cakes.controller.dto.SaborDto;
import com.cakes.domain.Sabor;

import java.util.List;

public interface SaborService {

    Sabor criarSabor(SaborDto saborDto);

    List<Sabor> listarSabores();

    Sabor buscarSabor(Long id);

    Sabor atualizarSabor(SaborDto saborDto);

    void deletarSabor(Long id);

}
