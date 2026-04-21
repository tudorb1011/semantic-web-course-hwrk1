<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:param name="userSkillLevel" select="'Beginner'"/>
    <xsl:param name="userName"       select="'User'"/>
    <xsl:param name="contextPath"    select="''"/>

    <xsl:template match="/">
        <html lang="en">
            <head>
                <meta charset="UTF-8"/>
                <meta name="viewport" content="width=device-width, initial-scale=1"/>
                <title>All Recipes – Recipe Recommender</title>
                <link rel="stylesheet"
                      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"/>
                <link rel="stylesheet"
                      href="{$contextPath}/css/style.css"/>
            </head>
            <body>
                <nav class="navbar navbar-expand-lg navbar-dark bg-success">
                    <div class="container-fluid">
                        <a class="navbar-brand fw-bold" href="{$contextPath}/">Recipe Recommender</a>
                        <button class="navbar-toggler" type="button"
                                data-bs-toggle="collapse" data-bs-target="#nav">
                            <span class="navbar-toggler-icon"/>
                        </button>
                        <div class="collapse navbar-collapse" id="nav">
                            <ul class="navbar-nav ms-auto">
                                <li class="nav-item">
                                    <a class="nav-link active" href="{$contextPath}/recipes">All Recipes</a>
                                </li>
                                <li class="nav-item">
                                    <a class="nav-link" href="{$contextPath}/recommend">Recommendations</a>
                                </li>
                                <li class="nav-item">
                                    <a class="nav-link" href="{$contextPath}/filter-cuisine">Filter by Cuisine</a>
                                </li>
                                <li class="nav-item">
                                    <a class="nav-link" href="{$contextPath}/add-recipe">Add Recipe</a>
                                </li>
                                <li class="nav-item">
                                    <a class="nav-link" href="{$contextPath}/users">Users</a>
                                </li>
                                <li class="nav-item">
                                    <a class="nav-link" href="{$contextPath}/add-user">Add User</a>
                                </li>
                            </ul>
                        </div>
                    </div>
                </nav>

                <div class="container mt-4">
                    <h2 class="mb-1">All Recipes</h2>
                    <p class="text-muted mb-3">
                        Viewing as <strong><xsl:value-of select="$userName"/></strong>
                        (skill: <strong><xsl:value-of select="$userSkillLevel"/></strong>)
                        &#160;&#8212;&#160;
                        <span style="background:#fff3cd;padding:2px 8px;border-radius:4px;">yellow</span>
                        = matches your skill level &#160;|&#160;
                        <span style="background:#d1e7dd;padding:2px 8px;border-radius:4px;">green</span>
                        = other levels
                    </p>

                    <table class="table table-bordered align-middle">
                        <thead class="table-dark">
                            <tr>
                                <th>#</th>
                                <th>Title</th>
                                <th>Cuisine Types</th>
                                <th>Difficulty</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            <xsl:for-each select="recipes/recipe">
                                <xsl:variable name="bg">
                                    <xsl:choose>
                                        <xsl:when test="difficultyLevel = $userSkillLevel">background-color:#fff3cd;</xsl:when>
                                        <xsl:otherwise>background-color:#d1e7dd;</xsl:otherwise>
                                    </xsl:choose>
                                </xsl:variable>
                                <tr style="{$bg}">
                                    <td><xsl:value-of select="position()"/></td>
                                    <td><strong><xsl:value-of select="title"/></strong></td>
                                    <td>
                                        <xsl:for-each select="cuisineTypes/cuisineType">
                                            <span class="badge bg-secondary me-1">
                                                <xsl:value-of select="."/>
                                            </span>
                                        </xsl:for-each>
                                    </td>
                                    <td>
                                        <xsl:choose>
                                            <xsl:when test="difficultyLevel = 'Beginner'">
                                                <span class="badge bg-success">Beginner</span>
                                            </xsl:when>
                                            <xsl:when test="difficultyLevel = 'Intermediate'">
                                                <span class="badge bg-warning text-dark">Intermediate</span>
                                            </xsl:when>
                                            <xsl:otherwise>
                                                <span class="badge bg-danger">Advanced</span>
                                            </xsl:otherwise>
                                        </xsl:choose>
                                    </td>
                                    <td>
                                        <a href="{$contextPath}/recipe?id={@id}"
                                           class="btn btn-sm btn-primary">View Details</a>
                                    </td>
                                </tr>
                            </xsl:for-each>
                        </tbody>
                    </table>
                </div>

                <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"/>
            </body>
        </html>
    </xsl:template>

</xsl:stylesheet>
