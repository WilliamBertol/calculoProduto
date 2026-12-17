package br.com.calculoproduto.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Autenticacao implements Serializable {

	private static final long serialVersionUID = 1L;

	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="idAutenticacao")
	private Integer idAutenticacao;
	
	private String senha;

	public Integer getIdAutenticacao() {
		return idAutenticacao;
	}

	public void setIdAutenticacao(Integer idAutenticacao) {
		this.idAutenticacao = idAutenticacao;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}
}
