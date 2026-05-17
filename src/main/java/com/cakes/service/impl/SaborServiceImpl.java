package com.cakes.service.impl;

import com.cakes.domain.Sabor;
import com.cakes.repository.SaborRepository;
import com.cakes.service.SaborService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaborServiceImpl implements SaborService {

    @Autowired
    private SaborRepository saborRepository;

    public Sabor criarSabor(Sabor sabor) {
        saborRepository.save(sabor);
        return sabor;
    }

    public List<Sabor> listarSabores() {
        return saborRepository.findAll();
    }

    public Sabor atualizarSabor(Sabor sabor) {
        if (saborRepository.findById(sabor.getId_sabor()).isEmpty()) {
            throw new EntityNotFoundException("Sabor não existe");
        }
        return saborRepository.save(sabor);
    }

    public void deletarSabor(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("É necessario informar o ID");
        }
        if (saborRepository.findById(id).isEmpty()) {
            throw new EntityNotFoundException("Sabor não existe");
        }
        saborRepository.deleteById(id);
    }
}