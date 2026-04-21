<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<h3 class="mb-1">&#11088; Recipe Recommendations</h3>
<p class="text-muted mb-4">
    Based on the first user in the XML:
    <strong>${userName}</strong> &mdash;
    skill: <span class="badge bg-warning text-dark">${userSkill}</span>
    &nbsp;preferred cuisine: <span class="badge bg-secondary">${userCuisine}</span>
</p>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<!-- Req 6: by skill level -->
<div class="card shadow-sm mb-4">
    <div class="card-header bg-warning text-dark fw-semibold">
        Requirement 6 &mdash; Recipes matching skill level: <strong>${userSkill}</strong>
        <span class="badge bg-dark ms-2">${bySkill.size()} results</span>
    </div>
    <div class="card-body p-0">
        <c:choose>
            <c:when test="${empty bySkill}">
                <p class="p-3 text-muted mb-0">No recipes found for skill level "${userSkill}".</p>
            </c:when>
            <c:otherwise>
                <table class="table table-hover mb-0">
                    <thead class="table-light">
                        <tr><th>#</th><th>Title</th><th>Cuisine Types</th><th>Difficulty</th><th></th></tr>
                    </thead>
                    <tbody>
                        <c:forEach var="r" items="${bySkill}" varStatus="s">
                            <tr>
                                <td>${s.index + 1}</td>
                                <td><strong>${r.title}</strong></td>
                                <td>
                                    <span class="badge bg-secondary me-1">${r.cuisine1}</span>
                                    <span class="badge bg-secondary">${r.cuisine2}</span>
                                </td>
                                <td><span class="badge bg-warning text-dark">${r.difficulty}</span></td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/recipe?id=${r.id}"
                                       class="btn btn-sm btn-outline-primary">Details</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<!-- Req 7: by skill level + cuisine -->
<div class="card shadow-sm">
    <div class="card-header bg-success text-white fw-semibold">
        Requirement 7 &mdash; Recipes matching skill: <strong>${userSkill}</strong>
        &amp; cuisine: <strong>${userCuisine}</strong>
        <span class="badge bg-light text-dark ms-2">${bySkillAndCuisine.size()} results</span>
    </div>
    <div class="card-body p-0">
        <c:choose>
            <c:when test="${empty bySkillAndCuisine}">
                <p class="p-3 text-muted mb-0">No recipes found for that skill + cuisine combination.</p>
            </c:when>
            <c:otherwise>
                <table class="table table-hover mb-0">
                    <thead class="table-light">
                        <tr><th>#</th><th>Title</th><th>Cuisine Types</th><th>Difficulty</th><th></th></tr>
                    </thead>
                    <tbody>
                        <c:forEach var="r" items="${bySkillAndCuisine}" varStatus="s">
                            <tr>
                                <td>${s.index + 1}</td>
                                <td><strong>${r.title}</strong></td>
                                <td>
                                    <span class="badge bg-secondary me-1">${r.cuisine1}</span>
                                    <span class="badge bg-secondary">${r.cuisine2}</span>
                                </td>
                                <td><span class="badge bg-warning text-dark">${r.difficulty}</span></td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/recipe?id=${r.id}"
                                       class="btn btn-sm btn-outline-primary">Details</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<%@ include file="footer.jsp" %>
