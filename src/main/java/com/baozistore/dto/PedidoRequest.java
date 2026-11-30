package com.baozistore.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Dados que o cliente da API envia para criar ou atualizar um pedido.
 *
 * O JSON contém os IDs das entidades relacionadas; o controller usa esses IDs
 * para buscar Cliente e Produto antes de salvar o Pedido.
 *
 * @param clienteId identificador obrigatório de um cliente já cadastrado
 * @param produtoId identificador obrigatório de um produto já cadastrado
 * @param quantidade quantidade obrigatória e maior que zero
 */
public record PedidoRequest(
		@NotNull Long clienteId,
		@NotNull Long produtoId,
		@NotNull @Positive Integer quantidade) {
}
