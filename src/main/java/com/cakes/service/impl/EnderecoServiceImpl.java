package com.cakes.service.impl;

import com.cakes.domain.Endereco;
import com.cakes.repository.EnderecoRepository;
import com.cakes.service.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EnderecoServiceImpl implements EnderecoService {

    @Autowired
    private EnderecoRepository enderecoRepository;

    public Endereco cadastrarEndereco(Endereco endereco) {
        enderecoRepository.save(endereco);
        return endereco;
    }

}
