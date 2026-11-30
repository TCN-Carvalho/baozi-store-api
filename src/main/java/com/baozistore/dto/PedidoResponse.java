package com.baozistore.dto;

/**
 * Formato JSON que a API devolve quando consulta um pedido.
 *
 * Em vez de incluir os objetos completos de Cliente e Produto, a resposta
 * mostra seus IDs. Assim o formato fica simples e evita expor relações JPA.
 *
 * @param id identificador do pedido
 * @param clienteId identificador do cliente relacionado
 * @param produtoId identificador do produto relacionado
 * @param quantidade unidades solicitadas
 */
public record PedidoResponse(Long id, Long clienteId, Long produtoId, Integer quantidade) {
}
