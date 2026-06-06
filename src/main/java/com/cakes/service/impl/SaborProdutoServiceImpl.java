package com.cakes.service.impl;


import com.cakes.domain.SaborProduto;
import com.cakes.repository.SaborProdutoRepository;
import com.cakes.service.SaborProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SaborProdutoServiceImpl implements SaborProdutoService {

    @Autowired
    private SaborProdutoRepository saborProdutoRepository;

    public void salvarSaborProduto(SaborProduto saborProduto) {
        saborProdutoRepository.save(saborProduto);
    }

    public SaborProduto buscarPorProduto(Long idProduto) {
        return saborProdutoRepository.findByProduto(idProduto);
    }

}
