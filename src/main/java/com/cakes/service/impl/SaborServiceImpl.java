package com.cakes.service.impl;

import com.cakes.controller.dto.SaborDto;
import com.cakes.domain.Sabor;
import com.cakes.repository.SaborRepository;
import com.cakes.service.SaborService;
import com.cakes.service.mapper.SaborMapper;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class SaborServiceImpl implements SaborService {

    @Autowired
    private SaborRepository saborRepository;


    @Autowired
    private SaborMapper saborMapper;

    public Sabor criarSabor(SaborDto saborDto) {
        Sabor sabor = saborMapper.dtoToSabor(saborDto);
        saborRepository.save(sabor);
        return sabor;
    }

    public List<Sabor> listarSabores() {
        return saborRepository.findAll();
    }

    public Sabor buscarSabor(Long id) {
        if (id == null) {
            throw new NoSuchElementException("É necessario informar o ID");
        }
        return saborRepository.findById(id).orElse(null);
    }

    public Sabor atualizarSabor(@NonNull SaborDto saborDto) {
        if (saborDto.getIdSabor() == null) {
            throw new NoSuchElementException("ID do sabor é obrigatório para atualização");
        }
        if (saborRepository.findById(saborDto.getIdSabor()).isEmpty()) {
            throw new NoSuchElementException("Sabor não existe");
        }
        Sabor sabor = saborMapper.dtoToSabor(saborDto);
        saborRepository.save(sabor);
        return sabor;
    }

    public void deletarSabor(Long id) {
        if (id == null) {
            throw new NoSuchElementException("É necessario informar o ID");
        }
        if (saborRepository.findById(id).isEmpty()) {
            throw new NoSuchElementException("Sabor não existe");
        }
        saborRepository.deleteById(id);
    }
}