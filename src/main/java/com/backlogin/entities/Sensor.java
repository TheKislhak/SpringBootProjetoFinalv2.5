package com.backlogin.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Sensor")
public class Sensor {
	
	public Sensor() {
		super();
	}
	
	public Sensor(Long idSens, String descSens, String tipoSens) {
		super();
		this.idSens = idSens;
		this.descSens = descSens;
		this.tipoSens = tipoSens;
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idSens;
	
	@Column(nullable = false)
	private String descSens;
	
	@Column(nullable = false)
	private String tipoSens;

	public Long getIdSens() {
		return idSens;
	}

	public void setIdSens(Long idSens) {
		this.idSens = idSens;
	}

	public String getDescSens() {
		return descSens;
	}

	public void setDescSens(String descSens) {
		this.descSens = descSens;
	}

	public String getTipoSens() {
		return tipoSens;
	}

	public void setTipoSens(String tipoSens) {
		this.tipoSens = tipoSens;
	}
}
