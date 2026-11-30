package com.baozistore.repository;

import com.baozistore.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acesso ao banco de dados para a entidade Pedido.
 *
 * O Spring Data JPA fornece as operações CRUD básicas a partir desta interface.
 */
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
