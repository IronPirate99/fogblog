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
import java.util.List;

@WebServlet("/home")
public class HomeController extends HttpServlet {
    private BlogDAO blogDAO;
    
    @Override
    public void init() {
        blogDAO = new BlogDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<BlogPost> posts = blogDAO.getAllPosts();
        request.setAttribute("posts", posts);
        request.getRequestDispatcher("/views/home.jsp").forward(request, response);
    }
}