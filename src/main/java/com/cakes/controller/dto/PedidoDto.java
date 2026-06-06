package com.cakes.controller.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

public class PedidoDto {

    @NotBlank(message = "Nome do cliente é obrigatório")
    @Size(max = 200, message = "Nome do cliente deve ter no máximo 200 caracteres")
    private String nomeCliente;

    private EnderecoDto endereco;

    private String formaEntrega;

    @NotNull(message = "Data de entrega é obrigatória")
    @Future(message = "Data de entrega deve ser no futuro")
    private OffsetDateTime dataEntrega;

    private String descricao;

    @NotBlank(message = "Telefone é obrigatório")
    @Size(max = 15, message = "Telefone deve ter no máximo 15 caracteres")
    private String telefone;

    private BigDecimal valor;

    private Long idAudio;
    private Long idImagem;

    @NotEmpty(message = "Pedido deve ter ao menos um produto")
    @Valid
    private List<ItemPedidoDto> produtos;

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public EnderecoDto getEndereco() {
        return endereco;
    }

    public void setEndereco(EnderecoDto endereco) {
        this.endereco = endereco;
    }

    public String getFormaEntrega() {
        return formaEntrega;
    }

    public void setFormaEntrega(String formaEntrega) {
        this.formaEntrega = formaEntrega;
    }

    public OffsetDateTime getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(OffsetDateTime dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Long getIdAudio() {
        return idAudio;
    }

    public void setIdAudio(Long idAudio) {
        this.idAudio = idAudio;
    }

    public Long getIdImagem() {
        return idImagem;
    }

    public void setIdImagem(Long idImagem) {
        this.idImagem = idImagem;
    }

    public List<ItemPedidoDto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<ItemPedidoDto> produtos) {
        this.produtos = produtos;
    }
}