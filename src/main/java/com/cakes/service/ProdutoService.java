package com.cakes.service;

import com.cakes.controller.dto.ProdutoDto;
import com.cakes.domain.Produto;

import java.util.List;

public interface ProdutoService {
	
	public Produto criarProduto(ProdutoDto produtoDto);

	public List<Produto> buscarProduto();
	
	public Produto atualizarProduto(ProdutoDto produtoDto);
	
	public void deletarProduto(Long id);
}
