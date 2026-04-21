<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<h3 class="mb-4">&#43; Add a New Recipe</h3>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>
<c:if test="${not empty success}">
    <div class="alert alert-success">${success}</div>
</c:if>

<div class="card shadow-sm" style="max-width:560px;">
    <div class="card-body">
        <form method="post" action="${pageContext.request.contextPath}/add-recipe" novalidate>

            <div class="mb-3">
                <label for="title" class="form-label fw-semibold">Title <span class="text-danger">*</span></label>
                <input type="text" class="form-control" id="title" name="title"
                       value="${not empty title ? title : ''}" required>
            </div>

            <div class="mb-3">
                <label for="cuisine1" class="form-label fw-semibold">Cuisine Type 1 <span class="text-danger">*</span></label>
                <select class="form-select" id="cuisine1" name="cuisine1" required>
                    <option value="">-- Select --</option>
                    <c:forEach var="c" items="${cuisines}">
                        <option value="${c}" ${c == cuisine1 ? 'selected' : ''}>${c}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="mb-3">
                <label for="cuisine2" class="form-label fw-semibold">Cuisine Type 2 <span class="text-danger">*</span></label>
                <select class="form-select" id="cuisine2" name="cuisine2" required>
                    <option value="">-- Select --</option>
                    <c:forEach var="c" items="${cuisines}">
                        <option value="${c}" ${c == cuisine2 ? 'selected' : ''}>${c}</option>
                    </c:forEach>
                </select>
                <div class="form-text text-muted">Must be different from Cuisine Type 1.</div>
            </div>

            <div class="mb-4">
                <label for="difficultyLevel" class="form-label fw-semibold">Difficulty Level <span class="text-danger">*</span></label>
                <select class="form-select" id="difficultyLevel" name="difficultyLevel" required>
                    <option value="">-- Select --</option>
                    <c:forEach var="l" items="${levels}">
                        <option value="${l}" ${l == difficulty ? 'selected' : ''}>${l}</option>
                    </c:forEach>
                </select>
            </div>

            <button type="submit" class="btn btn-success">Save Recipe</button>
            <a href="${pageContext.request.contextPath}/recipes" class="btn btn-outline-secondary ms-2">Cancel</a>
        </form>
    </div>
</div>

<%@ include file="footer.jsp" %>
