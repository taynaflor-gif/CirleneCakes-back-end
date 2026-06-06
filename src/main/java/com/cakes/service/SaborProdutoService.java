package com.cakes.service;

import com.cakes.domain.SaborProduto;

public interface SaborProdutoService {

    public SaborProduto buscarPorProduto(Long idProduto);

    void salvarSaborProduto(SaborProduto saborProduto);

}
