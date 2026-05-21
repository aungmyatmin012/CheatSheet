<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My CheatSheets</title>

<style>
body{
    margin:0;
    font-family:Arial;
    background:linear-gradient(135deg,#0f172a,#1e293b);
    min-height:100vh;
    color:white;
}

.wrapper{
    max-width:1250px;
    margin:0 auto;
    padding:45px 35px;
}

.page-header{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:35px;
}

.page-title{
    margin:0;
    font-size:34px;
    font-weight:800;
}

.create-link{
    padding:12px 18px;
    border-radius:12px;
    text-decoration:none;
    color:white;
    font-weight:700;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
}

.grid{
    display:grid;
    grid-template-columns:repeat(auto-fill, minmax(320px, 320px));
    gap:24px;
}

.card{
    background:white;
    color:#0f172a;
    border-radius:22px;
    padding:24px;
    box-shadow:0 16px 38px rgba(0,0,0,0.25);
}

.card-title{
    margin:0 0 14px;
    font-size:24px;
    font-weight:800;
}

.content{
    min-height:130px;
    max-height:180px;
    overflow:hidden;
    background:#f8fafc;
    border:1px solid #e2e8f0;
    border-radius:16px;
    padding:18px;
    color:#334155;
    line-height:1.7;
    white-space:pre-wrap;
    margin-bottom:18px;
}

.read-btn{
    display:inline-block;
    margin-top:18px;
    padding:10px 16px;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
    color:white;
    text-decoration:none;
    border-radius:12px;
    font-weight:700;
}

.status-row{
    display:flex;
    align-items:center;
    gap:10px;
    margin-bottom:16px;
}

.status-label{
    color:#475569;
    font-weight:700;
}

.badge{
    padding:7px 14px;
    border-radius:999px;
    font-size:13px;
    font-weight:800;
}

.pending{
    background:#fef3c7;
    color:#92400e;
}

.published{
    background:#dcfce7;
    color:#166534;
}

.rejected{
    background:#fee2e2;
    color:#991b1b;
}

.reason-box{
    margin:14px 0;
    padding:14px;
    border-radius:14px;
    background:#fff1f2;
    border-left:5px solid #ef4444;
    color:#7f1d1d;
    line-height:1.6;
}

.meta{
    margin-top:16px;
    padding-top:14px;
    border-top:1px solid #e2e8f0;
    color:#64748b;
    font-size:14px;
    line-height:1.8;
}

.empty{
    background:white;
    color:#64748b;
    padding:35px;
    border-radius:20px;
    text-align:center;
    box-shadow:0 12px 30px rgba(0,0,0,0.18);
}

@media(max-width:760px){
    .page-header{
        flex-direction:column;
        align-items:flex-start;
        gap:16px;
    }

    .grid{
        grid-template-columns:1fr;
    }
}
</style>
</head>

<body>

<jsp:include page="/components/navbar.jsp" />

<div class="wrapper">

    <div class="page-header">
        <h1 class="page-title">📄 My CheatSheets</h1>

        <!-- <a href="/Servlet_OJT/user/cheatsheet/new"
           class="create-link">
            ➕ Create New
        </a> -->
    </div>

    <c:if test="${empty list}">
        <div class="empty">
            No CheatSheets Yet.
        </div>
    </c:if>

    <div class="grid">

        <c:forEach var="cs" items="${list}">

            <div class="card">

                <h3 class="card-title">
                    ${cs.title}
                </h3>

                <div class="content">
                    ${cs.content}
                </div>

                <div class="status-row">

                    <span class="status-label">
                        Status:
                    </span>

                    <c:if test="${cs.status == 'pending'}">
                        <span class="badge pending">⏳ Pending</span>
                    </c:if>

                    <c:if test="${cs.status == 'published'}">
                        <span class="badge published">✅ Published</span>
                    </c:if>

                    <c:if test="${cs.status == 'rejected'}">
                        <span class="badge rejected">❌ Rejected</span>
                    </c:if>

                </div>

                <c:if test="${cs.status == 'rejected'}">

                    <div class="reason-box">
                        <b>Reject Reason:</b>
                        <br>
                        ${cs.rejectedReason}
                    </div>

                </c:if>

                <div class="meta">

                    🕒 Created:
                    ${cs.createdAt}

                    <c:if test="${not empty cs.reviewedAt}">
                        <br>
                        ✅ Reviewed:
                        ${cs.reviewedAt}
                    </c:if>

                </div>
                
                <div class="meta">
    ...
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