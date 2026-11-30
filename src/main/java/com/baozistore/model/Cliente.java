package com.baozistore.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 * Representa um cliente cadastrado na Baozi Store.
 *
 * O Hibernate, que implementa o JPA, usa esta classe para guardar e recuperar
 * informações da tabela "clientes" no banco de dados.
 */
@Entity
@Table(name = "clientes")
public class Cliente {

	// Identificador gerado pelo banco quando um novo cliente é salvo.
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// O nome é obrigatório no banco; a validação do JSON também é feita no DTO.
	@Column(nullable = false)
	private String nome;

	// Data em que o cliente foi cadastrado, armazenada como uma data sem horário.
	@Column(name = "cliente_desde", nullable = false)
	private LocalDate clienteDesde;

	// O JPA precisa de um construtor vazio para criar objetos ao ler o banco.
	public Cliente() {
	}

	// Construtor usado pela aplicação quando recebe os dados de um novo cliente.
	public Cliente(String nome, LocalDate clienteDesde) {
		this.nome = nome;
		this.clienteDesde = clienteDesde;
	}

	// O ID é consultado, mas não alterado manualmente, pois é gerado pelo banco.
	public Long getId() {
		return id;
	}

	// Retorna o nome que será enviado na resposta da API.
	public String getNome() {
		return nome;
	}

	// Atualiza o nome, por exemplo, durante uma requisição PUT.
	public void setNome(String nome) {
		this.nome = nome;
	}

	// Retorna a data de cadastro do cliente.
	public LocalDate getClienteDesde() {
		return clienteDesde;
	}

	// Atualiza a data de cadastro quando os dados do cliente são alterados.
	public void setClienteDesde(LocalDate clienteDesde) {
		this.clienteDesde = clienteDesde;
	}
}
