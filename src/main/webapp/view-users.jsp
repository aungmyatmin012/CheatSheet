<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri=
"http://java.sun.com/jsp/jstl/core"
prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Viewed Users</title>

<style>

body{
    margin:0;
    font-family:Arial;
    background:
    linear-gradient(135deg,#0f172a,#1e293b);
    min-height:100vh;
    color:white;
}

.container{
    max-width:700px;
    margin:50px auto;
    background:white;
    color:#0f172a;
    padding:30px;
    border-radius:18px;
}

.title{
    margin-top:0;
    margin-bottom:25px;
}

.user{
    padding:14px;
    background:#f8fafc;
    border-radius:10px;
    margin-bottom:10px;
}

.back-btn{
    display:inline-block;
    margin-top:20px;
    padding:10px 18px;
    background:#2563eb;
    color:white;
    text-decoration:none;
    border-radius:10px;
}

</style>

</head>

<body>

<jsp:include page="/components/navbar.jsp" />

<div class="container">

    <h1 class="title">
        👁 Viewed Users
    </h1>

    <c:if test="${empty users}">

        <p>No views yet.</p>

    </c:if>

    <c:forEach var="u"
               items="${users}">

        <div class="user">

            👤 ${u}

        </div>

    </c:forEach>

    <a href="javascript:history.back()"
       class="back-btn">

        ← Back

    </a>

</div>

</body>
</html>