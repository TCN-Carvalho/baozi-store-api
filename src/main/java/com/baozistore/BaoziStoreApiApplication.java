package com.baozistore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe que inicia a aplicação Baozi Store.
 *
 * A anotação @SpringBootApplication ativa a configuração automática do Spring,
 * encontra os componentes do projeto e prepara a aplicação web.
 */
@SpringBootApplication
public class BaoziStoreApiApplication {

	/**
	 * Ponto de entrada executado quando iniciamos a aplicação.
	 *
	 * O SpringApplication cria o contexto do Spring e mantém a API pronta para
	 * receber requisições HTTP.
	 */
	public static void main(String[] args) {
		SpringApplication.run(BaoziStoreApiApplication.class, args);
	}

}
