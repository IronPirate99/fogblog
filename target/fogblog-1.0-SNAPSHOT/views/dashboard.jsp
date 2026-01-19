<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<h2>My Dashboard</h2>
<div class="dashboard-header">
    <a href="${pageContext.request.contextPath}/blog/create" class="btn btn-primary">
        <i class="fas fa-plus"></i> Create New Post
    </a>
</div>

<c:if test="${empty posts}">
    <div class="empty-state">
        <h3>No posts yet</h3>
        <p>Start sharing your thoughts with the world!</p>
        <a href="${pageContext.request.contextPath}/blog/create" class="btn btn-primary">
            Write Your First Post
        </a>
    </div>
</c:if>

<div class="posts-list">
    <c:forEach var="post" items="${posts}">
        <div class="dashboard-post">
            <div class="post-info">
                <h3>
                    <a href="${pageContext.request.contextPath}/blog/view?id=${post.id}">
                        ${post.title}
                    </a>
                </h3>
                <p class="post-meta">
                    <fmt:formatDate value="${post.createdAt}" pattern="MMM dd, yyyy • hh:mm a" />
                    • ${post.tags.size()} tags
                </p>
            </div>
            <div class="post-actions">
                <a href="${pageContext.request.contextPath}/blog/view?id=${post.id}" 
                   class="btn btn-small">
                    <i class="fas fa-eye"></i> View
                </a>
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
        </div>
    </c:forEach>
</div>

</main>
</body>
</html>