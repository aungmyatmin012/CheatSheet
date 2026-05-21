<%@ page import="com.library.repository.FavoriteRepository" %>
<%@ page import="com.library.model.CheatSheet" %>

<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
           prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>CheatSheet Detail</title>

<style>
body{
    margin:0;
    font-family:Arial;
    background:linear-gradient(135deg,#0f172a,#1e293b);
    min-height:100vh;
}

.detail-card{
    max-width:900px;
    margin:50px auto;
    background:white;
    padding:35px;
    border-radius:18px;
    box-shadow:0 12px 35px rgba(0,0,0,0.25);
}

.title{
    margin:0;
    font-size:36px;
    color:#0f172a;
}

.meta{
    margin-top:15px;
    color:#64748b;
    font-size:14px;
    line-height:1.8;
}

.content-box{
    width:100%;
    min-height:180px;
    padding:22px;

    background:#f8fafc;
    border:1px solid #dbe2ea;
    border-radius:16px;

    font-size:15px;
    line-height:1.9;
    color:#1e293b;

    box-sizing:border-box;

    white-space:pre-wrap;
    word-break:break-word;

    overflow-wrap:break-word;

    text-align:left;

    display:block;
}

.favorite-btn{
    width:42px;
    height:42px;
    border-radius:12px;
    color:white;
    text-decoration:none;
    font-size:18px;
    display:flex;
    align-items:center;
    justify-content:center;
}

.rating-box{
    background:#f8fafc;
    padding:9px 14px;
    border-radius:12px;
    display:flex;
    align-items:center;
    gap:8px;
    font-size:14px;
}

.rating-form{
    margin-top:10px;
}

.star-rating{
    display:flex;
    flex-direction:row-reverse;
    justify-content:flex-end;
    margin-bottom:8px;
}

.star-rating input{
    display:none;
}

.star-rating label{
    font-size:20px;
    color:#cbd5e1;
    cursor:pointer;
    transition:0.2s;
    margin-right:2px;
}

.star-rating label:hover,
.star-rating label:hover ~ label,
.star-rating input:checked ~ label{
    color:#facc15;
}

.rating-btn{
    border:none;
    padding:6px 12px;
    border-radius:8px;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
    color:white;
    font-size:12px;
    font-weight:700;
    cursor:pointer;
}

/* CHEATSHEET OWNER BUTTONS */
.sheet-actions{
    display:flex;
    gap:10px;
    margin-top:15px;
    margin-bottom:25px;
}

.sheet-edit-btn,
.sheet-delete-btn{
    text-decoration:none;
    padding:8px 14px;
    border-radius:10px;
    font-size:13px;
    font-weight:700;
    transition:0.2s;
}

.sheet-edit-btn{
    background:#facc15;
    color:#0f172a;
}

.sheet-delete-btn{
    background:#ef4444;
    color:white;
}

.sheet-edit-btn:hover,
.sheet-delete-btn:hover{
    opacity:0.9;
}

.comment-section{
    margin-top:35px;
}

.comment-title{
    margin-bottom:16px;
    color:#0f172a;
}

.comment-form{
    background:#f8fafc;
    padding:14px;
    border-radius:14px;
    margin-bottom:18px;
    border:1px solid #e2e8f0;
}

.comment-input{
    width:100%;
    height:43px;
    padding:12px;
    border-radius:12px;
    border:1px solid #cbd5e1;
    outline:none;
    resize:none;
    box-sizing:border-box;
    font-size:13px;
    line-height:1.5;
}

.comment-btn{
    margin-top:10px;
    border:none;
    padding:8px 14px;
    border-radius:10px;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
    color:white;
    font-weight:700;
    cursor:pointer;
    font-size:13px;
}

.comment-list{
    display:flex;
    flex-direction:column;
    gap:12px;
}

.comment-card{
    background:white;
    border-radius:14px;
    padding:14px;
    box-shadow:0 4px 14px rgba(0,0,0,0.06);
    border:1px solid #f1f5f9;
}

.comment-user{
    font-weight:700;
    color:#0f172a;
    font-size:14px;
}

.comment-date{
    color:#64748b;
    font-size:11px;
    margin-top:2px;
}

.comment-content{
    color:#334155;
    line-height:1.5;
    margin:8px 0 12px;
    font-size:13px;
}

.comment-actions{
    display:flex;
    gap:8px;
}

.edit-btn,
.delete-btn{
    padding:6px 11px;
    border-radius:8px;
    text-decoration:none;
    font-weight:700;
    font-size:12px;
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
    margin-top:25px;
    padding:10px 18px;
    background:#0f172a;
    color:white;
    text-decoration:none;
    border-radius:10px;
}
</style>
</head>

<body>

<jsp:include page="/components/navbar.jsp" />

<%
Integer loginUserId =
        (Integer) session.getAttribute("userId");

CheatSheet cheatSheet =
        (CheatSheet) request.getAttribute("cs");

boolean favorite = false;
boolean isOwner = false;

if(loginUserId != null && cheatSheet != null){

    FavoriteRepository favRepo =
            new FavoriteRepository();

    favorite =
            favRepo.isFavorite(
                    loginUserId,
                    cheatSheet.getId());

    isOwner =
            loginUserId.intValue()
            == cheatSheet.getUserId();
}
%>

<div class="detail-card">

    <h1 class="title">${cs.title}</h1>

    <p class="meta">

        👤 By:
        <a href="/Servlet_OJT/user/profile?id=${cs.userId}">
            ${cs.creator}
        </a>

        &nbsp; | &nbsp;

        📁 ${cs.categoryName}

        &nbsp; | &nbsp;

        <c:if test="${sessionScope.userId == cs.userId}">
            <a href="/Servlet_OJT/views?cheatSheetId=${cs.id}"
               style="text-decoration:none; color:#64748b;">
                👁 ${cs.views} views
            </a>
        </c:if>

        <c:if test="${sessionScope.userId != cs.userId}">
            <span style="color:#64748b;">
                👁 ${cs.views} views
            </span>
        </c:if>

        &nbsp; | &nbsp;

        💬 ${cs.commentCount} comments

        &nbsp; | &nbsp;

        🕒 ${cs.createdAt}

        <c:if test="${not empty cs.updatedAt}">
            &nbsp; | &nbsp;
            ✏ Updated : ${cs.updatedAt}
        </c:if>

    </p>

    <hr>

    <div style="
        display:flex;
        align-items:center;
        gap:12px;
        margin:20px 0;
    ">

        <a href="/Servlet_OJT/user/favorite/toggle?id=${cs.id}"
           class="favorite-btn"
           style="
              background:
              <%= favorite
                  ? "#ef4444"
                  : "linear-gradient(135deg,#06b6d4,#2563eb)" %>;
           ">
            <%= favorite ? "❤️" : "🤍" %>
        </a>

        <div class="rating-box">
            <span style="color:#f59e0b; font-size:18px;">
                ⭐
            </span>

            <span>
                <b>${avgRating}</b>
                <span style="color:#64748b; font-weight:500;">
                    / 5 (${ratingCount})
                </span>
            </span>
        </div>

    </div>

    <% if(!isOwner){ %>

        <form action="/Servlet_OJT/user/rating/save"
              method="post"
              class="rating-form">

            <input type="hidden"
                   name="cheatSheetId"
                   value="${cs.id}">

            <div class="star-rating">

                <input type="radio" id="star5" name="rating" value="5" required>
                <label for="star5">★</label>

                <input type="radio" id="star4" name="rating" value="4">
                <label for="star4">★</label>

                <input type="radio" id="star3" name="rating" value="3">
                <label for="star3">★</label>

                <input type="radio" id="star2" name="rating" value="2">
                <label for="star2">★</label>

                <input type="radio" id="star1" name="rating" value="1">
                <label for="star1">★</label>

            </div>

            <button type="submit"
                    class="rating-btn">
                Rate
            </button>

        </form>

    <% } else { %>

        <p style="margin-top:10px; color:#64748b; font-size:13px;">
            You cannot rate your own CheatSheet.
        </p>

    <% } %>

    <div class="content-box">${cs.content}</div>

    <c:if test="${sessionScope.userId == cs.userId}">

        <div class="sheet-actions">

            <a href="/Servlet_OJT/user/cheatsheet/edit?id=${cs.id}"
               class="sheet-edit-btn">
                ✏ Edit
            </a>

            <a href="/Servlet_OJT/user/cheatsheet/delete?id=${cs.id}"
               class="sheet-delete-btn"
               onclick="return confirm('Delete this CheatSheet?')">
                🗑 Delete
            </a>

        </div>

    </c:if>

    <div class="comment-section">

        <h2 class="comment-title">
            💬 Comments
        </h2>

        <form action="/Servlet_OJT/user/comment/add"
              method="post"
              class="comment-form">

            <input type="hidden"
                   name="cheatSheetId"
                   value="${cs.id}">

            <textarea name="content"
                      required
                      placeholder="Write a comment..."
                      class="comment-input"></textarea>

            <button type="submit"
                    class="comment-btn">
                Post
            </button>

        </form>

        <div class="comment-list">

            <c:forEach var="cm" items="${comments}">

                <div class="comment-card">

                    <div class="comment-user">
                        ${cm.userName}
                    </div>

                    <div class="comment-date">
                        ${cm.createdAt}
                    </div>

                    <p class="comment-content">
                        ${cm.content}
                    </p>

                    <c:if test="${sessionScope.userId == cm.userId}">

                        <div class="comment-actions">

                            <a href="/Servlet_OJT/user/comment/edit?id=${cm.id}"
                               class="edit-btn">
                                ✏ Edit
                            </a>

                            <a href="/Servlet_OJT/user/comment/delete?id=${cm.id}&cheatSheetId=${cs.id}"
                               onclick="return confirm('Delete this comment?')"
                               class="delete-btn">
                                🗑 Delete
                            </a>

                        </div>

                    </c:if>

                </div>

            </c:forEach>

        </div>

    </div>

    <a href="javascript:history.back()"
       class="back-btn">
        ← Back
    </a>

</div>

</body>
</html>