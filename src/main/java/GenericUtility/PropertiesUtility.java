package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {
	
	/**
	 * 
	 * @param Key
	 * @return
	 * @throws IOException
	 */
	public String getDataFromPropertiesFile(String Key) throws IOException {
	FileInputStream fis = new FileInputStream(IPathUtility.propertiesPath);
	Properties prop = new Properties();
	prop.load(fis);
	String value = prop.getProperty(Key);
	return value;
	
	}

}
