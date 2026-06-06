package com.cakes.controller;

import com.cakes.controller.dto.ProdutoDto;
import com.cakes.domain.Produto;
import com.cakes.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

	@Autowired
	private ProdutoService produtoService;

	@PostMapping()
	public ResponseEntity<Produto> criarProdutos(@RequestBody @Valid ProdutoDto produtoDto) {
		return ResponseEntity.ok(produtoService.cadastrarProduto(produtoDto));
	}

	@GetMapping()
	public List<Produto> Produto() {
		return produtoService.buscarProduto();
	}

	@PutMapping()
	public Produto atualizar(@RequestBody @Valid ProdutoDto produtoDto) {
		return produtoService.atualizarProduto(produtoDto);
	}

	@DeleteMapping("{id}")
	public void deletar(@PathVariable Long id) {
		produtoService.deletarProduto(id);
	}
}