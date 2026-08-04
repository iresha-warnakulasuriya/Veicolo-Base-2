package com.betacom.veicoli.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.abstracts.Veicolo;
import com.betacom.veicoli.enums.TipoVeicolo;
import com.betacom.veicoli.exceptions.AcademyException;
import com.betacom.veicoli.objects.Bici;
import com.betacom.veicoli.objects.Macchina;
import com.betacom.veicoli.objects.Moto;
import com.betacom.veicoli.singleton.QueryConfiguration;
import com.betacom.veicoli.singleton.SQLConfiguration;

public class VeicoloDAO {
	// connect to db
	Connection con = SQLConfiguration.getInstance().getConnection();
	
	public int insertVeicolo(Veicolo v) throws AcademyException {
		String sql = QueryConfiguration.getInstance().getQuery("veicolo.insert");
		
		try {
			PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, v.getTipoVeicolo().toString());
			ps.setInt(2, v.getNumeroRuote());
			ps.setString(3, v.getTipoAlimentazione());
			ps.setString(4, v.getCategoria());
			ps.setString(5, v.getColore());
			ps.setString(6, v.getMarca());
			ps.setInt(7, v.getAnnoProduzione());
			ps.setString(8, v.getModello());
			ps.executeUpdate();
			
			// get id
			ResultSet rs = ps.getGeneratedKeys(); 
			if(rs.next()) {
				return rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return -1;
		
    }

    public Veicolo findById(int id) throws AcademyException {
    }

    public List<Veicolo> getAll() throws AcademyException {
    	String sql = QueryConfiguration.getInstance().getQuery("veicolo.findAll");
    	List<Veicolo> list = new ArrayList<Veicolo>();
    	try {
    		PreparedStatement ps = con.prepareStatement(sql);
    		ResultSet rs = ps.executeQuery();
    		
    		while (rs.next()) {
				String tipo = rs.getString("tipo_veicolo");
				Veicolo v;
				
				switch(tipo) {
				case "MOTO":
					v = new Moto();
					break;
				case "MACCHINA":
					v = new Macchina();
					break;
				case "BICI":
					v = new Bici();
					break;
				default:
					throw new AcademyException("Unknown type");
				}
				
				v.setId(rs.getInt("id"));
	            v.setTipoVeicolo(TipoVeicolo.valueOf(tipo));
	            v.setNumeroRuote(rs.getInt("numeroRuote"));
	            v.setTipoAlimentazione(rs.getString("tipoAlimentazione"));
	            v.setCategoria(rs.getString("categoria"));
	            v.setColore(rs.getString("colore"));
	            v.setMarca(rs.getString("marca"));
	            v.setAnnoProduzione(rs.getInt("annoProduzione"));
	            v.setModello(rs.getString("modello"));

	            list.add(v);
			}
			
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
    	return list;
    }

    public void delete(int id) throws AcademyException {
    	// get the query that needs to be executed
    	String sql = QueryConfiguration.getInstance().getQuery("veicolo.delete");
    	try {
			// modify the veicoli statement
    		PreparedStatement ps = con.prepareStatement(sql);
    		ps.setInt(1, id);
    		ps.executeUpdate();
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
    	
    }

}
