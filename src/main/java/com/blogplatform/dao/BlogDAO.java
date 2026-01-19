package com.blogplatform.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.blogplatform.model.BlogPost;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.combine;
import static com.mongodb.client.model.Updates.set;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;

public class BlogDAO {
    private MongoCollection<Document> blogCollection;
    
    public BlogDAO() {
        MongoDatabase database = MongoDBConnection.getDatabase();
        this.blogCollection = database.getCollection("blog_posts");
    }
    
    public String createPost(BlogPost post) {
        try {
            Document doc = new Document()
                .append("title", post.getTitle())
                .append("content", post.getContent())
                .append("authorId", post.getAuthorId())
                .append("authorName", post.getAuthorName())
                .append("tags", post.getTags())
                .append("createdAt", new Date())
                .append("updatedAt", new Date());
            
            InsertOneResult result = blogCollection.insertOne(doc);
            if (result.wasAcknowledged()) {
                return result.getInsertedId().asObjectId().getValue().toString();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<BlogPost> getAllPosts() {
        List<BlogPost> posts = new ArrayList<>();
        try {
            for (Document doc : blogCollection.find()
                    .sort(new Document("createdAt", -1))) {
                posts.add(documentToBlogPost(doc));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return posts;
    }
    
    public BlogPost getPostById(String id) {
        try {
            Document doc = blogCollection.find(eq("_id", new ObjectId(id))).first();
            return doc != null ? documentToBlogPost(doc) : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<BlogPost> getPostsByAuthor(String authorId) {
        List<BlogPost> posts = new ArrayList<>();
        try {
            for (Document doc : blogCollection.find(eq("authorId", authorId))
                    .sort(new Document("createdAt", -1))) {
                posts.add(documentToBlogPost(doc));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return posts;
    }
    
    public boolean updatePost(String id, BlogPost post) {
        try {
            UpdateResult result = blogCollection.updateOne(
                eq("_id", new ObjectId(id)),
                combine(
                    set("title", post.getTitle()),
                    set("content", post.getContent()),
                    set("tags", post.getTags()),
                    set("updatedAt", new Date())
                )
            );
            return result.getModifiedCount() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deletePost(String id) {
        try {
            DeleteResult result = blogCollection.deleteOne(eq("_id", new ObjectId(id)));
            return result.getDeletedCount() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private BlogPost documentToBlogPost(Document doc) {
        BlogPost post = new BlogPost();
        post.setId(doc.getObjectId("_id").toString());
        post.setTitle(doc.getString("title"));
        post.setContent(doc.getString("content"));
        post.setAuthorId(doc.getString("authorId"));
        post.setAuthorName(doc.getString("authorName"));
        post.setTags(doc.getList("tags", String.class));
        post.setCreatedAt(doc.getDate("createdAt"));
        post.setUpdatedAt(doc.getDate("updatedAt"));
        return post;
    }
}