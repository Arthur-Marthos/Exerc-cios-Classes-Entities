package com.classes_pet.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class VacinacaoEntity {
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Long id;
	private int codigo;
	private String Validade;
	private String Periodo;
	
	public VacinacaoEntity() {
		//
	}
	
	public VacinacaoEntity(int codigo, String Validade, String Periodo) {
		this.codigo = codigo;
		this.Validade = Validade;
		this.Periodo = Periodo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getValidade() {
		return Validade;
	}

	public void setValidade(String validade) {
		Validade = validade;
	}

	public String getPeriodo() {
		return Periodo;
	}

	public void setPeriodo(String periodo) {
		Periodo = periodo;
	}
	
	
}