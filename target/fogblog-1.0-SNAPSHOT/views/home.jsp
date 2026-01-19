<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="hero">
    <h1>Welcome to BlogPlatform</h1>
    <p>Share your thoughts, stories, and ideas with the world</p>
    <c:if test="${empty sessionScope.userId}">
        <a href="${pageContext.request.contextPath}/views/register.jsp" class="btn btn-primary">
            Start Blogging Now
        </a>
    </c:if>
</div>

<h2>Latest Posts</h2>
<div class="posts-grid">
    <c:forEach var="post" items="${posts}">
        <div class="post-card">
            <h3><a href="${pageContext.request.contextPath}/blog/view?id=${post.id}">
                ${post.title}
            </a></h3>
            <p class="post-meta">
                By ${post.authorName} • 
                <fmt:formatDate value="${post.createdAt}" pattern="MMM dd, yyyy" />
            </p>
            <p class="post-excerpt">
                ${fn:substring(post.content, 0, 200)}...
            </p>
            <div class="post-tags">
                <c:forEach var="tag" items="${post.tags}">
                    <span class="tag">${tag}</span>
                </c:forEach>
            </div>
            <a href="${pageContext.request.contextPath}/blog/view?id=${post.id}" 
               class="btn btn-secondary">Read More</a>
        </div>
    </c:forEach>
</div>

</main>
</body>
</html>