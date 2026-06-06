package com.cakes.domain;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Table(name = "PEDIDO")
public class Pedido implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_pedido")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPedido;

    @Column(name = "nome_cliente")
    private String nomeCliente;

    @ManyToOne
    @JoinColumn(name = "id_endereco")
    private Endereco endereco;

    @Column(name = "forma_entrega")
    private String formaEntrega;

    @Column(name = "data_entrega")
    private OffsetDateTime dataEntrega;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "data_pedido")
    private OffsetDateTime dataPedido;

    @ManyToOne
    @JoinColumn(name = "id_audio")
    private Audio audio;

    @ManyToOne
    @JoinColumn(name = "id_imagem")
    private Imagem imagem;

    @Column(name = "telefone")
    private String telefone;

    @Column(name = "valor")
    private BigDecimal valor;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<ItemPedido> produtos;

    public Pedido() {}

    public Long getIdPedido() { return idPedido; }
    public void setIdPedido(Long idPedido) { this.idPedido = idPedido; }

    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    public String getFormaEntrega() { return formaEntrega; }
    public void setFormaEntrega(String formaEntrega) { this.formaEntrega = formaEntrega; }

    public OffsetDateTime getDataEntrega() { return dataEntrega; }
    public void setDataEntrega(OffsetDateTime dataEntrega) { this.dataEntrega = dataEntrega; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public OffsetDateTime getDataPedido() { return dataPedido; }
    public void setDataPedido(OffsetDateTime dataPedido) { this.dataPedido = dataPedido; }

    public Audio getAudio() { return audio; }
    public void setAudio(Audio audio) { this.audio = audio; }

    public Imagem getImagem() { return imagem; }
    public void setImagem(Imagem imagem) { this.imagem = imagem; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public List<ItemPedido> getProdutos() { return produtos; }

    public void setProdutos(List<ItemPedido> produtos) {
        this.produtos = produtos;
    }

}