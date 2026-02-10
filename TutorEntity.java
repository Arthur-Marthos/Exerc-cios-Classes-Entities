package com.classes_pet.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TutorEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String Nome;
	private double Nascimento;
	
	public TutorEntity() {
		//
	}
	
	public TutorEntity(String Nome, double Nascimento) {
		this.Nome = Nome;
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

	public double getNascimento() {
		return Nascimento;
	}

	public void setNascimento(double nascimento) {
		Nascimento = nascimento;
	}
}