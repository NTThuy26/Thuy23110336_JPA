<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Danh sách danh mục</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: #f5f5f5;
        padding: 20px;
    }
    h2 {
        color: #333;
    }
    a.button {
        padding: 6px 12px;
        background: #3498db;
        color: #fff;
        text-decoration: none;
        border-radius: 3px;
    }
    a.button:hover {
        background: #2980b9;
    }
    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 15px;
    }
    th, td {
        border: 1px solid #ccc;
        padding: 8px;
        text-align: center;
    }
    th {
        background: #3498db;
        color: #fff;
    }
    tr:nth-child(even) {
        background: #f9f9f9;
    }
</style>
</head>
<body>
    <h2>Danh sách danh mục</h2>
    <a href="${pageContext.request.contextPath}/admin/category/add" class="button">+ Thêm danh mục</a>
    <table>
        <tr>
            <th>ID</th>
            <th>Tên danh mục</th>
            <th>Hành động</th>
        </tr>
        <c:forEach items="${listcate}" var="c">
            <tr>
                <td>${c.id}</td>
                <td>${c.categoryname}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/admin/category/edit?id=${c.id}">Cập nhật</a> |
                    <a href="${pageContext.request.contextPath}/admin/category/delete?id=${c.id}">Xóa</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
