package com.betacom.veicoli.objects;

import com.betacom.veicoli.abstracts.Veicolo;
import com.betacom.veicoli.enums.TipoVeicolo;

public class Moto extends Veicolo {
	private String targa;
	private Integer cilindrata;
	private static final String TARGA_PATTERN = "^[A-Z]{2}[0-9]{5}$";

	public Moto() {super();}
	public Moto(TipoVeicolo tipoVeicolo, Integer numeroRuote, String tipoAlimentazione, String categoria,
			String colore, String marca, Integer annoProduzione, String modello, String targa, Integer cilindrata) {
		super(tipoVeicolo, numeroRuote, tipoAlimentazione, categoria, colore, marca, annoProduzione, modello);
		this.setTarga(targa);;
		this.cilindrata = cilindrata;
	}

	public String getTarga() {
		return targa;
	}

	public void setTarga(String targa) {
		if(targa == null || !targa.matches(TARGA_PATTERN))
			throw new IllegalArgumentException("Targa formato targa non valido");
		this.targa = targa;
	}

	public Integer getCilindrata() {
		return cilindrata;
	}

	public void setCilindrata(Integer cilindrata) {
		this.cilindrata = cilindrata;
	}

	@Override
	public String toString() {
		return "Moto [targa=" + targa + ", cilindrata=" + cilindrata + ", getId()=" + getId() + ", getTipoVeicolo()="
				+ getTipoVeicolo() + ", getNumeroRuote()=" + getNumeroRuote() + ", getTipoAlimentazione()="
				+ getTipoAlimentazione() + ", getCategoria()=" + getCategoria() + ", getColore()=" + getColore()
				+ ", getMarca()=" + getMarca() + ", getAnnoProduzione()=" + getAnnoProduzione() + ", getModello()="
				+ getModello() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	
	
}
