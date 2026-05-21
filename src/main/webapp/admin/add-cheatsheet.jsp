<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add CheatSheet</title>
</head>
<body>

<h1>Add CheatSheet</h1>

<a href="/Servlet_OJT/admin/list-cheatsheet" class="add-btn">
    Cheatsheet List
</a>

<form action="add-cheatsheet"
      method="post">

    <input type="text"
           name="title"
           placeholder="Title">

    <br><br>

    <textarea name="content"
              rows="10"
              cols="40"
              placeholder="Content"></textarea>

    <br><br>

    <select name="categoryId">

        <c:forEach var="c"
                   items="${categories}">

            <option value="${c.id}">
                ${c.name}
            </option>

        </c:forEach>

    </select>

    <br><br> <br><br> <br><br> <br><br>

    <button type="submit">
        Add CheatSheet
    </button>

</form>

</body>
</html>