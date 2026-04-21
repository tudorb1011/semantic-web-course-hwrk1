# Recipe Recommender

**Subject:** Web and Semantic Web Application Development
**Student:** Balba Tudor
**Group:** 1241EA

## Description

A Java web application built with Maven and deployed on Apache Tomcat, that facilitates the recommendation of suitable recipes to a user based on their cooking skill level and preferred cuisine type. The application uses Java Servlets and JSP for the web layer, XML files for data storage, DTD and XSD for schema validation, XSLT for rendering, and XPath/XQuery (via Saxon HE) for querying data.

## Repository

https://github.com/tudorb1011/semantic-web-course-hwrk1

## Features

- 20 recipes stored in XML format with DTD schema
- User data stored in XML format with XSD schema
- Recipe list displayed via XSLT with skill-level color coding
- Recipe recommendations using XQuery (by skill level, by skill + cuisine)
- Filter recipes by cuisine type using XQuery
- Recipe detail view using XPath
- Forms to add recipes and users with input validation
