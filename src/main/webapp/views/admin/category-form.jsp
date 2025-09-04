<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>${cate != null ? "Cập nhật" : "Thêm"} danh mục</h2>
	<form action="${pageContext.request.contextPath}/admin/category/${cate != null ? "edit" : "add"}" method="post">
	    <c:if test="${cate != null}">
	        <input type="hidden" name="id" value="${cate.id}" />
	    </c:if>
	    Tên danh mục: <input type="text" name="categoryname" value="${cate != null ? cate.categoryname : ""}"/><br/>
	    <button type="submit">Submit</button>
	</form>
		
</body>
</html>