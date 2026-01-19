<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Blog Platform</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
    <nav class="navbar">
        <div class="container">
            <a href="${pageContext.request.contextPath}/home" class="logo">BlogPlatform</a>
            <div class="nav-links">
                <a href="${pageContext.request.contextPath}/home"><i class="fas fa-home"></i> Home</a>
                <c:choose>
                    <c:when test="${not empty sessionScope.userId}">
                        <a href="${pageContext.request.contextPath}/blog/dashboard">
                            <i class="fas fa-user"></i> Dashboard
                        </a>
                        <a href="${pageContext.request.contextPath}/blog/create">
                            <i class="fas fa-plus"></i> New Post
                        </a>
                        <a href="${pageContext.request.contextPath}/user/logout">
                            <i class="fas fa-sign-out-alt"></i> Logout
                        </a>
                        <span class="welcome">Welcome, ${sessionScope.username}!</span>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext.request.contextPath}/views/login.jsp">
                            <i class="fas fa-sign-in-alt"></i> Login
                        </a>
                        <a href="${pageContext.request.contextPath}/views/register.jsp">
                            <i class="fas fa-user-plus"></i> Register
                        </a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </nav>
    <main class="container">