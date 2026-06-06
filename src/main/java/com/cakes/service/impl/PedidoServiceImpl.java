package com.cakes.service.impl;

import com.cakes.controller.dto.ItemPedidoDto;
import com.cakes.controller.dto.PedidoDto;
import com.cakes.domain.*;
import com.cakes.domain.enums.FormaEntrega;
import com.cakes.repository.PedidoProdutoRepository;
import com.cakes.repository.PedidoRepository;
import com.cakes.service.EnderecoService;
import com.cakes.service.PedidoService;
import com.cakes.service.ProdutoService;
import com.cakes.service.SaborProdutoService;
import org.mapstruct.ap.shaded.freemarker.template.utility.NullArgumentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class PedidoServiceImpl implements PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private EnderecoService enderecoService;

    @Autowired
    private PedidoProdutoRepository pedidoProdutoRepository;
    @Autowired
    private SaborProdutoService saborProdutoService;

    public Pedido criarPedido(PedidoDto dto) {

        Pedido pedido = new Pedido();
        pedido.setNomeCliente(dto.getNomeCliente());
        pedido.setTelefone(dto.getTelefone());
        pedido.setFormaEntrega(dto.getFormaEntrega());
        pedido.setDataEntrega(dto.getDataEntrega());
        pedido.setDescricao(dto.getDescricao());
        pedido.setDataPedido(OffsetDateTime.now());

        dto.setValor(BigDecimal.ZERO);

        for (ItemPedidoDto produto : dto.getProdutos()) {
            BigDecimal valor = produto.getValorUnitario().multiply(BigDecimal.valueOf(produto.getQuantidade()));
            dto.setValor(dto.getValor().add(valor));
        }

        pedido.setValor(dto.getValor());

        if (dto.getFormaEntrega().equals(FormaEntrega.ENTREGA.getFormaEntrega())) {
            Endereco endereco = new Endereco();
            endereco.setCidade(dto.getEndereco().getCidade());
            endereco.setBairro(dto.getEndereco().getBairro());
            endereco.setNumero(dto.getEndereco().getNumero());
            endereco.setLogradouro(dto.getEndereco().getLogradouro());
            enderecoService.cadastrarEndereco(endereco);
        }

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        for(ItemPedidoDto item: dto.getProdutos()) {
            ItemPedido itemPedido = new ItemPedido();
            itemPedido.setValorUnitario(itemPedido.getValorUnitario());
            itemPedido.setPedido(pedidoSalvo);
            itemPedido.setQuantidade(itemPedido.getQuantidade());
            SaborProduto saborProduto = saborProdutoService.buscarPorProduto(item.getIdProduto());
            itemPedido.setSaborProduto(saborProduto);
            pedidoProdutoRepository.save(itemPedido);
        }

        return pedidoSalvo;

    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPedido(Long id) {
        if(id == null) {
            throw new NullArgumentException("Necessário informar o id");
        }
        return  pedidoRepository.findById(id).orElse(null);
    }

    public List<Pedido> buscarPedidoCliente(String nomeCliente) {
        if(nomeCliente == null || nomeCliente.isEmpty()) {
            throw new NullArgumentException("Necessário informar o id");
        }
        return  pedidoRepository.findPedidoByNomeCliente(nomeCliente);
    }



}
