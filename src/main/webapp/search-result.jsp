<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Result</title>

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

.header{
    margin-bottom:30px;
}

.header h1{
    font-size:36px;
    margin:0 0 10px;
}

.header p{
    color:#cbd5e1;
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
    font-size:24px;
}

.meta{
    color:#64748b;
    font-size:14px;
    line-height:1.8;
    margin-bottom:15px;
}

.content{
    color:#475569;
    line-height:1.7;
    min-height:90px;
    margin-bottom:20px;
}

.read-btn{
    display:inline-block;
    padding:10px 16px;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
    color:white;
    border-radius:10px;
    text-decoration:none;
    font-weight:700;
}

.empty{
    background:white;
    color:#64748b;
    padding:35px;
    border-radius:18px;
    text-align:center;
    box-shadow:0 12px 35px rgba(0,0,0,0.25);
}
</style>

</head>

<body>

<div class="container">

    <div class="header">
        <h1>🔍 Search Result</h1>
        <p>Keyword: "${keyword}"</p>
    </div>

    <div class="grid">

        <c:forEach var="cs" items="${list}">

            <div class="card">

                <h3>${cs.title}</h3>

                <p class="meta">
                    👤 ${cs.creator}
                    <br>
                    📁 ${cs.categoryName}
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

    <c:if test="${empty list}">
        <div class="empty">
            No result found.
        </div>
    </c:if>

</div>

</body>
</html>