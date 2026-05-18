package com.demowebshop.generic_utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileUtility 
{	
	public final String filepath="./src/test/resources/logincommandata.properties";
	public String fetchdataFromPropertyFile(String keyname) throws IOException
	{
		
		FileInputStream fis=new FileInputStream(filepath);
		Properties prop=new Properties();
		prop.load(fis);
		String value = prop.getProperty(keyname);
		fis.close();
		return value;
		
	}
}
