package com.baozistore.controller;

import com.baozistore.dto.ClienteRequest;
import com.baozistore.model.Cliente;
import com.baozistore.repository.ClienteRepository;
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
 * Recebe as requisições HTTP relacionadas a clientes e chama o repositório.
 *
 * Todas as rotas desta classe começam com /api/clientes. O Spring converte
 * automaticamente objetos Java para JSON nas respostas.
 */
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

	// Dependência usada para consultar e salvar clientes no banco.
	private final ClienteRepository clienteRepository;

	// O Spring entrega o repositório pronto pelo construtor (injeção de dependência).
	public ClienteController(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	/**
	 * Cadastra um cliente usando os dados enviados no corpo JSON.
	 *
	 * @Valid pede ao Spring para conferir as regras de ClienteRequest antes
	 *        de criar a entidade.
	 * @return cliente salvo com status 201 Created
	 */
	@PostMapping
	public ResponseEntity<Cliente> criar(@Valid @RequestBody ClienteRequest request) {
		Cliente cliente = new Cliente(request.nome(), request.clienteDesde());
		Cliente salvo = clienteRepository.save(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
	}

	/**
	 * Busca todos os clientes cadastrados.
	 *
	 * @return lista de clientes com status 200 OK; a lista pode estar vazia
	 */
	@GetMapping
	public ResponseEntity<List<Cliente>> listar() {
		return ResponseEntity.ok(clienteRepository.findAll());
	}

	/**
	 * Procura um cliente usando o ID informado na URL.
	 *
	 * @return 200 OK e o cliente quando encontrado, ou 404 Not Found
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
		return clienteRepository.findById(id)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	/**
	 * Atualiza nome e data de cadastro de um cliente existente.
	 *
	 * Primeiro buscamos o registro: assim evitamos criar um cliente novo quando
	 * a URL aponta para um ID que não existe.
	 *
	 * @return 200 OK com o registro atualizado, ou 404 Not Found
	 */
	@PutMapping("/{id}")
	public ResponseEntity<Cliente> atualizar(
			@PathVariable Long id,
			@Valid @RequestBody ClienteRequest request) {
		return clienteRepository.findById(id)
				.map(cliente -> {
					cliente.setNome(request.nome());
					cliente.setClienteDesde(request.clienteDesde());
					return ResponseEntity.ok(clienteRepository.save(cliente));
				})
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	/**
	 * Exclui um cliente existente.
	 *
	 * A verificação inicial diferencia um ID inexistente de um erro ao excluir.
	 * Se algum pedido ainda usar este cliente, a chave estrangeira impede a
	 * exclusão e a API responde 409 Conflict.
	 *
	 * @return 204 No Content quando excluído, 404 se não existir ou 409 se
	 *         ainda estiver relacionado a um pedido
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		if (!clienteRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		try {
			clienteRepository.deleteById(id);
		} catch (DataIntegrityViolationException exception) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}

		return ResponseEntity.noContent().build();
	}
}
