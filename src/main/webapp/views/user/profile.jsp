<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<form action="${pageContext.request.contextPath}/user/profile" method="post" enctype="multipart/form-data">
    <input type="hidden" name="id" value="${user.id}"/>
    <div class="mb-3">
        <label>Fullname</label>
        <input type="text" name="fullname" class="form-control" value="${user.fullname}"/>
    </div>
    <div class="mb-3">
        <label>Phone</label>
        <input type="text" name="phone" class="form-control" value="${user.phone}"/>
    </div>
    <div class="mb-3">
        <label>Image</label>
        <input type="file" name="file" class="form-control"/>
        <c:if test="${not empty user.image}">
            <img src="${pageContext.request.contextPath}/uploads/${user.image}" width="120"/>
        </c:if>
    </div>
    <button class="btn btn-primary">Update</button>
</form>
