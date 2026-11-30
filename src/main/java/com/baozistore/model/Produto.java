package com.baozistore.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

/**
 * Representa um produto que pode ser vendido pela Baozi Store.
 *
 * Cada objeto desta classe corresponde a uma linha da tabela "produtos".
 */
@Entity
@Table(name = "produtos")
public class Produto {

	// Identificador gerado automaticamente pelo banco de dados.
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// Nome que identifica o produto no catálogo.
	@Column(nullable = false)
	private String nome;

	// BigDecimal evita os erros de arredondamento comuns em números decimais.
	// A coluna permite até 10 dígitos, sendo 2 deles reservados para os centavos.
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal preco;

	// Informa se o produto está disponível para venda no estoque.
	@Column(nullable = false)
	private Boolean estoque;

	// Construtor vazio exigido pelo JPA para carregar produtos do banco.
	public Produto() {
	}

	// Construtor prático para criar um produto com seus dados principais.
	public Produto(String nome, BigDecimal preco, Boolean estoque) {
		this.nome = nome;
		this.preco = preco;
		this.estoque = estoque;
	}

	// O ID é criado pelo banco, então não há um setter público para ele.
	public Long getId() {
		return id;
	}

	// Retorna o nome do produto.
	public String getNome() {
		return nome;
	}

	// Permite alterar o nome ao atualizar o produto.
	public void setNome(String nome) {
		this.nome = nome;
	}

	// Retorna o preço do produto.
	public BigDecimal getPreco() {
		return preco;
	}

	// Atualiza o preço do produto.
	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	// Informa se o produto está disponível para venda.
	public Boolean getEstoque() {
		return estoque;
	}

	// Atualiza a disponibilidade do produto no estoque.
	public void setEstoque(Boolean estoque) {
		this.estoque = estoque;
	}
}
