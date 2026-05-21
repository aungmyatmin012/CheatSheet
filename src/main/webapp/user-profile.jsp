<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Profile</title>

<style>
body{
    margin:0;
    font-family:Arial;
    background:linear-gradient(135deg,#0f172a,#1e293b);
    min-height:100vh;
    color:white;
}

.container{
    padding:40px;
}

.profile-card{
    background:white;
    color:#0f172a;
    padding:30px;
    border-radius:22px;
    box-shadow:0 12px 35px rgba(0,0,0,0.25);
    margin-bottom:35px;
}

.profile-card h1{
    margin-top:0;
    font-size:34px;
}

.profile-card p{
    color:#64748b;
}

.grid{
    display:grid;
    grid-template-columns:repeat(auto-fill, minmax(280px, 1fr));
    gap:25px;
}

.card{
    background:white;
    color:#0f172a;
    border-radius:18px;
    padding:25px;
    box-shadow:0 10px 30px rgba(0,0,0,0.25);
    box-sizing:border-box;
}

.card h3{
    margin-top:0;
}

.meta{
    color:#64748b;
    font-size:14px;
    line-height:1.8;
}

.content{
    color:#334155;
    line-height:1.6;
    min-height:90px;
    white-space:pre-wrap;
}

.read-btn{
    display:inline-block;
    margin-top:18px;
    padding:10px 16px;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
    color:white;
    text-decoration:none;
    border-radius:10px;
    font-weight:600;
}

.empty{
    color:#cbd5e1;
    font-size:18px;
}
</style>

</head>

<body>

<div class="container">

<!-- NAVBAR -->
<jsp:include page="/components/navbar.jsp" />

    <div class="profile-card">

        <h1>👤 ${profileUser.name}</h1>

        <p>
            Email: ${profileUser.email}
        </p>

        <p>
            Published CheatSheets: ${list.size()}
        </p>

    </div>

    <h2>📄 Uploaded CheatSheets</h2>

    <c:if test="${empty list}">
        <p class="empty">
            No published CheatSheets yet.
        </p>
    </c:if>

    <div class="grid">

        <c:forEach var="cs" items="${list}">

            <div class="card">

                <h3>${cs.title}</h3>

                <p class="meta">
                    📁 ${cs.categoryName}
                    <br>
                    👁 ${cs.views} views
                    &nbsp; | &nbsp;
                    💬 ${cs.commentCount} comments
                    <br>
                    🕒 ${cs.createdAt}
                </p>

                <div class="content">
                    ${cs.content}
                </div>

                <a href="/Servlet_OJT/cheatsheet?id=${cs.id}"
                   class="read-btn">
                    Read More
                </a>

            </div>

        </c:forEach>

    </div>

</div>

</body>
</html>