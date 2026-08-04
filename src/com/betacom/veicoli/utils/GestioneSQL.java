package com.betacom.veicoli.utils;

import java.util.List;

import com.betacom.veicoli.singleton.SQLConfiguration;

public class GestioneSQL {

	public List<String> tableList(){
		System.out.println("DB name: " + SQLConfiguration.getInstance().retrieveDBName());
		return null;
	}
}
