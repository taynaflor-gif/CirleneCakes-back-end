package com.cakes.service.mapper;

import com.cakes.controller.dto.ProdutoDto;
import com.cakes.domain.Produto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {

    Produto produtoToDto(ProdutoDto produtoDto);

}
