package org.example.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private static Properties properties;
    
    static {
        properties = new Properties();
        try {
            FileInputStream input = new FileInputStream("src/main/resources/config.properties");
            properties.load(input);
            input.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    public static String getBrowser() {
        return getProperty("browser") != null ? getProperty("browser") : "chrome";
    }
    
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait") != null ? getProperty("implicit.wait") : "10");
    }
    
    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait") != null ? getProperty("explicit.wait") : "15");
    }
}
