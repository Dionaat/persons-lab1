package dao;

import java.io.IOException;

public class ConfigDebug {
    public static void main(String[] args) {
        try {
            System.out.println("=== START CONFIG TEST ===");
            
            ConnectionProperty prop = new ConnectionProperty();
            
            String driver = ConnectionProperty.getProperty("db.driver.class");
            String url = ConnectionProperty.getProperty("db.url");
            String login = ConnectionProperty.getProperty("db.login");
            String password = ConnectionProperty.getProperty("db.password");
            
            System.out.println("Driver: '" + driver + "'");
            System.out.println("URL: '" + url + "'");
            System.out.println("Login: '" + login + "'");
            System.out.println("Password: '" + password + "'");
            
            if (driver == null) {
                System.out.println("❌ ERROR: driver is NULL!");
            } else {
                System.out.println("✅ SUCCESS!");
            }
            
            System.out.println("=== END CONFIG TEST ===");
            
        } catch (IOException e) {
            System.out.println("❌ EXCEPTION: " + e.getMessage());
            e.printStackTrace();
        }
    }
}