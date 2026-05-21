<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>CheatSheets</title>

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

.page-title{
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
    font-size:22px;
}

.meta{
    color:#64748b;
    font-size:14px;
    margin-bottom:15px;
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
</style>

</head>

<body>

<!-- NAVBAR -->
<jsp:include page="/components/navbar.jsp" />

<div class="container">

    <h1 class="page-title">
        📄 CheatSheets
    </h1>

    <div class="grid">

        <c:forEach var="cs" items="${list}">

            <div class="card">

                <!-- TITLE -->
                <h3>
                    ${cs.title}
                </h3>

                <!-- CREATOR -->
                <p class="meta">

                    👤 By:

                    <a href="/Servlet_OJT/user/profile?id=${cs.userId}"
                       style="
                           color:#2563eb;
                           text-decoration:none;
                           font-weight:700;
                       ">

                        ${cs.creator}

                    </a>

                </p>

                <!-- CONTENT -->
                <p class="content">

                    ${cs.content}

                </p>

                <!-- READ MORE -->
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