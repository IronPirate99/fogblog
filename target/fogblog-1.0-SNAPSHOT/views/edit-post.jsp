<%@ include file="header.jsp" %>

<div class="editor-container">
    <h2>Edit Post</h2>
    
    <form action="${pageContext.request.contextPath}/blog/update" method="post">
        <input type="hidden" name="id" value="${post.id}">
        
        <div class="form-group">
            <label for="title">Title:</label>
            <input type="text" id="title" name="title" required 
                   value="${post.title}">
        </div>
        
        <div class="form-group">
            <label for="content">Content:</label>
            <textarea id="content" name="content" rows="15" required>${post.content}</textarea>
        </div>
        
        <div class="form-group">
            <label for="tags">Tags (comma-separated):</label>
            <input type="text" id="tags" name="tags" 
                   value="${fn:join(post.tags, ',')}">
        </div>
        
        <div class="form-actions">
            <a href="${pageContext.request.contextPath}/blog/view?id=${post.id}" 
               class="btn btn-secondary">Cancel</a>
            <button type="submit" class="btn btn-primary">Update Post</button>
        </div>
    </form>
</div>

</main>
</body>
</html>