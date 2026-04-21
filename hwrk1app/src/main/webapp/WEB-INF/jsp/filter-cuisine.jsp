<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<h3 class="mb-4">&#127859; Filter Recipes by Cuisine Type</h3>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<form method="get" action="${pageContext.request.contextPath}/filter-cuisine" class="row g-2 align-items-end mb-4">
    <div class="col-auto">
        <label for="cuisine" class="form-label fw-semibold">Cuisine Type</label>
        <select class="form-select" id="cuisine" name="cuisine">
            <option value="">-- Select a cuisine --</option>
            <c:forEach var="c" items="${cuisines}">
                <option value="${c}" ${c == selected ? 'selected' : ''}>${c}</option>
            </c:forEach>
        </select>
    </div>
    <div class="col-auto">
        <button type="submit" class="btn btn-success">Search</button>
    </div>
</form>

<c:if test="${not empty selected}">
    <h5 class="mb-3">
        Results for <span class="badge bg-secondary">${selected}</span>
        <span class="badge bg-dark ms-1">${results.size()} found</span>
    </h5>

    <c:choose>
        <c:when test="${empty results}">
            <div class="alert alert-info">No recipes found for cuisine type "${selected}".</div>
        </c:when>
        <c:otherwise>
            <div class="row g-3">
                <c:forEach var="r" items="${results}">
                    <div class="col-md-4">
                        <div class="card h-100 shadow-sm">
                            <div class="card-body">
                                <h6 class="card-title fw-bold">${r.title}</h6>
                                <p class="card-text mb-1">
                                    <span class="badge bg-secondary me-1">${r.cuisine1}</span>
                                    <span class="badge bg-secondary">${r.cuisine2}</span>
                                </p>
                                <p class="card-text">
                                    <c:choose>
                                        <c:when test="${r.difficulty == 'Beginner'}">
                                            <span class="badge bg-success">${r.difficulty}</span>
                                        </c:when>
                                        <c:when test="${r.difficulty == 'Intermediate'}">
                                            <span class="badge bg-warning text-dark">${r.difficulty}</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-danger">${r.difficulty}</span>
                                        </c:otherwise>
                                    </c:choose>
                                </p>
                            </div>
                            <div class="card-footer bg-transparent">
                                <a href="${pageContext.request.contextPath}/recipe?id=${r.id}"
                                   class="btn btn-sm btn-outline-primary">View Details</a>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:otherwise>
    </c:choose>
</c:if>

<%@ include file="footer.jsp" %>
