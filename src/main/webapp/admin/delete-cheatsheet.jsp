<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete CheatSheet</title>
</head>
<body>

<h1>Delete CheatSheet</h1>

<p>
Are you sure you want to delete this cheatsheet?
</p>

<form action="/Servlet_OJT/admin/delete-cheatsheet"
      method="get">

    <input type="hidden"
           name="id"
           value="${param.id}">

    <button type="submit">
        Yes Delete
    </button>

</form>

<br>

<a href="/Servlet_OJT/admin/list-cheatsheet">
    Cancel
</a>

</body>
</html>