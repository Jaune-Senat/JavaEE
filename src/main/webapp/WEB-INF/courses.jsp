<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste de Courses</title>
    <style>
        body { font-family: Arial; max-width: 600px; margin: 50px auto; }
        ul { list-style: none; padding: 0; }
        li { background: #f0f0f0; padding: 10px; margin: 5px 0; border-radius: 5px; }
        li:before { content: "✓ "; color: green; font-weight: bold; }
    </style>
</head>
<body>
    <h1>Ma Liste de Courses</h1>
    <p>Nombre d'articles : <strong>${listCourses.size()}</strong></p>
    
    <ul>
        <c:forEach var="article" items="${listCourses}" varStatus="status">
        	<li>${status.index + 1 }. ${article}</li>
        </c:forEach>
    </ul>
    
    <a href="courses">Rafraîchir</a>
</body>
</html>