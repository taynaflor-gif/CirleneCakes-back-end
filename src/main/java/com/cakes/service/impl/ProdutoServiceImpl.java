package com.cakes.service.impl;

import com.cakes.controller.dto.ProdutoDto;
import com.cakes.controller.dto.SaborProdutoDto;
import com.cakes.domain.Imagem;
import com.cakes.domain.Produto;
import com.cakes.domain.Sabor;
import com.cakes.domain.SaborProduto;
import com.cakes.repository.ProdutoRepository;
import com.cakes.service.ImagemService;
import com.cakes.service.ProdutoService;
import com.cakes.service.SaborProdutoService;
import com.cakes.service.SaborService;
import com.cakes.service.mapper.ProdutoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ProdutoMapper produtoMapper;

    @Autowired
    private SaborService saborService;

    @Autowired
    private ImagemService imagemService;

    @Autowired
    SaborProdutoService saborProdutoService;

    public ProdutoDto cadastrarProduto(ProdutoDto produtoDto) {
        Produto produto = produtoMapper.dtoToProduto(produtoDto);

        produto = produtoRepository.save(produto);

        for (SaborProdutoDto saborProduto : produtoDto.getSabores()) {
            SaborProduto novoSaborProduto = new SaborProduto();
            novoSaborProduto.setProduto(produto);
            Sabor sabor = saborService.buscarSabor(saborProduto.getIdSabor());
            novoSaborProduto.setSabor(sabor);
            Imagem imagem = new Imagem();
            imagem.setImagemUrl(saborProduto.getImagemDto().getImagemUrl());
            imagem.setNomeImagem(saborProduto.getImagemDto().getNomeImagem());
            OffsetDateTime dataAtual = OffsetDateTime.now();
            imagem.setDataCriacao(dataAtual);
            novoSaborProduto.setImagem(imagem);
            imagem = imagemService.salvarImagem(imagem);
            saborProdutoService.salvarSaborProduto(novoSaborProduto);
        }

        return produtoDto;
    }

    public List<Produto> buscarProduto() {
        return produtoRepository.findAll();
    }

    public Produto buscarProduto(Long id) {
        Produto produto = produtoRepository.findById(id).orElse(null);
        if (produto == null) {
            throw new NoSuchElementException("Produto não encontrado");
        }
        return produto;
    }

    public Produto atualizarProduto(ProdutoDto produtoDto) {
        if (produtoDto.getIdProduto() == null) {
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