package com.backlogin.entities;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Talhoes")
public class Talhoes {
	
	public Talhoes() {
		super();
	}
	
	public Talhoes(Long idTalhao, Long idSens, String nomeTalhao, String cultura, String variedade, String estagioIni, Date dataPlantio, Date dataColheita, String notasAdicionais) {
		super();
		this.idTalhao = idTalhao;
		this.idSens = idSens;
		this.nomeTalhao = nomeTalhao;
		this.cultura = cultura;
		this.variedade = variedade;
		this.estagioIni = estagioIni;
		this.dataPlantio = dataPlantio;
		this.dataColheita = dataColheita;
		this.notasAdicionais = notasAdicionais;
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idTalhao;
	
	@Column(nullable = false)
	private Long idSens;
	
	@Column(unique = true, nullable = false)
	private String nomeTalhao;
	
	@Column(unique = true, nullable = false)
	private String cultura;
	
	@Column(unique = true, nullable = false)
	private String variedade;
	
	@Column(unique = true, nullable = false)
	private String estagioIni;
	
	@Column(unique = true, nullable = false)
	private Date dataPlantio;
	
	@Column(unique = true, nullable = false)
	private Date dataColheita;
	
	@Column(unique = true, nullable = true)
	private String notasAdicionais;
	
	public Long getIdTalhao() {
		return idTalhao;
	}

	public void setIdTalhao(Long idTalhao) {
		this.idTalhao = idTalhao;
	}

	public Long getIdSens() {
		return idSens;
	}

	public void setIdSens(Long idSens) {
		this.idSens = idSens;
	}

	public String getNomeTalhao() {
		return nomeTalhao;
	}

	public void setNomeTalhao(String nomeTalhao) {
		this.nomeTalhao = nomeTalhao;
	}

	public String getCultura() {
		return cultura;
	}

	public void setCultura(String cultura) {
		this.cultura = cultura;
	}

	public String getVariedade() {
		return variedade;
	}

	public void setVariedade(String variedade) {
		this.variedade = variedade;
	}

	public String getEstagioIni() {
		return estagioIni;
	}

	public void setEstagioIni(String estagioIni) {
		this.estagioIni = estagioIni;
	}

	public Date getDataPlantio() {
		return dataPlantio;
	}

	public void setDataPlantio(Date dataPlantio) {
		this.dataPlantio = dataPlantio;
	}

	public Date getDataColheita() {
		return dataColheita;
	}

	public void setDataColheita(Date dataColheita) {
		this.dataColheita = dataColheita;
	}

	public String getNotasAdicionais() {
		return notasAdicionais;
	}

	public void setNotasAdicionais(String notasAdicionais) {
		this.notasAdicionais = notasAdicionais;
	}
}
