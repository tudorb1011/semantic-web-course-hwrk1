<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<h3 class="mb-4">All Users</h3>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<div class="alert alert-info">
    The app always uses the <strong>first user</strong> in the list for recommendations and recipe coloring.
</div>

<table class="table table-bordered align-middle">
    <thead class="table-dark">
        <tr>
            <th>#</th>
            <th>Name</th>
            <th>Surname</th>
            <th>Cooking Skill</th>
            <th>Preferred Cuisine</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="u" items="${users}" varStatus="s">
            <tr ${s.index == 0 ? 'class="table-success"' : ''}>
                <td>${u.id}</td>
                <td>${u.name}</td>
                <td>${u.surname}</td>
                <td>
                    <c:choose>
                        <c:when test="${u.skill == 'Beginner'}">
                            <span class="badge bg-success">${u.skill}</span>
                        </c:when>
                        <c:when test="${u.skill == 'Intermediate'}">
                            <span class="badge bg-warning text-dark">${u.skill}</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge bg-danger">${u.skill}</span>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td><span class="badge bg-secondary">${u.cuisine}</span></td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<a href="${pageContext.request.contextPath}/add-user" class="btn btn-outline-success btn-sm">
    + Add User
</a>

<%@ include file="footer.jsp" %>
