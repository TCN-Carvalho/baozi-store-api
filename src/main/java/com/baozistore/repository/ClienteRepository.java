package com.baozistore.repository;

import com.baozistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acesso ao banco de dados para a entidade Cliente.
 *
 * Ao estender JpaRepository, esta interface recebe operações prontas como
 * salvar, buscar por ID, listar todos e excluir, sem precisar implementá-las.
 */
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
