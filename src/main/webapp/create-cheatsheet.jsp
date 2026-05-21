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
<title>Create CheatSheet</title>

<style>

body{
    margin:0;
    font-family:Arial;
    background:linear-gradient(135deg,#0f172a,#1e293b);
    min-height:100vh;
}

/* form ကိုပဲ center လုပ်မယ် */
.page-wrapper{
    display:flex;
    justify-content:center;
    align-items:center;
    padding:60px 40px;
}

.form-card{
    width:100%;
    max-width:750px;
    background:white;
    border-radius:22px;
    padding:40px;
    box-shadow:0 12px 35px rgba(0,0,0,0.3);
}

.title{
    margin-top:0;
    margin-bottom:30px;
    font-size:34px;
    color:#0f172a;
}

.label{
    display:block;
    margin-bottom:10px;
    font-weight:600;
    color:#334155;
}

.input,
.textarea,
.select{
    width:100%;
    padding:14px;
    border-radius:12px;
    border:1px solid #dbeafe;
    outline:none;
    font-size:15px;
    margin-bottom:22px;
    box-sizing:border-box;
}

.textarea{
    resize:vertical;
    min-height:220px;
    line-height:1.7;
}

.status-box{
    background:#f8fafc;
    border:1px solid #cbd5e1;
    padding:16px;
    border-radius:12px;
    margin-bottom:28px;
    color:#475569;
    line-height:1.6;
}

.submit-btn{
    width:100%;
    padding:16px;
    border:none;
    border-radius:14px;
    font-size:16px;
    font-weight:700;
    color:white;
    cursor:pointer;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
}

</style>

</head>

<body>

<jsp:include page="/components/navbar.jsp" />

<div class="page-wrapper">

    <div class="form-card">

        <h2 class="title">
            ➕ Create CheatSheet
        </h2>

        <form action="/Servlet_OJT/user/cheatsheet/create"
              method="post">

            <!-- TITLE -->
            <label class="label">
                CheatSheet Title
            </label>

            <input type="text"
                   name="title"
                   placeholder="Enter title..."
                   required
                   class="input">

            <!-- CONTENT -->
            <label class="label">
                Content
            </label>

            <textarea name="content"
                      placeholder="Write your cheat sheet content..."
                      required
                      class="textarea"></textarea>

            <!-- CATEGORY -->
            <label class="label">
                Category
            </label>

            <select name="categoryId"
                    required
                    class="select">

                <option value="">
                    -- Select Category --
                </option>

                <c:forEach var="c"
                           items="${categories}">

                    <option value="${c.id}">
                        ${c.name}
                    </option>

                </c:forEach>

            </select>

            <!-- VISIBILITY -->
            <label class="label">
                Visibility
            </label>

            <select name="visibility"
                    required
                    class="select">

                <option value="public">
                    🌍 Public - Submit for admin approval
                </option>

                <option value="private">
                    🔒 Private - Only me
                </option>

            </select>

            <!-- INFO -->
            <div class="status-box">

                ⏳ Public CheatSheets require
                admin approval before appearing publicly.

            </div>

            <!-- BUTTON -->
            <button type="submit"
                    class="submit-btn">

                🚀 Submit CheatSheet

            </button>

        </form>

    </div>

</div>

</body>
</html>