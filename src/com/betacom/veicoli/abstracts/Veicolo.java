package com.betacom.veicoli.abstracts;

import com.betacom.veicoli.enums.TipoVeicolo;

public abstract class Veicolo {
	
	private Integer id;
	private TipoVeicolo tipoVeicolo;
	private Integer numeroRuote;
	private String tipoAlimentazione;
	private String categoria;
	private String colore;
	private String marca;
	private Integer annoProduzione;
	private String modello;
	
	   
	
	public Veicolo() {
	}


	public Veicolo(TipoVeicolo tipoVeicolo, Integer numeroRuote, String tipoAlimentazione, String categoria,
			String colore, String marca, Integer annoProduzione, String modello) {
		this.tipoVeicolo = tipoVeicolo;
		this.numeroRuote = numeroRuote;
		this.tipoAlimentazione = tipoAlimentazione;
		this.categoria = categoria;
		this.colore = colore;
		this.marca = marca;
		this.annoProduzione = annoProduzione;
		this.modello = modello;
	}


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public TipoVeicolo getTipoVeicolo() {
		return tipoVeicolo;
	}


	public void setTipoVeicolo(TipoVeicolo tipoVeicolo) {
		this.tipoVeicolo = tipoVeicolo;
	}


	public Integer getNumeroRuote() {
		return numeroRuote;
	}


	public void setNumeroRuote(Integer numeroRuote) {
		this.numeroRuote = numeroRuote;
	}


	public String getTipoAlimentazione() {
		return tipoAlimentazione;
	}


	public void setTipoAlimentazione(String tipoAlimentazione) {
		this.tipoAlimentazione = tipoAlimentazione;
	}


	public String getCategoria() {
		return categoria;
	}


	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}


	public String getColore() {
		return colore;
	}


	public void setColore(String colore) {
		this.colore = colore;
	}


	public String getMarca() {
		return marca;
	}


	public void setMarca(String marca) {
		this.marca = marca;
	}


	public Integer getAnnoProduzione() {
		return annoProduzione;
	}


	public void setAnnoProduzione(Integer annoProduzione) {
		this.annoProduzione = annoProduzione;
	}


	public String getModello() {
		return modello;
	}


	public void setModello(String modello) {
		this.modello = modello;
	}

}
