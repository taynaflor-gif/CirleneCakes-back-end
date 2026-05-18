package com.cakes.service.impl;

import com.cakes.controller.dto.ProdutoDto;
import com.cakes.domain.Produto;
import com.cakes.repository.ProdutoRepository;
import com.cakes.service.ProdutoService;
import com.cakes.service.mapper.ProdutoMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ProdutoMapper produtoMapper;

    public Produto criarProduto(ProdutoDto produtoDto) {
        Produto produto = produtoMapper.dtoToProduto(produtoDto);
        produtoRepository.save(produto);
        return produto;
    }

    public List<Produto> buscarProduto() {
        return produtoRepository.findAll();
    }

    public Produto atualizarProduto(ProdutoDto produtoDto) {
        if(produtoDto.getIdProduto() == null) {
            throw new NoSuchElementException("ID do produto é obrigatório para atualização");
        }
        if (produtoRepository.findById(produtoDto.getIdProduto()).isEmpty()) {
            throw new NoSuchElementException("Produto não existe");
        }
        Produto produto = produtoMapper.dtoToProduto(produtoDto);
        return produtoRepository.save(produto);
    }

    public void deletarProduto(Long id) {
        if (id == null) {
            throw new NoSuchElementException("É Necessário informar o ID");
        }
        if (produtoRepository.findById(id).isEmpty()) {
            throw new NoSuchElementException("Produto não existe");
        }
        produtoRepository.deleteById(id);
    }
}