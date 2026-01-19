<%@ include file="header.jsp" %>

<div class="editor-container">
    <h2>Create New Post</h2>
    
    <form action="${pageContext.request.contextPath}/blog/create" method="post">
        <div class="form-group">
            <label for="title">Title:</label>
            <input type="text" id="title" name="title" required 
                   placeholder="Enter post title">
        </div>
        
        <div class="form-group">
            <label for="content">Content:</label>
            <textarea id="content" name="content" rows="15" required 
                      placeholder="Write your post content here..."></textarea>
        </div>
        
        <div class="form-group">
            <label for="tags">Tags (comma-separated):</label>
            <input type="text" id="tags" name="tags" 
                   placeholder="e.g., technology, programming, java">
        </div>
        
        <div class="form-actions">
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">
                Cancel
            </a>
            <button type="submit" class="btn btn-primary">Publish Post</button>
        </div>
    </form>
</div>

</main>
</body>
</html>