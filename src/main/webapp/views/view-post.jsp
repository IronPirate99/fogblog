<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<article class="post-full">
    <h1>${post.title}</h1>
    
    <div class="post-meta">
        <div class="author-info">
            <i class="fas fa-user"></i>
            <strong>${post.authorName}</strong>
        </div>
        <div class="date-info">
            <i class="fas fa-calendar"></i>
            <fmt:formatDate value="${post.createdAt}" pattern="MMMM dd, yyyy" />
        </div>
        <c:if test="${not empty sessionScope.userId && sessionScope.userId == post.authorId}">
            <div class="post-actions">
                <a href="${pageContext.request.contextPath}/blog/edit?id=${post.id}" 
                   class="btn btn-small btn-secondary">
                    <i class="fas fa-edit"></i> Edit
                </a>
                <a href="${pageContext.request.contextPath}/blog/delete?id=${post.id}" 
                   class="btn btn-small btn-danger"
                   onclick="return confirm('Are you sure you want to delete this post?')">
                    <i class="fas fa-trash"></i> Delete
                </a>
            </div>
        </c:if>
    </div>
    
    <div class="post-tags">
        <c:forEach var="tag" items="${post.tags}">
            <span class="tag">${tag}</span>
        </c:forEach>
    </div>
    
    <div class="post-content">
        ${post.content}
    </div>
</article>

<div class="back-link">
    <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary">
        <i class="fas fa-arrow-left"></i> Back to Home
    </a>
</div>

</main>
</body>
</html>