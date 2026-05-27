package com.videogame.game.model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity  //erá utilizada para gerar uma tabela no Banco de dados da aplicação
@Table(name = "tb_especificacoes")
public class Especificacao {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //gera IDs automaticamente
	private Long idEspecificacao;
	
	  @NotNull  (message = "Qual foi a data de Lançamento ?")
	    private LocalDate anoLancamento;

	    @NotBlank  (message = "Informe a descrição do Jogo!")
	    @Size(min = 5, max = 500, message = "A descrição pode ter até 500 caracteres ")
	    private String descricao;
	    
	    //Relacionamento
	    
	    @OneToMany(fetch = FetchType.LAZY, mappedBy = "especificacao", cascade = CascadeType.REMOVE)
	    @JsonIgnoreProperties (value = "especificacao", allowSetters = true)
	    private List<Produto> produtos;
	    
	    
	    //GET E SET

		public Long getIdEspecificacao() {
			return idEspecificacao;
		}

		public void setIdEspecificacao(Long idEspecificacao) {
			this.idEspecificacao = idEspecificacao;
		}

		public LocalDate getAnoLancamento() {
			return anoLancamento;
		}

		public void setAnoLancamento(LocalDate anoLancamento) {
			this.anoLancamento = anoLancamento;
		}

		public String getDescricao() {
			return descricao;
		}

		public void setDescricao(String descricao) {
			this.descricao = descricao;
		}

		public List<Produto> getProdutos() {
			return produtos;
		}

		public void setProdutos(List<Produto> produtos) {
			this.produtos = produtos;
		}
	    
	    
	

}
