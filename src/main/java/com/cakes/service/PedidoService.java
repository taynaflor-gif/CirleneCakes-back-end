package com.cakes.service;

import com.cakes.controller.dto.PedidoDto;
import com.cakes.domain.Pedido;

import java.util.List;

public interface PedidoService {

    Pedido criarPedido(PedidoDto dto);

    List<Pedido> listarPedidos();

    Pedido buscarPedido(Long id);

    List<Pedido> buscarPedidoCliente(String nomeCliente);

}
