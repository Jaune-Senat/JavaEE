<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Table de Multiplication</title>
    <style>
        body { font-family: Arial; max-width: 600px; margin: 50px auto; text-align: center; }
        table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        th, td { border: 1px solid #ddd; padding: 12px; }
        th { background: #007bff; color: white; }
        tr:nth-child(even) { background: #f2f2f2; }
    </style>
</head>
<body>
    <h1>Table de Multiplication de ${nombre}</h1>
    
    <table>
        <thead>
            <tr>
                <th>Opération</th>
                <th>Résultat</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="i" begin="1" end="10">
                <tr>
                    <td>${nombre} × ${i}</td>
                    <td><strong>${nombre * i}</strong></td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <form method="get" action="table">
        <label>Choisir un nombre :</label>
        <input type="number" name="nombre" value="${nombre}" min="1" max="100">
        <button type="submit">Afficher</button>
    </form>
</body>
</html>