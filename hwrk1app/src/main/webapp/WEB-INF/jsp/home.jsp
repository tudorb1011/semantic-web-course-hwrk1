<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<div class="row mb-4">
    <div class="col">
        <h2 class="fw-bold">Welcome to Recipe Recommender</h2>
        <p class="text-muted">Discover, manage and get personalised recipe suggestions.</p>
    </div>
</div>

<div class="row mb-4">
    <div class="col-md-5">
        <div class="card border-success shadow-sm">
            <div class="card-header bg-success text-white fw-semibold">
                Current User (first in XML)
            </div>
            <div class="card-body">
                <p class="mb-1"><strong>Name:</strong> ${userName} ${userSurname}</p>
                <p class="mb-1"><strong>Cooking skill:</strong>
                    <span class="badge bg-warning text-dark">${userSkill}</span>
                </p>
                <p class="mb-0"><strong>Preferred cuisine:</strong>
                    <span class="badge bg-secondary">${userCuisine}</span>
                </p>
            </div>
        </div>
    </div>
</div>

<div class="row g-3">
    <div class="col-md-4">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">All Recipes (XSL)</h5>
                <p class="card-text text-muted small">
                    View all recipes. Rows matching your skill level are highlighted in
                    <strong>yellow</strong>; others in <strong>green</strong>.
                </p>
                <a href="${pageContext.request.contextPath}/recipes"
                   class="btn btn-success btn-sm">View Recipes</a>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">Recommendations</h5>
                <p class="card-text text-muted small">
                    Get recipes recommended by skill level and by skill + preferred cuisine using XQuery.
                </p>
                <a href="${pageContext.request.contextPath}/recommend"
                   class="btn btn-success btn-sm">Get Recommendations</a>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">Filter by Cuisine</h5>
                <p class="card-text text-muted small">
                    Select a cuisine type and browse all matching recipes via XQuery.
                </p>
                <a href="${pageContext.request.contextPath}/filter-cuisine"
                   class="btn btn-success btn-sm">Filter Recipes</a>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">Add Recipe</h5>
                <p class="card-text text-muted small">
                    Submit a new recipe. Input is validated before being saved to the XML file.
                </p>
                <a href="${pageContext.request.contextPath}/add-recipe"
                   class="btn btn-outline-success btn-sm">Add Recipe</a>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">Add User</h5>
                <p class="card-text text-muted small">
                    Register a new user with a cooking skill level and preferred cuisine type.
                </p>
                <a href="${pageContext.request.contextPath}/add-user"
                   class="btn btn-outline-success btn-sm">Add User</a>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card h-100 shadow-sm">
            <div class="card-body">
                <h5 class="card-title">All Users</h5>
                <p class="card-text text-muted small">
                    View all registered users. The first user in the list is always used for recommendations.
                </p>
                <a href="${pageContext.request.contextPath}/users"
                   class="btn btn-outline-success btn-sm">View Users</a>
            </div>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>
