package com.blogplatform.dao;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.blogplatform.util.DatabaseConfig;

public class MongoDBConnection {
    private static MongoClient mongoClient;
    private static MongoDatabase database;
    
    public static MongoDatabase getDatabase() {
        if (database == null) {
            try {
                String connectionString = DatabaseConfig.getMongoURI();
                mongoClient = MongoClients.create(connectionString);
                database = mongoClient.getDatabase(DatabaseConfig.getDatabaseName());
                System.out.println("Connected to MongoDB successfully!");
            } catch (Exception e) {
                System.err.println("Error connecting to MongoDB: " + e.getMessage());
                throw new RuntimeException("Failed to connect to MongoDB", e);
            }
        }
        return database;
    }
    
    public static void closeConnection() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}