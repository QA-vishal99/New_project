package configuration;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties properties;

    public static Properties initProperties() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream("C:\\Users\\VISHAL\\eclipse-workspace\\phptravels-selenium-framework\\Resources\\config.properties");
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file.");
        }
        return properties;
    }

    public static String getProperty(String key) {
    	// Auto-initialize properties if it hasn't been loaded yet
        if (properties == null) {
            initProperties();
        }
        return properties.getProperty(key);
    }
	
}