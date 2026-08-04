package com.betacom.veicoli.services;

import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.abstracts.Veicolo;
import com.betacom.veicoli.interfaces.GeneralService;
import com.betacom.veicoli.objects.Bici;
import com.betacom.veicoli.singleton.GestireVeicoli;

public class BiciService implements GeneralService<Bici>{
	GestireVeicoli gestore = GestireVeicoli.getInstance();

	@Override
	public void create(Bici bici) {
		bici.setId(gestore.generateId());
		gestore.addVeicolo(bici);	
	}

	@Override
	public boolean delete(Integer id) {
		Veicolo daRemuovere = null;
		for(Veicolo v: gestore.getListVeicoli()) {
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
	public List<Bici> list() {
		List<Bici> biciList = new ArrayList<Bici>();
		for(Veicolo v: gestore.getListVeicoli()) {
			if(v instanceof Bici) {
				biciList.add((Bici) v);
			}
		}
		return biciList;
	}

	

}
