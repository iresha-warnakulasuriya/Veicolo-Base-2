package com.betacom.veicoli.objects;

import com.betacom.veicoli.abstracts.Veicolo;
import com.betacom.veicoli.enums.TipoVeicolo;

public class Bici extends Veicolo{
	private Integer numeroMarce;
	private String tipoFreno; // tamburo, disco
	private String tipoSospenzione; // senza, mono, bi
	private Boolean piegevole;
	
	public Bici() {super();}
	
	public Bici(TipoVeicolo tipoVeicolo, Integer numeroRuote, String tipoAlimentazione, String categoria,
			String colore, String marca, Integer annoProduzione, String modello, Integer numeroMarce, String tipoFreno, String tipoSospenzione, Boolean piegevole) {
		super(tipoVeicolo, numeroRuote, tipoAlimentazione, categoria, colore, marca, annoProduzione, modello);
		this.numeroMarce = numeroMarce;
		this.tipoFreno = tipoFreno;
		this.tipoSospenzione = tipoSospenzione;
		this.piegevole = piegevole; 
	}

	public Integer getNumeroMarce() {
		return numeroMarce;
	}

	public void setNumeroMarce(Integer numeroMarce) {
		this.numeroMarce = numeroMarce;
	}

	public String getTipoFreno() {
		return tipoFreno;
	}

	public void setTipoFreno(String tipoFreno) {
		this.tipoFreno = tipoFreno;
	}

	public String getTipoSospenzione() {
		return tipoSospenzione;
	}

	public void setTipoSospenzione(String tipoSospenzione) {
		this.tipoSospenzione = tipoSospenzione;
	}

	public Boolean getPiegevole() {
		return piegevole;
	}

	public void setPiegevole(Boolean piegevole) {
		this.piegevole = piegevole;
	}

	@Override
	public String toString() {
		return "Bici [numeroMarce=" + numeroMarce + ", tipoFreno=" + tipoFreno + ", tipoSospenzione=" + tipoSospenzione
				+ ", piegevole=" + piegevole + ", getId()=" + getId() + ", getTipoVeicolo()=" + getTipoVeicolo()
				+ ", getNumeroRuote()=" + getNumeroRuote() + ", getTipoAlimentazione()=" + getTipoAlimentazione()
				+ ", getCategoria()=" + getCategoria() + ", getColore()=" + getColore() + ", getMarca()=" + getMarca()
				+ ", getAnnoProduzione()=" + getAnnoProduzione() + ", getModello()=" + getModello() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

}
