package com.betacom.veicoli.singleton;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

import com.betacom.veicoli.exceptions.AcademyException;

public class SQLConfiguration {
	
	private static SQLConfiguration instance = null;
	private static Properties prop = new Properties();
	
	private Connection con = null;
	
	private SQLConfiguration() {}
	
	public static SQLConfiguration getInstance() {
		if(instance == null) {
			instance = new SQLConfiguration();
			loadConfiguration();
		}
		return instance;
	}
	
	private static void loadConfiguration() {
		try {
			InputStream input = new FileInputStream("src/sql.properties");
			prop.load(input);
			
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	private String getProperty(String p) {
		return prop.getProperty(p);
	}
	
	public String retrieveDBName() {
		return getProperty("url").substring(getProperty("url").lastIndexOf("/" + 1));
	}
	
	public Connection getConnection() throws AcademyException{
		if (con == null) {
			con = openConnection();
		}
		return con;
	}
	public Connection openConnection() throws AcademyException{
		try {
			Class.forName(getProperty("driver"));
			return DriverManager.getConnection(
					getProperty("url"),
					getProperty("user"),
					getProperty("pwd"));
			
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}

}
