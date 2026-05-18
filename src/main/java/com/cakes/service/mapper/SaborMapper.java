package com.cakes.service.mapper;

import com.cakes.controller.dto.ProdutoDto;
import com.cakes.controller.dto.SaborDto;
import com.cakes.domain.Produto;
import com.cakes.domain.Sabor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SaborMapper {

    Sabor dtoToSabor(SaborDto saborDto);

}
