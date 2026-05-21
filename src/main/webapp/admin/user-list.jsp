<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
           prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>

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
    gap:15px;
    margin-bottom:25px;
}

.title{
    margin:0;
    font-size:30px;
}

.search-form{
    display:flex;
    gap:10px;
}

.search-input{
    padding:10px 14px;
    border:1px solid #cbd5e1;
    border-radius:10px;
    outline:none;
    font-size:14px;
}

.search-btn{
    border:none;
    background:#2563eb;
    color:white;
    padding:10px 15px;
    border-radius:10px;
    cursor:pointer;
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
}

tr:hover{
    background:#f8fafc;
}

.role{
    display:inline-block;
    padding:6px 10px;
    border-radius:999px;
    background:#dbeafe;
    color:#2563eb;
    font-size:12px;
    font-weight:bold;
}

.password{
    color:#94a3b8;
    font-size:13px;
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

    .search-form,
    .search-input{
        width:100%;
    }
}
</style>
</head>

<body>

<div class="container">

    <div class="top-bar">

        <h1 class="title">👤 User List</h1>

        <form action="/Servlet_OJT/admin/user-list"
              method="get"
              class="search-form">

            <input type="text"
                   name="email"
                   placeholder="Search by email"
                   value="${param.email}"
                   class="search-input">

            <button type="submit"
                    class="search-btn">
                Search
            </button>

        </form>

    </div>

    <div class="table-container">

        <table>

            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Password</th>
                <th>Role</th>
                <th>Action</th>
            </tr>

            <c:forEach var="u" items="${list}">

                <tr>
                    <td>${u.id}</td>

                    <td><b>${u.name}</b></td>

                    <td>${u.email}</td>

                    <td class="password">${u.password}</td>

                    <td>
                        <span class="role">
                            ${u.role}
                        </span>
                    </td>

                    <td>
                        <a href="/Servlet_OJT/admin/edit-user?id=${u.id}"
                           class="edit-btn">
                            Edit
                        </a>

                        <a href="/Servlet_OJT/admin/delete-user?id=${u.id}"
                           class="delete-btn"
                           onclick="return confirm('Are you sure to delete this user?')">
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