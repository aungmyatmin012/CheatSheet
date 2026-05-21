<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Comment</title>
</head>

<body style="font-family:Arial; background:#f4f6f8; padding:40px;">

<div style="
    max-width:650px;
    margin:auto;
    background:white;
    padding:30px;
    border-radius:14px;
    box-shadow:0 2px 10px rgba(0,0,0,0.1);
">

    <h2>Edit Comment</h2>

    <form action="/Servlet_OJT/user/comment/update"
          method="post">

        <input type="hidden"
               name="id"
               value="${comment.id}">

        <input type="hidden"
               name="cheatSheetId"
               value="${comment.cheatSheetId}">

        <textarea name="content"
                  rows="6"
                  required
                  style="width:100%; padding:12px;">${comment.content}</textarea>

        <br><br>

        <button type="submit"
                style="padding:10px 18px; background:#007bff; color:white; border:none; border-radius:6px;">
            Update Comment
        </button>

        <a href="/Servlet_OJT/cheatsheet?id=${comment.cheatSheetId}"
           style="margin-left:10px;">
            Cancel
        </a>

    </form>

</div>

</body>
</html>