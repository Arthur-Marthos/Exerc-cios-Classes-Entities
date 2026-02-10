package com.classes_pet.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ChipEntity {

	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Long id;
	private int codigo;
	private String local;
	private String status;

	public ChipEntity() {
		//
	}

	public ChipEntity(int codigo, String local, String status) {
		this.codigo = codigo;
		this.local = local;
		this.status = status;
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

	public String getLocal() {
		return local;
	}

	public void setLocal(String local) {
		this.local = local;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}