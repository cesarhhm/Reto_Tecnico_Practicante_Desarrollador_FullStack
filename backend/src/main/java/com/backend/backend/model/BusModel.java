package com.backend.backend.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;


@Entity
@Table(name="bus")
public class BusModel {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idBus;
	
	private int numeroBus;
	private String placaBus;
	private LocalDateTime fechaCreacionBus;
	private String caracteristicaBus;
	
	@ManyToOne
	@JoinColumn(name="idMarca") 
	private MarcaModel marca;
	
	private int estadoBus;
	
	public BusModel() {}

	public BusModel(int numeroBus, String placaBus, LocalDateTime fechaCreacionBus, String caracteristicaBus, MarcaModel marca,
			int estadoBus) {
		super();
		this.numeroBus = numeroBus;
		this.placaBus = placaBus;
		this.fechaCreacionBus = fechaCreacionBus;
		this.caracteristicaBus = caracteristicaBus;
		this.marca = marca;
		this.estadoBus = estadoBus;
	}

	public int getIdBus() {
		return idBus;
	}

	public void setIdBus(int idBus) {
		this.idBus = idBus;
	}

	public int getNumeroBus() {
		return numeroBus;
	}

	public void setNumeroBus(int numeroBus) {
		this.numeroBus = numeroBus;
	}

	public String getPlacaBus() {
		return placaBus;
	}

	public void setPlacaBus(String placaBus) {
		this.placaBus = placaBus;
	}

	public LocalDateTime getFechaCreacionBus() {
		return fechaCreacionBus;
	}

	public void setFechaCreacionBus(LocalDateTime fechaCreacionBus) {
		this.fechaCreacionBus = fechaCreacionBus;
	}

	public String getCaracteristicaBus() {
		return caracteristicaBus;
	}

	public void setCaracteristicaBus(String caracteristicaBus) {
		this.caracteristicaBus = caracteristicaBus;
	}

	public MarcaModel getMarca() {
		return marca;
	}

	public void setMarca(MarcaModel marca) {
		this.marca = marca;
	}

	public int getEstadoBus() {
		return estadoBus;
	}

	public void setEstadoBus(int estadoBus) {
		this.estadoBus = estadoBus;
	}
	
	
	
}
