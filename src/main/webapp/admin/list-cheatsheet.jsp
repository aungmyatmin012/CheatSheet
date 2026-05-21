<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
           prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>CheatSheet List</title>

<style>
body{
    margin:0;
    font-family:Arial, sans-serif;
    background:#f1f5f9;
    color:#0f172a;
}

.container{
    max-width:1100px;
    margin:40px auto;
    background:white;
    padding:30px;
    border-radius:18px;
    box-shadow:0 8px 24px rgba(15,23,42,0.08);
}

.top-bar{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:25px;
    gap:15px;
}

h1{
    margin:0;
    font-size:30px;
}

.add-btn{
    background:#2563eb;
    color:white;
    padding:10px 16px;
    border-radius:10px;
    text-decoration:none;
    font-weight:bold;
}

.table-container{
    overflow-x:auto;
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
    vertical-align:top;
}

tr:hover{
    background:#f8fafc;
}

.content-cell{
    max-width:420px;
    color:#475569;
    line-height:1.5;
    white-space:pre-wrap;
    word-break:break-word;
}

.edit-btn,
.delete-btn{
    display:inline-block;
    text-decoration:none;
    padding:7px 12px;
    border-radius:8px;
    font-size:13px;
    font-weight:bold;
    margin-right:6px;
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

@media(max-width:700px){
    .container{
        margin:20px;
        padding:20px;
    }

    .top-bar{
        flex-direction:column;
        align-items:flex-start;
    }
}
</style>
</head>

<body>

<div class="container">

    <div class="top-bar">

        <h1>📄 CheatSheet List</h1>

        <a href="/Servlet_OJT/admin/add-cheatsheet"
           class="add-btn">
            ➕ Add CheatSheet
        </a>

    </div>

    <div class="table-container">

        <table>

            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Content</th>
                <th>Category ID</th>
                <th>Action</th>
            </tr>

            <c:forEach var="c" items="${list}">

                <tr>

                    <td>${c.id}</td>

                    <td>
                        <b>${c.title}</b>
                    </td>

                    <td class="content-cell">
                        ${c.content}
                    </td>

                    <td>${c.categoryId}</td>

                    <td>
                        <a href="/Servlet_OJT/admin/edit-cheatsheet?id=${c.id}"
                           class="edit-btn">
                            Edit
                        </a>

                        <a href="/Servlet_OJT/admin/delete-cheatsheet?id=${c.id}"
                           class="delete-btn"
                           onclick="return confirm('Delete this CheatSheet?')">
                            Delete
                        </a>
                    </td>

                </tr>

            </c:forEach>

        </table>

    </div>

    <a href="/Servlet_OJT/admin/dashboard"
       class="back-btn">
        ← Back to Dashboard
    </a>

</div>

</body>
</html>