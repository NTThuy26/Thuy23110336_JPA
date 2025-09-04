<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Danh sách danh mục</h2>
	<a href="${pageContext.request.contextPath}/admin/category/add">Thêm danh mục</a>
	<table border="1">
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