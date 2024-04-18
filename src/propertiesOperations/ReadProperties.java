package propertiesOperations;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;


public class ReadProperties {
	
	public static void main(String[] args) throws FileNotFoundException, IOException {
		
		
		  FileInputStream stream = new FileInputStream("./locators.properties");
		  Properties properties = new Properties();
		  properties.load(stream);
		  
		  //properties.load(new FileInputStream("./locators.properties")); -->alternate way to call InputStream
		  
		  String emailProperty = properties.getProperty("email"); 
		  System.out.println(emailProperty);
		  String passwordProperty = properties.getProperty("password"); 
		  System.out.println(passwordProperty);
		 
			
	}
	

}
