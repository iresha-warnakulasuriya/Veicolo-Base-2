package com.betacom.veicoli.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.enums.TipoVeicolo;
import com.betacom.veicoli.exceptions.AcademyException;
import com.betacom.veicoli.objects.Moto;
import com.betacom.veicoli.singleton.QueryConfiguration;
import com.betacom.veicoli.singleton.SQLConfiguration;

public class MotoDAO {
	// connect to our db
	Connection con = SQLConfiguration.getInstance().getConnection();
	VeicoloDAO vdao = new VeicoloDAO();
	
	public void insertMoto(Moto moto) {		
		// insert into parent and get id
		int id = vdao.insertVeicolo(moto);
		System.out.println("Generated ID = " + id);
		moto.setId(id);
		System.out.println("Moto ID after set = " + moto.getId());
		
		// insert into moto table using same id
		// go to find the query we want to execute
		String sql = QueryConfiguration.getInstance().getQuery("moto.insert");
		try {
			// execute the query retrieved from the queries.properties
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, moto.getTarga());
			ps.setInt(3, moto.getCilindrata());
			ps.executeUpdate();
			
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	public void deleteMoto(int id) {
		//retrieve the query
		String sql = QueryConfiguration.getInstance().getQuery("moto.delete");
		try {
			// delete from the table
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			vdao.delete(id);
			
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	public List<Moto> getAllMoto(){
		List<Moto> list = new ArrayList<Moto>();
		String sql = QueryConfiguration.getInstance().getQuery("moto.findAll");
		
		try {
			PreparedStatement ps = con.prepareStatement(sql);
		    ResultSet rs = ps.executeQuery();
		    while (rs.next()) {

	            Moto m = new Moto();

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

	            // MOTO fields
	            m.setTarga(rs.getString("targa"));
	            m.setCilindrata(rs.getInt("cilindrata"));

	            list.add(m);
	        }
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
		return list;
	}

}
