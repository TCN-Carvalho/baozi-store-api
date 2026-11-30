package com.baozistore.repository;

import com.baozistore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acesso ao banco de dados para a entidade Produto.
 *
 * JpaRepository<Produto, Long> informa ao Spring que o repositório trabalha
 * com produtos e que o tipo do identificador é Long.
 */
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
