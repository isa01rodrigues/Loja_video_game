package com.videogame.game.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.videogame.game.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{

	// Criação da interface do repositório da entidade .
    // "extends JpaRepository<Postagem, Long>" significa:
    // Postagem → entidade que será manipulada no banco.
    // Long → tipo do atributo da chave primária (id) da entidade.
    // Ao herdar JpaRepository, métodos já são criados automaticamente:
	
	
	 public List<Produto> findAllByNomeContainingIgnoreCase(String nome); 
	 
	public List<Produto>  findByValor(Double valor);
}
