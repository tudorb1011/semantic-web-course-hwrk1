<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<h3 class="mb-4">&#128100; Add a New User</h3>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>
<c:if test="${not empty warning}">
    <div class="alert alert-warning">${warning}</div>
</c:if>
<c:if test="${not empty success}">
    <div class="alert alert-success">${success}</div>
</c:if>

<div class="card shadow-sm" style="max-width:520px;">
    <div class="card-body">
        <form method="post" action="${pageContext.request.contextPath}/add-user" novalidate>

            <div class="mb-3">
                <label for="name" class="form-label fw-semibold">First Name <span class="text-danger">*</span></label>
                <input type="text" class="form-control" id="name" name="name"
                       value="${not empty param.name ? param.name : ''}" required>
            </div>

            <div class="mb-3">
                <label for="surname" class="form-label fw-semibold">Surname <span class="text-danger">*</span></label>
                <input type="text" class="form-control" id="surname" name="surname"
                       value="${not empty param.surname ? param.surname : ''}" required>
            </div>

            <div class="mb-3">
                <label for="cookingSkillLevel" class="form-label fw-semibold">Cooking Skill Level <span class="text-danger">*</span></label>
                <select class="form-select" id="cookingSkillLevel" name="cookingSkillLevel" required>
                    <option value="">-- Select --</option>
                    <c:forEach var="s" items="${skills}">
                        <option value="${s}">${s}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="mb-4">
                <label for="preferredCuisineType" class="form-label fw-semibold">Preferred Cuisine Type <span class="text-danger">*</span></label>
                <select class="form-select" id="preferredCuisineType" name="preferredCuisineType" required>
                    <option value="">-- Select --</option>
                    <c:forEach var="c" items="${cuisines}">
                        <option value="${c}">${c}</option>
                    </c:forEach>
                </select>
            </div>

            <button type="submit" class="btn btn-success">Save User</button>
            <a href="${pageContext.request.contextPath}/" class="btn btn-outline-secondary ms-2">Cancel</a>
        </form>
    </div>
</div>

<%@ include file="footer.jsp" %>
