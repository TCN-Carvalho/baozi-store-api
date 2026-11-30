package com.baozistore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * Dados aceitos pela API ao criar ou atualizar um cliente.
 *
 * Este DTO separa o formato recebido em JSON da entidade que é persistida.
 *
 * @param nome nome obrigatório do cliente; não pode ser nulo, vazio ou só espaços
 * @param clienteDesde data obrigatória de cadastro, no formato ISO, por exemplo 2026-11-15
 */
public record ClienteRequest(
		@NotBlank String nome,
		@NotNull LocalDate clienteDesde) {
}
