  package com.betacom.veicoli.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.enums.TipoVeicolo;
import com.betacom.veicoli.exceptions.AcademyException;
import com.betacom.veicoli.objects.Macchina;
import com.betacom.veicoli.objects.Macchina;
import com.betacom.veicoli.singleton.QueryConfiguration;
import com.betacom.veicoli.singleton.SQLConfiguration;

public class MacchinaDAO {
	VeicoloDAO vdao = new VeicoloDAO();
	// connect to the db
	Connection con = SQLConfiguration.getInstance().getConnection();
	
	public void inserMacchina(Macchina m) {		
		// insert obj into parent and retrieve the obj id
		int id = vdao.insertVeicolo(m);
		m.setId(id);
		// insert the data into macchina table
		
		// retrieve the query i need to execute
		String sql = QueryConfiguration.getInstance().getQuery("macchina.insert");
		// insert into the macchina table
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, m.getTarga());
			ps.setInt(3, m.getCilindrata());
			ps.setInt(4, m.getNumeroPorte());
			ps.executeUpdate();
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
		
	}
	
	public void deleteMacchina(int id) {
		//retrieve the query needed to be executed
		String sql = QueryConfiguration.getInstance().getQuery("macchina.delete");
		// execute the query and update the table
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			vdao.delete(id);
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	public List<Macchina> getAllMoto(){
		List<Macchina> list = new ArrayList<Macchina>();
		String sql = QueryConfiguration.getInstance().getQuery("macchina.findAll");
		
		try {
			PreparedStatement ps = con.prepareStatement(sql);
		    ResultSet rs = ps.executeQuery();
		    while (rs.next()) {

	            Macchina m = new Macchina();

	            // VEICOLO fields
	            m.setId(rs.getInt("id"));
	            m.setTipoVeicolo(TipoVeicolo.valueOf(rs.getString("tipo_veicolo")));
	            m.setNumeroRuote(rs.getInt("numeroRuote"));
	            m.setTipoAlimentazione(rs.getString("tipoAlimentazione"));
	            m.setCategoria(rs.getString("categoria"));
	            m.setColore(rs.getString("colore"));
	            m.setMarca(rs.getString("marca"));
	            m.setAnnoProduzione(rs.getInt("annoProduzione"));
	            m.setModello(rs.getString("modello"));

	            // macchina fields
	            m.setTarga(rs.getString("targa"));
	            m.setCilindrata(rs.getInt("cilindrata"));
	            m.setNumeroPorte(rs.getInt("numero_porte"));

	            list.add(m);
	        }
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
		return list;
	}

}
