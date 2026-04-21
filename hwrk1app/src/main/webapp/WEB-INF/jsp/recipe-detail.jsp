<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<nav aria-label="breadcrumb">
    <ol class="breadcrumb">
        <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/recipes">All Recipes</a></li>
        <li class="breadcrumb-item active">Recipe Detail</li>
    </ol>
</nav>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<c:if test="${empty error}">
    <div class="card shadow-sm" style="max-width:540px;">
        <div class="card-header bg-success text-white">
            <h4 class="mb-0">&#127860; ${title}</h4>
        </div>
        <div class="card-body">
            <table class="table table-borderless mb-0">
                <tr>
                    <th class="text-muted" style="width:40%">Recipe ID</th>
                    <td><code>${recipeId}</code></td>
                </tr>
                <tr>
                    <th class="text-muted">Cuisine Types</th>
                    <td>
                        <span class="badge bg-secondary me-1">${cuisine1}</span>
                        <span class="badge bg-secondary">${cuisine2}</span>
                    </td>
                </tr>
                <tr>
                    <th class="text-muted">Difficulty Level</th>
                    <td>
                        <c:choose>
                            <c:when test="${difficulty == 'Beginner'}">
                                <span class="badge bg-success fs-6">${difficulty}</span>
                            </c:when>
                            <c:when test="${difficulty == 'Intermediate'}">
                                <span class="badge bg-warning text-dark fs-6">${difficulty}</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge bg-danger fs-6">${difficulty}</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </table>
        </div>
        <div class="card-footer">
            <a href="${pageContext.request.contextPath}/recipes" class="btn btn-outline-success btn-sm">
                &larr; Back to All Recipes
            </a>
        </div>
    </div>
</c:if>

<%@ include file="footer.jsp" %>
