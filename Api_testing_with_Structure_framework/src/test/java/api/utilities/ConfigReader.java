package api.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	public static Properties prop;
	
	public static String getproperties(String key) {
		try {
			prop = new Properties();
			FileInputStream fis = new FileInputStream("src/test/resources/Config.properties");
			prop.load(fis);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return prop.getProperty(key);
		
	}
}