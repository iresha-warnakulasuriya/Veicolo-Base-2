package com.betacom.veicoli.objects;

import com.betacom.veicoli.abstracts.Veicolo;
import com.betacom.veicoli.enums.TipoVeicolo;

public class Macchina extends Veicolo{
	private String targa;   // deve essere univoca
	private Integer cilindrata;
	private Integer numeroPorte;
	private static final String TARGA_PATTERN = "^[A-Z]{2}[0-9]{3}[A-Z]{2}$";

	public Macchina() {super();}
	
	public Macchina(TipoVeicolo tipoVeicolo, Integer numeroRuote, String tipoAlimentazione,
			String categoria, String colore, String marca, Integer annoProduzione, String modello, String targa, Integer cilindrata, Integer numeroPorte) {
		super(tipoVeicolo, numeroRuote, tipoAlimentazione, categoria, colore, marca, annoProduzione, modello);
		this.setTarga(targa);
		this.cilindrata = cilindrata;
		this.numeroPorte = numeroPorte;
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

	public Integer getNumeroPorte() {
		return numeroPorte;
	}

	public void setNumeroPorte(Integer numeroPorte) {
		this.numeroPorte = numeroPorte;
	}

	@Override
	public String toString() {
		return "Macchina [targa=" + targa + ", cilindrata=" + cilindrata + ", numeroPorte=" + numeroPorte + ", getId()="
				+ getId() + ", getTipoVeicolo()=" + getTipoVeicolo() + ", getNumeroRuote()=" + getNumeroRuote()
				+ ", getTipoAlimentazione()=" + getTipoAlimentazione() + ", getCategoria()=" + getCategoria()
				+ ", getColore()=" + getColore() + ", getMarca()=" + getMarca() + ", getAnnoProduzione()="
				+ getAnnoProduzione() + ", getModello()=" + getModello() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
}
