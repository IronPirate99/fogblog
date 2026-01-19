package com.blogplatform.controller;

import com.blogplatform.dao.BlogDAO;
import com.blogplatform.model.BlogPost;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;

@WebServlet("/blog/*")
public class BlogController extends HttpServlet {
    private BlogDAO blogDAO;
    
    @Override
    public void init() {
        blogDAO = new BlogDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getPathInfo();
        HttpSession session = request.getSession(false);
        
        if (action == null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        
        switch (action) {
            case "/create":
                if (session == null || session.getAttribute("userId") == null) {
                    response.sendRedirect(request.getContextPath() + "/views/login.jsp");
                    return;
                }
                request.getRequestDispatcher("/views/create-post.jsp").forward(request, response);
                break;
                
            case "/edit":
                if (session == null || session.getAttribute("userId") == null) {
                    response.sendRedirect(request.getContextPath() + "/views/login.jsp");
                    return;
                }
                String id = request.getParameter("id");
                BlogPost post = blogDAO.getPostById(id);
                if (post != null && post.getAuthorId().equals(session.getAttribute("userId"))) {
                    request.setAttribute("post", post);
                    request.getRequestDispatcher("/views/edit-post.jsp").forward(request, response);
                } else {
                    response.sendRedirect(request.getContextPath() + "/dashboard");
                }
                break;
                
            case "/view":
                id = request.getParameter("id");
                post = blogDAO.getPostById(id);
                if (post != null) {
                    request.setAttribute("post", post);
                    request.getRequestDispatcher("/views/view-post.jsp").forward(request, response);
                } else {
                    response.sendRedirect(request.getContextPath() + "/home");
                }
                break;
                
            case "/delete":
                if (session == null || session.getAttribute("userId") == null) {
                    response.sendRedirect(request.getContextPath() + "/views/login.jsp");
                    return;
                }
                id = request.getParameter("id");
                post = blogDAO.getPostById(id);
                if (post != null && post.getAuthorId().equals(session.getAttribute("userId"))) {
                    blogDAO.deletePost(id);
                }
                response.sendRedirect(request.getContextPath() + "/dashboard");
                break;
                
            case "/dashboard":
                if (session == null || session.getAttribute("userId") == null) {
                    response.sendRedirect(request.getContextPath() + "/views/login.jsp");
                    return;
                }
                String userId = (String) session.getAttribute("userId");
                request.setAttribute("posts", blogDAO.getPostsByAuthor(userId));
                request.getRequestDispatcher("/views/dashboard.jsp").forward(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getPathInfo();
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/views/login.jsp");
            return;
        }
        
        String userId = (String) session.getAttribute("userId");
        String username = (String) session.getAttribute("username");
        
        switch (action) {
            case "/create":
                createPost(request, response, userId, username);
                break;
                
            case "/update":
                updatePost(request, response, userId);
                break;
        }
    }
    
    private void createPost(HttpServletRequest request, HttpServletResponse response, 
                           String userId, String username) throws IOException {
        BlogPost post = new BlogPost();
        post.setTitle(request.getParameter("title"));
        post.setContent(request.getParameter("content"));
        post.setAuthorId(userId);
        post.setAuthorName(username);
        
        String tags = request.getParameter("tags");
        if (tags != null && !tags.trim().isEmpty()) {
            post.setTags(Arrays.asList(tags.split(",")));
        }
        
        blogDAO.createPost(post);
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
    
    private void updatePost(HttpServletRequest request, HttpServletResponse response, 
                           String userId) throws IOException, ServletException {
        String id = request.getParameter("id");
        BlogPost existingPost = blogDAO.getPostById(id);
        
        if (existingPost == null || !existingPost.getAuthorId().equals(userId)) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }
        
        existingPost.setTitle(request.getParameter("title"));
        existingPost.setContent(request.getParameter("content"));
        
        String tags = request.getParameter("tags");
        if (tags != null && !tags.trim().isEmpty()) {
            existingPost.setTags(Arrays.asList(tags.split(",")));
        }
        
        if (blogDAO.updatePost(id, existingPost)) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } else {
            request.setAttribute("error", "Failed to update post");
            request.getRequestDispatcher("/views/edit-post.jsp").forward(request, response);
        }
    }
}