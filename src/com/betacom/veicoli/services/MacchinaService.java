package com.betacom.veicoli.services;

import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.abstracts.Veicolo;
import com.betacom.veicoli.interfaces.GeneralService;
import com.betacom.veicoli.objects.Macchina;
import com.betacom.veicoli.singleton.GestireVeicoli;

public class MacchinaService implements GeneralService<Macchina>{
	private GestireVeicoli gestoreVeicoli = GestireVeicoli.getInstance();
	

	public boolean targaExists(String targa) {
		for(Macchina m: list()) {
			if(m.getTarga().equals(targa)) {
				return true;
			}			
		}
		return false;
	}
	@Override
	public void create(Macchina macchina) {
		if(!targaExists(macchina.getTarga())) {
			macchina.setId(gestoreVeicoli.generateId());
			gestoreVeicoli.addVeicolo(macchina);
		}
		throw new IllegalArgumentException("Targa already exists");
	}

	@Override
	public List<Macchina> list() {

	    List<Macchina> macchine = new ArrayList<>();

	    for(Veicolo v : gestoreVeicoli.getListVeicoli()) {

	        if(v instanceof Macchina) {
	            macchine.add((Macchina) v);
	        }
	    }

	    return macchine;
	}
	
	@Override
	public boolean delete(Integer id) {
		Veicolo daRimuovere = null;
		for(Veicolo v : gestoreVeicoli.getListVeicoli()) {
			if(v.getId().equals(id)) {
				daRimuovere = v;
				break;
			}
		}
		if(daRimuovere != null) {
			gestoreVeicoli.removeVeicolo(daRimuovere);
			return true;
		}
		System.err.println("ID veicolo:" + id+ " non trovato.");
		return false;
	}

}
