package com.classes_pet.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PetEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String Nome;
	private double Tamanho;
	private int Nascimento;
	
	
	
	public PetEntity() {
		//
	}
	
	public PetEntity(String Nome, double Tamanho, int Nascimento) {
		this.Nome = Nome;
		this.Tamanho = Tamanho;
		this.Nascimento = Nascimento;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return Nome;
	}

	public void setNome(String nome) {
		Nome = nome;
	}

	public double getTamanho() {
		return Tamanho;
	}

	public void setTamanho(double tamanho) {
		Tamanho = tamanho;
	}

	public int getNascimento() {
		return Nascimento;
	}

	public void setNascimento(int nascimento) {
		Nascimento = nascimento;
	}
	

}