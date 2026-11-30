package com.baozistore.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Representa um pedido feito por um cliente.
 *
 * Neste cenário, cada pedido está ligado a um único cliente e a um único
 * produto. A quantidade informa quantas unidades daquele produto foram pedidas.
 */
@Entity
@Table(name = "pedidos")
public class Pedido {

	// Identificador gerado pelo banco ao salvar o pedido.
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// Muitos pedidos podem pertencer ao mesmo cliente.
	// LAZY faz o JPA carregar os dados completos do cliente somente quando usados.
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "cliente_id", nullable = false)
	private Cliente cliente;

	// Muitos pedidos podem se referir ao mesmo produto do catálogo.
	// A coluna produto_id guarda a chave estrangeira no banco de dados.
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "produto_id", nullable = false)
	private Produto produto;

	// Número de unidades solicitadas; a validação para ser maior que zero
	// acontece no objeto PedidoRequest, antes de chegar a esta entidade.
	@Column(nullable = false)
	private Integer quantidade;

	// O JPA usa este construtor ao montar um pedido a partir do banco.
	public Pedido() {
	}

	// Constrói um pedido já associado ao cliente, ao produto e à quantidade.
	public Pedido(Cliente cliente, Produto produto, Integer quantidade) {
		this.cliente = cliente;
		this.produto = produto;
		this.quantidade = quantidade;
	}

	// Retorna o identificador gerado para o pedido.
	public Long getId() {
		return id;
	}

	// Retorna o objeto Cliente relacionado a este pedido.
	public Cliente getCliente() {
		return cliente;
	}

	// Troca o cliente associado, usado quando um pedido é atualizado.
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	// Retorna o objeto Produto relacionado a este pedido.
	public Produto getProduto() {
		return produto;
	}

	// Troca o produto associado, usado quando um pedido é atualizado.
	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	// Retorna quantas unidades do produto foram solicitadas.
	public Integer getQuantidade() {
		return quantidade;
	}

	// Altera a quantidade do pedido.
	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}
}
