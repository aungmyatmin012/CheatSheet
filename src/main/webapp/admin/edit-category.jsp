<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Category</title>
</head>
<body>

<h2>Edit Category</h2>

<form action="update-category" method="post">

    <input type="hidden"
           name="id"
           value="${category.id}">

    <input type="text"
           name="name"
           value="${category.name}">

    <button type="submit">
        Update
    </button>

</form>

</body>
</html>