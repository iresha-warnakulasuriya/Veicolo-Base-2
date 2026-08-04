package com.betacom.veicoli;

import com.betacom.veicoli.dao.MotoDAO;
import com.betacom.veicoli.enums.TipoVeicolo;
import com.betacom.veicoli.objects.Macchina;
import com.betacom.veicoli.objects.Moto;
import com.betacom.veicoli.services.MacchinaService;
import com.betacom.veicoli.services.ServiceQuery;
import com.betacom.veicoli.singleton.GestireVeicoli;
import com.betacom.veicoli.singleton.SQLConfiguration;

public class Main {

	public static void main(String[] args) {
		System.out.println("Main proces is ready to execute");
		
		try {
			MotoDAO mdao = new MotoDAO();
			Moto m = new Moto(TipoVeicolo.MOTO, 2, "Benzina", "Sportiva", "Rosso", "Yamaha", 2022, "R1", "AB12345", 600);
			Moto m3 = new Moto(TipoVeicolo.MOTO, 2, "Benzina", "diesel", "blue", "Toyota", 2020, "R2", "AB12349", 500);
			//mdao.insertMoto(m3);
			mdao.deleteMoto(3);
			System.out.println("DELETE COMPLETED");
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

}
