package com.ninzacrm.genericutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
	public String toGetDataFromPropertiesfile(String key) throws IOException {
FileInputStream fis = new FileInputStream("./src/main/resources/Create.properties");
		
		Properties pobj = new Properties();
		
		pobj.load(fis);
		
		String Value = pobj.getProperty(key);
		
		return Value;
		
	}

}
