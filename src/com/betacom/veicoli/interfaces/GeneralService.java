package com.betacom.veicoli.interfaces;

import java.util.List;

import com.betacom.veicoli.abstracts.Veicolo;

public interface GeneralService <T extends Veicolo>{

	
	public abstract void create(T veicolo);	
	public abstract boolean delete(Integer id);
	public abstract List<T> list();
}
