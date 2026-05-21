<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Favorites</title>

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

.title{
    font-size:36px;
    margin-bottom:25px;
}

.grid{
    display:flex;
    flex-wrap:wrap;
    gap:25px;
}

.card{
    width:280px;

    background:white;
    color:#0f172a;
    border-radius:18px;
    padding:25px;
    box-shadow:0 10px 30px rgba(0,0,0,0.25);
}

.card h3{
    margin-top:0;
}

.meta{
    color:#64748b;
    font-size:14px;
}

.content{
    color:#334155;
    line-height:1.6;
    min-height:80px;
    white-space:pre-wrap;
}

.read-btn{
    display:inline-block;
    margin-top:15px;
    padding:10px 16px;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
    color:white;
    text-decoration:none;
    border-radius:10px;
    font-weight:600;
}
</style>
</head>

<body>

<jsp:include page="/components/navbar.jsp" />

<div class="container">

    <h1 class="title">❤️ My Favorites</h1>

    <div class="grid">

        <c:forEach var="cs" items="${list}">

            <div class="card">

                <h3>${cs.title}</h3>

                <p class="meta">
                    👤 ${cs.creator}
                    <br>
                    👁 ${cs.views} views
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

                <a href="/Servlet_OJT/user/favorite/toggle?id=${cs.id}"
                   onclick="return confirm('Remove from favorites?')"
                   style="
                      display:inline-block;
                      margin-top:10px;
                      margin-left:10px;
                      padding:10px 16px;
                      background:#ef4444;
                      color:white;
                      text-decoration:none;
                      border-radius:10px;
                      font-weight:600;
                   ">

                    ❌ Remove

                </a>

            </div>

        </c:forEach>

    </div>

    <c:if test="${empty list}">
        <p>No favorites yet.</p>
    </c:if>

</div>

</body>
</html>