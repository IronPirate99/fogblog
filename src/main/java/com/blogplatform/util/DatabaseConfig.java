package com.blogplatform.util;

import java.io.InputStream;
import java.util.Properties;

public class DatabaseConfig {
    private static Properties properties = new Properties();
    
    static {
        try (InputStream input = DatabaseConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static String getMongoURI() {
        return properties.getProperty("mongo.uri", 
            "mongodb://localhost:27017");
    }
    
    public static String getDatabaseName() {
        return properties.getProperty("database.name", "blogplatform");
    }
}