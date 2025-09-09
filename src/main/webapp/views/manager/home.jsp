<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manager Home</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-4">
    <div class="alert alert-success">
        <h3>Welcome Manager - Your Categories</h3>
    </div>
    <table class="table table-bordered table-hover shadow">
        <thead class="table-primary">
        <tr>
            <th>ID</th>
            <th>Category Name</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="c" items="${listcate}">
            <tr>
                <td>${c.id}</td>
                <td>${c.categoryname}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
