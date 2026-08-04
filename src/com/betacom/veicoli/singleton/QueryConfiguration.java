package com.betacom.veicoli.singleton;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

import com.betacom.veicoli.exceptions.AcademyException;

public class QueryConfiguration {
 private static QueryConfiguration instance = null;
 private static Properties prop = new Properties();
 
 public QueryConfiguration() {}
 
 public static QueryConfiguration getInstance() {
	 if (instance == null) {
		instance = new QueryConfiguration();
		loadConfiguration();
	}
	 return instance;
 }
 
 private static void loadConfiguration() {
	 try {
		 InputStream input = new FileInputStream("src/queries.properties");
		 prop.load(input);
		
	} catch (Exception e) {
		throw new AcademyException(e.getMessage());
	}
 }
 
 public String getQuery(String key) {
	 return prop.getProperty(key);
 }
 
}
