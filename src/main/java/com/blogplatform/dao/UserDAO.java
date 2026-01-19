package com.blogplatform.dao;

import java.util.Date;

import org.bson.Document;
import org.bson.types.ObjectId;
import org.mindrot.jbcrypt.BCrypt;

import com.blogplatform.model.User;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import static com.mongodb.client.model.Filters.eq;
import com.mongodb.client.result.InsertOneResult;

public class UserDAO {
    private MongoCollection<Document> userCollection;
    
    public UserDAO() {
        MongoDatabase database = MongoDBConnection.getDatabase();
        this.userCollection = database.getCollection("users");
    }
    
    public boolean registerUser(User user) {
        try {
            // Check if user already exists
            if (userCollection.find(eq("email", user.getEmail())).first() != null) {
                return false;
            }
            
            // Hash password
            String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
            
            // Create document
            Document doc = new Document()
                .append("username", user.getUsername())
                .append("email", user.getEmail())
                .append("password", hashedPassword)
                .append("createdAt", new Date())
                .append("updatedAt", new Date());
            
            InsertOneResult result = userCollection.insertOne(doc);
            return result.wasAcknowledged();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public User loginUser(String email, String password) {
        try {
            Document doc = userCollection.find(eq("email", email)).first();
            if (doc != null) {
                String storedHash = doc.getString("password");
                if (BCrypt.checkpw(password, storedHash)) {
                    return documentToUser(doc);
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public User getUserById(String id) {
        try {
            Document doc = userCollection.find(eq("_id", new ObjectId(id))).first();
            return doc != null ? documentToUser(doc) : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private User documentToUser(Document doc) {
        User user = new User();
        user.setId(doc.getObjectId("_id").toString());
        user.setUsername(doc.getString("username"));
        user.setEmail(doc.getString("email"));
        user.setPassword(doc.getString("password"));
        user.setCreatedAt(doc.getDate("createdAt"));
        user.setUpdatedAt(doc.getDate("updatedAt"));
        return user;
    }
}