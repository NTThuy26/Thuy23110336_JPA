<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Danh mục</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: #f5f5f5;
        padding: 20px;
    }
    h2 {
        color: #333;
    }
    form {
        background: #fff;
        padding: 15px;
        border: 1px solid #ddd;
        border-radius: 5px;
        width: 300px;
    }
    label {
        display: block;
        margin-bottom: 5px;
    }
    input[type="text"] {
        width: 100%;
        padding: 6px;
        margin-bottom: 12px;
        border: 1px solid #ccc;
        border-radius: 3px;
    }
    button {
        background: #2ecc71;
        color: #fff;
        padding: 8px 12px;
        border: none;
        border-radius: 3px;
        cursor: pointer;
    }
    button:hover {
        background: #27ae60;
    }
</style>
</head>
<body>
    <h2>${cate != null ? "Cập nhật" : "Thêm"} danh mục</h2>
    <form action="${pageContext.request.contextPath}/admin/category/${cate != null ? "edit" : "add"}" method="post">
        <c:if test="${cate != null}">
            <input type="hidden" name="id" value="${cate.id}" />
        </c:if>
        <label for="categoryname">Tên danh mục:</label>
        <input type="text" id="categoryname" name="categoryname" value="${cate != null ? cate.categoryname : ""}"/>
        <button type="submit">Lưu</button>
    </form>
</body>
</html>
