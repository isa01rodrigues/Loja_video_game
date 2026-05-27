package com.videogame.game.model;


import java.util.List;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Entity  //erá utilizada para gerar uma tabela no Banco de dados da aplicação
@Table(name = "tb_produtos")
public class Produto {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //gera IDs automaticamente
	private Long id;
	
	@NotBlank (message = "O atributo nome é Obrigatório!")  //
	@Size(min = 5, max = 100, message = "O nome atribuido ao jogo pode ter até 100 caracteres")
    private String nome;

    @NotNull (message = "Informe o valor do Jogo!!")
    private Double valor;

    @NotBlank
    @Size(min = 5, max = 50, message = "O nome do console pode ter até 50 caracteres ")
    private String consoleCompativel;

    @NotNull (message = "Informe a quantidade do Estoque!")
    private Integer estoque;
    
    //Relacionamneto 
    
   
    @ManyToOne
    @JoinColumn(name = "especificacao_id")
    @JsonIgnoreProperties("produtos")
    private Especificacao especificacao;

  
    
    //GET E SET

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public String getConsoleCompativel() {
		return consoleCompativel;
	}

	public void setConsoleCompativel(String consoleCompativel) {
		this.consoleCompativel = consoleCompativel;
	}

	public Integer getEstoque() {
		return estoque;
	}

	public void setEstoque(Integer estoque) {
		this.estoque = estoque;
	}

	public Especificacao getEspecificacao() {
		return especificacao;
	}

	public void setEspecificacao(Especificacao especificacao) {
		this.especificacao = especificacao;
	}

	

    


}
