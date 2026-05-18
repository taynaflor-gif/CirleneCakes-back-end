package com.cakes.service;

import com.cakes.controller.dto.SaborDto;
import com.cakes.domain.Sabor;

import java.util.List;

public interface SaborService {

    public Sabor criarSabor(SaborDto saborDto);

    public List<Sabor> listarSabores();

    public Sabor atualizarSabor(SaborDto saborDto);

    public void deletarSabor(Long id);

}
