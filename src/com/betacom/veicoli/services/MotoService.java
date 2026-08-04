package com.betacom.veicoli.services;

import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.abstracts.Veicolo;
import com.betacom.veicoli.interfaces.GeneralService;
import com.betacom.veicoli.objects.Macchina;
import com.betacom.veicoli.objects.Moto;
import com.betacom.veicoli.singleton.GestireVeicoli;

public class MotoService implements GeneralService<Moto>{
	private GestireVeicoli gestore = GestireVeicoli.getInstance();

	public boolean targaExists(String targa) {
		for(Moto m: list()) {
			if(m.getTarga().equals(targa)) {
				return true;
			}			
		}
		return false;
	}
	
	@Override
	public void create(Moto moto) {
		if(!targaExists(moto.getTarga())) {
			moto.setId(gestore.generateId());
			gestore.addVeicolo(moto);
		}
		throw new IllegalArgumentException("Targa already exists");	
	}

	@Override
	public boolean delete(Integer id) {
		Veicolo daRemuovere = null;
		for(Veicolo v : gestore.getListVeicoli()) {
			if(v.getId().equals(id)) {
				daRemuovere = v;
				break;
			}
			if(daRemuovere != null) {
				gestore.removeVeicolo(daRemuovere);
				return true;
			}
		}
		return false;
	}

	@Override
	public List<Moto> list() {
		List<Moto> motoList = new ArrayList<Moto>();
		for(Veicolo v : gestore.getListVeicoli()) {
			if(v instanceof Moto) {
				motoList.add((Moto) v);
			}
		}
		return motoList;
	}

	


}
