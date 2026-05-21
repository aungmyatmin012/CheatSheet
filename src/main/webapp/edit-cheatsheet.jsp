<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit CheatSheet</title>

<style>

body{
    margin:0;
    font-family:Arial;
    background:linear-gradient(135deg,#0f172a,#1e293b);
    min-height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    padding:40px;
}

.form-card{
    width:100%;
    max-width:760px;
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
}

.button-group{
    display:flex;
    gap:14px;
    margin-top:10px;
}

.update-btn{
    flex:1;
    padding:16px;
    border:none;
    border-radius:14px;
    font-size:16px;
    font-weight:700;
    color:white;
    cursor:pointer;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
    transition:0.3s;
}

.update-btn:hover{
    transform:translateY(-2px);
}

.cancel-btn{
    flex:1;
    display:flex;
    justify-content:center;
    align-items:center;
    text-decoration:none;
    border-radius:14px;
    background:#e2e8f0;
    color:#0f172a;
    font-weight:700;
}

</style>

</head>

<body>

<div class="form-card">

    <h2 class="title">
        ✏ Edit CheatSheet
    </h2>

    <form action="/Servlet_OJT/user/cheatsheet/update"
          method="post">

        <input type="hidden"
               name="id"
               value="${cs.id}">

        <!-- TITLE -->
        <label class="label">
            CheatSheet Title
        </label>

        <input type="text"
               name="title"
               value="${cs.title}"
               required
               class="input">

        <!-- CONTENT -->
        <label class="label">
            Content
        </label>

        <textarea name="content"
                  required
                  class="textarea">${cs.content}</textarea>

        <!-- CATEGORY -->
        <label class="label">
            Category
        </label>

        <select name="categoryId"
                required
                class="select">

            <c:forEach var="c"
                       items="${categories}">

                <option value="${c.id}"
                    ${c.id == cs.categoryId ? "selected" : ""}>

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

    <option value="public"
        ${cs.visibility == 'public' ? "selected" : ""}>

        Public - Submit for admin approval

    </option>

    <option value="private"
        ${cs.visibility == 'private' ? "selected" : ""}>

        Private - Only me

    </option>

</select>

        <!-- STATUS -->
        <label class="label">
            Status
        </label>

        <select name="status"
                class="select">

            <option value="draft"
                ${cs.status == 'draft' ? "selected" : ""}>

                Save As Draft

            </option>

            <option value="pending"
                ${cs.status == 'pending' ? "selected" : ""}>

                Submit For Review

            </option>

        </select>

        <div class="status-box">

            ⏳ Published CheatSheets require
            admin approval before appearing publicly.

        </div>

        <!-- BUTTONS -->
        <div class="button-group">

            <button type="submit"
                    class="update-btn">

                🚀 Update CheatSheet

            </button>

            <a href="/Servlet_OJT/user/my-cheatsheets"
               class="cancel-btn">

               Cancel

            </a>

        </div>

    </form>

</div>

</body>
</html>