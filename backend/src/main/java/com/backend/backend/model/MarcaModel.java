package com.backend.backend.model;

import jakarta.persistence.*;


@Entity
@Table(name="marca")
public class MarcaModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idMarca;
	
	private String nombreMarca;
	
	public MarcaModel() {}

	public MarcaModel(String nombreMarca) {
		super();
		this.nombreMarca = nombreMarca;
	}

	public int getIdMarca() {
		return idMarca;
	}

	public void setIdMarca(int idMarca) {
		this.idMarca = idMarca;
	}

	public String getNombreMarca() {
		return nombreMarca;
	}

	public void setNombreMarca(String nombreMarca) {
		this.nombreMarca = nombreMarca;
	}
	
	

}
