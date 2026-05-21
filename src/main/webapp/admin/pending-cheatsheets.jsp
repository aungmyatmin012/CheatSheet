<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
           prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pending CheatSheets</title>

<style>
body{
    margin:0;
    font-family:Arial, sans-serif;
    background:#f1f5f9;
    color:#0f172a;
}

.container{
    max-width:1000px;
    margin:40px auto;
    padding:30px;
}

.header{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:25px;
}

.header h1{
    margin:0;
    font-size:30px;
}

.back-btn{
    text-decoration:none;
    color:#2563eb;
    font-weight:bold;
}

.card{
    background:white;
    padding:26px;
    border-radius:18px;
    margin-bottom:22px;
    box-shadow:0 8px 24px rgba(15,23,42,0.08);
    border:1px solid #e2e8f0;
}

.title{
    margin:0 0 12px;
    font-size:24px;
}

.meta{
    color:#64748b;
    font-size:14px;
    margin:6px 0;
}

.content{
    background:#f8fafc;
    padding:18px;
    border-radius:14px;
    margin:18px 0;
    white-space:pre-wrap;
    line-height:1.6;
    border:1px solid #e2e8f0;
}

.actions{
    display:flex;
    gap:12px;
    margin-top:15px;
}

.approve-btn,
.reject-btn{
    padding:9px 15px;
    border-radius:10px;
    font-weight:bold;
    cursor:pointer;
    border:none;
    text-decoration:none;
    font-size:14px;
}

.approve-btn{
    background:#22c55e;
    color:white;
}

.reject-btn{
    background:#ef4444;
    color:white;
}

.reject-box{
    margin-top:18px;
}

.reject-input{
    width:100%;
    padding:12px;
    border-radius:12px;
    border:1px solid #cbd5e1;
    box-sizing:border-box;
    resize:vertical;
    font-size:14px;
    outline:none;
}

.reject-input:focus{
    border-color:#2563eb;
}

.empty{
    background:white;
    padding:30px;
    border-radius:18px;
    color:#64748b;
    text-align:center;
    box-shadow:0 8px 24px rgba(15,23,42,0.08);
}
</style>
</head>

<body>

<div class="container">

    <div class="header">
        <h1>⏳ Pending CheatSheets</h1>

        <a href="/Servlet_OJT/admin/dashboard"
           class="back-btn">
            ← Back to Dashboard
        </a>
    </div>

    <c:if test="${empty list}">
        <div class="empty">
            No pending CheatSheets.
        </div>
    </c:if>

    <c:forEach var="cs" items="${list}">

        <div class="card">

            <h2 class="title">${cs.title}</h2>

            <p class="meta">👤 ${cs.creator}</p>
            <p class="meta">📁 ${cs.categoryName}</p>

            <div class="content">${cs.content}</div>

            <div class="actions">
                <a href="/Servlet_OJT/admin/approve-cheatsheet?id=${cs.id}"
                   class="approve-btn">
                    Approve
                </a>
            </div>

            <div class="reject-box">

                <form action="/Servlet_OJT/admin/reject-cheatsheet"
                      method="post">

                    <input type="hidden"
                           name="id"
                           value="${cs.id}">

                    <textarea name="reason"
                              required
                              placeholder="Reject reason..."
                              class="reject-input"
                              rows="3"></textarea>

                    <br><br>

                    <button type="submit"
                            class="reject-btn">
                        Reject
                    </button>

                </form>

            </div>

        </div>

    </c:forEach>

</div>

</body>
</html>