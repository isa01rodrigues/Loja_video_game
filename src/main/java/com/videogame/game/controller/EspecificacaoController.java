package com.videogame.game.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.videogame.game.model.Especificacao;
import com.videogame.game.model.Produto;
import com.videogame.game.repository.EspecificacaoRepository;

import jakarta.validation.Valid;

@RestController //Informa ao Spring que esta classe é um Controller REST. //Os métodos retornarão dados em formato JSON automaticamente.
@RequestMapping("/especifica") //Define a rota principal da API. //Exemplo: localhost:8080/produto
@CrossOrigin(origins = "*", allowedHeaders = "*") //
public class EspecificacaoController {

	@Autowired
	private EspecificacaoRepository especificacaoRepository;
	
	
	//Função reesponsavel de listar todas as informações do Banco de dados 
	@GetMapping
	public ResponseEntity<List<Especificacao>> getAll(){
		return ResponseEntity.ok(especificacaoRepository.findAll());
	}
	
	@GetMapping("/{id}") //
	public ResponseEntity<Especificacao> getById(@PathVariable Long id){
		return especificacaoRepository.findById(id) //métodos de manipulação de dados no sql
				
				//.map metodo lambda
				.map(resposta -> ResponseEntity.ok(resposta)) // resposta -> representa o objeto recuperado dentro do Optional,ResponseEntity.ok() cria uma resposta HTTP 200 (OK) e envia o objeto encontrado para o usuário
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());  //Se o Optional estiver vazio (nenhum objeto encontrado),retorna uma resposta HTTP 404 (NOT_FOUND) sem corpo na resposta.
	}
	
	@GetMapping("/descricao/{descricao}")
    public ResponseEntity<List<Especificacao>> getAllByDescricao(@PathVariable 
    String descricao){
        return ResponseEntity.ok(especificacaoRepository
            .findAllByDescricaoContainingIgnoreCase(descricao));
    }
	
	@PostMapping
	 public ResponseEntity<Especificacao> post(@Valid @RequestBody Especificacao especificacao){
		 especificacao.setIdEspecificacao(null);
		 
		 return ResponseEntity.status(HttpStatus.CREATED)
				 .body(especificacaoRepository.save(especificacao));
	 }
	
	@PutMapping
    public ResponseEntity<Especificacao> put(@Valid @RequestBody Especificacao especificacao){
        return especificacaoRepository.findById(especificacao.getIdEspecificacao())
            .map(resposta -> ResponseEntity.status(HttpStatus.CREATED)
            .body(especificacaoRepository.save(especificacao)))
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    

	
	@ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        Optional<Especificacao> especificacao = especificacaoRepository.findById(id);
        
        if(especificacao.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        
        especificacaoRepository.deleteById(id);              
    }
	
	
}
