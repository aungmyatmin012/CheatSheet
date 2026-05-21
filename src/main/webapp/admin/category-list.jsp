<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
           prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Category List</title>

<style>
body{
    margin:0;
    font-family:Arial, sans-serif;
    background:#f1f5f9;
    color:#0f172a;
}

.container{
    max-width:900px;
    margin:40px auto;
    background:white;
    padding:30px;
    border-radius:18px;
    box-shadow:0 8px 24px rgba(15,23,42,0.08);
}

.header{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:25px;
}

.header h2{
    margin:0;
    font-size:28px;
}

.add-btn{
    background:#2563eb;
    color:white;
    padding:10px 16px;
    border-radius:10px;
    text-decoration:none;
    font-weight:bold;
}

table{
    width:100%;
    border-collapse:collapse;
}

th{
    background:#0f172a;
    color:white;
    text-align:left;
    padding:14px;
}

td{
    padding:14px;
    border-bottom:1px solid #e2e8f0;
}

tr:hover{
    background:#f8fafc;
}

.edit-btn,
.delete-btn{
    text-decoration:none;
    padding:7px 12px;
    border-radius:8px;
    font-size:13px;
    font-weight:bold;
}

.edit-btn{
    background:#facc15;
    color:#0f172a;
}

.delete-btn{
    background:#ef4444;
    color:white;
}

.back-btn{
    display:inline-block;
    margin-top:22px;
    text-decoration:none;
    color:#2563eb;
    font-weight:bold;
}
</style>
</head>

<body>

<div class="container">

    <div class="header">

        <h2>📁 Category List</h2>

        <a href="add-category.jsp"
           class="add-btn">
            ➕ Add Category
        </a>

    </div>

    <table>

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="c" items="${categories}">

            <tr>
                <td>${c.id}</td>
                <td>${c.name}</td>
                <td>
                    <a href="edit-category?id=${c.id}"
                       class="edit-btn">
                        Edit
                    </a>

                    <a href="delete-category?id=${c.id}"
                       class="delete-btn"
                       onclick="return confirm('Delete?')">
                        Delete
                    </a>
                </td>
            </tr>

        </c:forEach>

    </table>

    <a href="/Servlet_OJT/admin/dashboard"
       class="back-btn">
        ← Back to Dashboard
    </a>

</div>

</body>
</html>