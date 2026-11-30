package com.baozistore.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * Dados aceitos pela API ao criar ou atualizar um produto.
 *
 * As anotações de validação são verificadas pelo Spring quando o controller
 * recebe o JSON marcado com @Valid.
 *
 * @param nome nome obrigatório do produto
 * @param preco preço obrigatório e igual ou superior a 0,01
 * @param estoque indicação obrigatória de disponibilidade para venda
 */
public record ProdutoRequest(
		@NotBlank String nome,
		@NotNull @DecimalMin("0.01") BigDecimal preco,
		@NotNull Boolean estoque) {
}
