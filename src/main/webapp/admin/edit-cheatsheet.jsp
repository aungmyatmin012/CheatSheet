<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.library.model.CheatSheet" %>

<%
CheatSheet c =
(CheatSheet) request.getAttribute("cheatSheet");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit CheatSheet</title>
</head>
<body>

<h1>Edit CheatSheet</h1>

<% if("published".equals(c.getStatus())) { %>

    <div style="
        background:#fff3cd;
        color:#856404;
        padding:15px;
        border-radius:10px;
        margin-bottom:20px;
        border:1px solid #ffeeba;
    ">

        ⚠ Editing a published CheatSheet
        will send it back for admin review.

    </div>

<% } %>

<form action="/Servlet_OJT/admin/edit-cheatsheet"
      method="post">

    <input type="hidden"
           name="id"
           value="<%= c.getId() %>">

    <input type="text"
           name="title"
           value="<%= c.getTitle() %>">

    <br><br>

    <textarea name="content"
              rows="10"
              cols="40"><%= c.getContent() %></textarea>

    <br><br>

    <button type="submit">
        Update CheatSheet
    </button>

</form>

</body>
</html>