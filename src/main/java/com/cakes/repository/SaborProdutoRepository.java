package com.cakes.repository;

import com.cakes.domain.SaborProduto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaborProdutoRepository extends JpaRepository<SaborProduto, Long> {

    public SaborProduto findByProduto(Long idProduto);
}
