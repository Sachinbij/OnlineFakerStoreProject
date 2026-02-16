package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static final String   configfile=".\\src\\test\\resources\\config.properties";
	Properties prop;
	public ConfigReader() {
		
		 prop=new Properties();
		 try (FileInputStream fileInputStream = new FileInputStream(configfile)) {
	            prop.load(fileInputStream);
	        } catch (IOException e) {
	            e.printStackTrace();
	            throw new RuntimeException("Failed to load config.properties file");
	        }
	    
			
		
	
		
		
	}
	
	public  String getproperty(String key) {
		  return prop.getProperty(key);
	}
	
	public  int getIntproperty(String key) {
		return Integer.parseInt(prop. getProperty(key));
	}
	

}
