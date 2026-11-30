package com.baozistore.controller;

import com.baozistore.dto.ProdutoRequest;
import com.baozistore.model.Produto;
import com.baozistore.repository.ProdutoRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Recebe as requisições HTTP de produtos.
 *
 * A rota base é /api/produtos, e o repositório faz a comunicação com o banco.
 */
@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

	// Componente que fornece as operações de persistência para Produto.
	private final ProdutoRepository produtoRepository;

	// O Spring injeta o repositório ao criar o controller.
	public ProdutoController(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}

	/**
	 * Cria um produto a partir do JSON recebido.
	 *
	 * A validação do DTO acontece antes de entrar neste método. Depois salvamos
	 * o produto e devolvemos o objeto criado com status 201.
	 *
	 * @return produto persistido e status 201 Created
	 */
	@PostMapping
	public ResponseEntity<Produto> criar(@Valid @RequestBody ProdutoRequest request) {
		Produto produto = new Produto(request.nome(), request.preco(), request.estoque());
		Produto salvo = produtoRepository.save(produto);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
	}

	/** @return todos os produtos cadastrados com status 200 OK */
	@GetMapping
	public ResponseEntity<List<Produto>> listar() {
		return ResponseEntity.ok(produtoRepository.findAll());
	}

	/**
	 * Busca um produto pelo ID presente na URL.
	 *
	 * @return 200 OK com o produto ou 404 Not Found se o ID não existir
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
		return produtoRepository.findById(id)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	/**
	 * Atualiza os dados de um produto já cadastrado.
	 *
	 * A busca impede que o PUT crie um registro novo por engano. Se não houver
	 * correspondência para o ID, a resposta será 404.
	 *
	 * @return produto atualizado com status 200, ou 404 Not Found
	 */
	@PutMapping("/{id}")
	public ResponseEntity<Produto> atualizar(
			@PathVariable Long id,
			@Valid @RequestBody ProdutoRequest request) {
		return produtoRepository.findById(id)
				.map(produto -> {
					produto.setNome(request.nome());
					produto.setPreco(request.preco());
					produto.setEstoque(request.estoque());
					return ResponseEntity.ok(produtoRepository.save(produto));
				})
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	/**
	 * Exclui um produto pelo ID.
	 *
	 * Um produto que ainda aparece em algum pedido não pode ser removido, pois
	 * isso quebraria a referência guardada no banco.
	 *
	 * @return 204 No Content quando excluído, 404 se não existir ou 409 Conflict
	 *         quando estiver relacionado a um pedido
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		if (!produtoRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		try {
			produtoRepository.deleteById(id);
		} catch (DataIntegrityViolationException exception) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}

		return ResponseEntity.noContent().build();
	}
}
