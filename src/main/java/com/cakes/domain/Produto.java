package com.cakes.domain;

import com.cakes.domain.enums.UnidadeMedida;
import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "PRODUTO")
public class Produto implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "id_produto")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idProduto;

	@Column(name = "nome_produto")
	private String nomeProduto;

	@Column(name = "valor_produto")
	private BigDecimal valorProduto;

	@Enumerated(EnumType.STRING)
	@Column(name = "unidade_medida")
	private UnidadeMedida unidadeMedida;

	@ManyToMany
	@JoinTable(name = "PRODUTO_SABOR", joinColumns = @JoinColumn(name = "id_produto"), inverseJoinColumns = @JoinColumn(name = "id_sabor"))
	private List<Sabor> sabores;

	public Produto() {
	}

	public Produto(Long idProduto, String nomeProduto, BigDecimal valorProduto, UnidadeMedida unidadeMedida) {
		this.idProduto = idProduto;
		this.nomeProduto = nomeProduto;
		this.valorProduto = valorProduto;
		this.unidadeMedida = unidadeMedida;
	}

	public Long getIdProduto() {
		return idProduto;
	}

	public void setIdProduto(Long idProduto) {
		this.idProduto = idProduto;
	}

	public String getNomeProduto() {
		return nomeProduto;
	}

	public void setNomeProduto(String nomeProduto) {
		this.nomeProduto = nomeProduto;
	}

	public BigDecimal getValorProduto() {
		return valorProduto;
	}

	public void setValorProduto(BigDecimal valorProduto) {
		this.valorProduto = valorProduto;
	}

	public UnidadeMedida getUnidadeMedida() {
		return unidadeMedida;
	}

	public void setUnidadeMedida(UnidadeMedida unidadeMedida) {
		this.unidadeMedida = unidadeMedida;
	}

	public List<Sabor> getSabores() {
		return sabores;
	}

	public void setSabores(List<Sabor> sabores) {
		this.sabores = sabores;
	}
}