<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Edit User</h2>

<c:if test="${not empty error}">
    <p style="color:red;">${error}</p>
</c:if>

<form action="/Servlet_OJT/admin/edit-user" method="post">

    <input type="hidden" name="id" value="${user.id}" />

    Name:
    <input type="text" name="name" value="${user.name}" />
    <br><br>

    Email:
    <input type="text" name="email" value="${user.email}" />
    <br><br>

    Role:
    <select name="role">
        <option value="ADMIN" ${user.role=='ADMIN'?'selected':''}>ADMIN</option>
        <option value="USER" ${user.role=='USER'?'selected':''}>USER</option>
    </select>
    <br><br>

    Status:
    <select name="status">
        <option value="ACTIVE" ${user.status=='ACTIVE'?'selected':''}>ACTIVE</option>
        <option value="INACTIVE" ${user.status=='INACTIVE'?'selected':''}>INACTIVE</option>
    </select>
    <br><br>

    <button type="submit">Update</button>

</form>
</body>
</html>