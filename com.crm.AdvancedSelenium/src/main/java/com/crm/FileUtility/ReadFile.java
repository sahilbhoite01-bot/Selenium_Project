package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFile {
public static String propertiesFile(String key)throws IOException{
	Properties prop = new Properties();
	FileInputStream fls = new FileInputStream(".\\src\\test\\resources\\test.properties");
	prop.load(fls);
	String data = prop.getProperty(key);
	return data;
	
}
}
