package com.betacom.veicoli.singleton;

import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.abstracts.Veicolo;

public class GestireVeicoli {
	private static GestireVeicoli instance = null;
	private Integer id = 1;
	private List<Veicolo> listVeicoli;
	
	private GestireVeicoli() {
		listVeicoli = new ArrayList<Veicolo>();
	}
	
	public static GestireVeicoli getInstance(){
		if(instance == null)
			instance = new GestireVeicoli();
		return instance;
	}
	
	public int generateId(){
		return id++;
	}
	
	public List<Veicolo> getListVeicoli(){
		for(Veicolo v: listVeicoli) {
			System.out.println(v);
		}
		return listVeicoli;
	}
	
	public void addVeicolo(Veicolo v) {
		listVeicoli.add(v);
	}
	
	public void removeVeicolo(Veicolo v) {
		listVeicoli.remove(v);
	}

}
