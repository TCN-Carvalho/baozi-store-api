package com.baozistore.controller;

import com.baozistore.dto.PedidoRequest;
import com.baozistore.dto.PedidoResponse;
import com.baozistore.model.Cliente;
import com.baozistore.model.Pedido;
import com.baozistore.model.Produto;
import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.PedidoRepository;
import com.baozistore.repository.ProdutoRepository;
import jakarta.validation.Valid;
import java.util.List;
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
 * Gerencia as operações HTTP de pedidos.
 *
 * Um pedido precisa referenciar um cliente e um produto existentes. Por isso,
 * este controller consulta os três repositórios para validar e salvar os dados.
 */
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

	// Repositório usado para gravar e buscar os pedidos.
	private final PedidoRepository pedidoRepository;

	// Repositórios usados para localizar as relações escolhidas no JSON.
	private final ClienteRepository clienteRepository;
	private final ProdutoRepository produtoRepository;

	// O Spring injeta os repositórios necessários ao criar este controller.
	public PedidoController(
			PedidoRepository pedidoRepository,
			ClienteRepository clienteRepository,
			ProdutoRepository produtoRepository) {
		this.pedidoRepository = pedidoRepository;
		this.clienteRepository = clienteRepository;
		this.produtoRepository = produtoRepository;
	}

	/**
	 * Cria um pedido usando os IDs de cliente e produto enviados no JSON.
	 *
	 * Primeiro verificamos se as duas referências existem. Não salvamos um
	 * pedido incompleto, porque as chaves estrangeiras são obrigatórias.
	 *
	 * @return pedido salvo com status 201 Created, ou 404 se uma referência
	 *         não existir
	 */
	@PostMapping
	public ResponseEntity<PedidoResponse> criar(@Valid @RequestBody PedidoRequest request) {
		var clienteEncontrado = clienteRepository.findById(request.clienteId());
		var produtoEncontrado = produtoRepository.findById(request.produtoId());
		if (clienteEncontrado.isEmpty() || produtoEncontrado.isEmpty()) {
			return ResponseEntity.notFound().build();
		}

		Cliente cliente = clienteEncontrado.orElseThrow();
		Produto produto = produtoEncontrado.orElseThrow();
		Pedido pedido = new Pedido(cliente, produto, request.quantidade());
		Pedido salvo = pedidoRepository.save(pedido);
		return ResponseEntity.status(HttpStatus.CREATED).body(paraResposta(salvo));
	}

	/**
	 * Lista os pedidos e transforma cada entidade no formato JSON público.
	 *
	 * A conversão evita devolver diretamente os objetos Cliente e Produto
	 * relacionados dentro de cada pedido.
	 *
	 * @return lista de pedidos com status 200 OK
	 */
	@GetMapping
	public ResponseEntity<List<PedidoResponse>> listar() {
		List<PedidoResponse> pedidos = pedidoRepository.findAll().stream()
				.map(this::paraResposta)
				.toList();
		return ResponseEntity.ok(pedidos);
	}

	/**
	 * Busca um pedido pelo ID e converte o resultado para PedidoResponse.
	 *
	 * @return pedido com status 200 OK, ou 404 Not Found
	 */
	@GetMapping("/{id}")
	public ResponseEntity<PedidoResponse> buscarPorId(@PathVariable Long id) {
		return pedidoRepository.findById(id)
				.map(pedido -> ResponseEntity.ok(paraResposta(pedido)))
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	/**
	 * Atualiza um pedido existente e suas referências.
	 *
	 * Além do pedido, confirmamos que os novos IDs de cliente e produto também
	 * existem. Se qualquer um dos três registros estiver ausente, retornamos 404.
	 *
	 * @return pedido atualizado com status 200 OK, ou 404 Not Found
	 */
	@PutMapping("/{id}")
	public ResponseEntity<PedidoResponse> atualizar(
			@PathVariable Long id,
			@Valid @RequestBody PedidoRequest request) {
		var pedidoEncontrado = pedidoRepository.findById(id);
		var clienteEncontrado = clienteRepository.findById(request.clienteId());
		var produtoEncontrado = produtoRepository.findById(request.produtoId());
		if (pedidoEncontrado.isEmpty()
				|| clienteEncontrado.isEmpty()
				|| produtoEncontrado.isEmpty()) {
			return ResponseEntity.notFound().build();
		}

		Pedido pedido = pedidoEncontrado.orElseThrow();
		pedido.setCliente(clienteEncontrado.orElseThrow());
		pedido.setProduto(produtoEncontrado.orElseThrow());
		pedido.setQuantidade(request.quantidade());
		return ResponseEntity.ok(paraResposta(pedidoRepository.save(pedido)));
	}

	/**
	 * Exclui um pedido pelo ID.
	 *
	 * Pedido não é referenciado por outra entidade neste modelo, então basta
	 * verificar se existe antes de remover.
	 *
	 * @return 204 No Content se removido, ou 404 Not Found se não existir
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		if (!pedidoRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		pedidoRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	/**
	 * Converte a entidade JPA para o formato simples exposto pela API.
	 *
	 * @param pedido entidade carregada ou salva pelo repositório
	 * @return resposta contendo o ID do pedido, os IDs relacionados e a quantidade
	 */
	private PedidoResponse paraResposta(Pedido pedido) {
		return new PedidoResponse(
				pedido.getId(),
				pedido.getCliente().getId(),
				pedido.getProduto().getId(),
				pedido.getQuantidade());
	}
}
