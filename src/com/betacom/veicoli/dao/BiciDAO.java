package com.betacom.veicoli.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.enums.TipoVeicolo;
import com.betacom.veicoli.exceptions.AcademyException;
import com.betacom.veicoli.objects.Bici;
import com.betacom.veicoli.singleton.QueryConfiguration;
import com.betacom.veicoli.singleton.SQLConfiguration;

public class BiciDAO {
	VeicoloDAO vdao = new VeicoloDAO();
	// connect to the db
	Connection con = SQLConfiguration.getInstance().getConnection();
	
	public void insertBici(Bici bici) {
		// get the id and save the obj in parent class
		int id = vdao.insertVeicolo(bici);
		bici.setId(id);
		
		// get the query needed to be executed
		String sql = QueryConfiguration.getInstance().getQuery("bici.insert");
		try {
			// insert into the bici table
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setInt(2, bici.getNumeroMarce());
			ps.setString(3, bici.getTipoFreno());
			ps.setString(4, bici.getTipoSospenzione());
			ps.setBoolean(5, bici.getPiegevole());
			ps.executeUpdate();
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	public void deleteBici(int id) {
		String sql = QueryConfiguration.getInstance().getQuery("bici.delete");
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			vdao.delete(id);
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	public List<Bici> getAllBici() throws AcademyException {

	    List<Bici> list = new ArrayList<>();

	    String sql =
	        QueryConfiguration.getInstance()
	            .getQuery("bici.findAll");

	    try {

	        PreparedStatement ps = con.prepareStatement(sql);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            Bici b = new Bici();

	            // VEICOLO fields
	            b.setId(rs.getInt("id"));
	            b.setTipoVeicolo(TipoVeicolo.valueOf(rs.getString("tipo_veicolo")));
	            b.setNumeroRuote(rs.getInt("numeroRuote"));
	            b.setTipoAlimentazione(rs.getString("tipoAlimentazione"));
	            b.setCategoria(rs.getString("categoria"));
	            b.setColore(rs.getString("colore"));
	            b.setMarca(rs.getString("marca"));
	            b.setAnnoProduzione(rs.getInt("annoProduzione"));
	            b.setModello(rs.getString("modello"));

	            // BICI fields
	            b.setNumeroMarce(rs.getInt("numeroMarce"));
	            b.setTipoFreno(rs.getString("tipoFreno"));
	            b.setTipoSospenzione(rs.getString("tipoSospenzione"));
	            b.setPiegevole(rs.getBoolean("piegevolemm2khb6598"));

	            list.add(b);
	        }

	    } catch (Exception e) {
	        throw new AcademyException(e.getMessage());
	    }

	    return list;
	}

}
