package dao;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConnectionProperty {
    
    public static final String CONFIG_NAME = "config.properties";
    public static final Properties PROPERTY_CONFIG = new Properties();
    
    public ConnectionProperty() throws FileNotFoundException, IOException {
        
        InputStream is = getClass().getClassLoader()
            .getResourceAsStream("config/" + CONFIG_NAME);
        
        if (is == null) {
            String userDir = System.getProperty("user.dir");
            String path = userDir + "/src/main/resources/config/" + CONFIG_NAME;
            is = new FileInputStream(path);
        }
        
        if (is != null) {
            PROPERTY_CONFIG.load(is);
            is.close();
        } else {
            throw new IOException("config.properties not found!");
        }
    }
    
    public static String getProperty(String property) {
        return PROPERTY_CONFIG.getProperty(property);
    }
}