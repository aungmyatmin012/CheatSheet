<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.library.model.CheatSheet" %>

<html>
<head>
<title>CheatSheet List</title>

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
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:30px;
}

.header h2{
    font-size:34px;
    margin:0;
}

.back-btn{
    padding:10px 16px;
    background:#e2e8f0;
    color:#0f172a;
    text-decoration:none;
    border-radius:10px;
    font-weight:700;
}

.table-card{
    background:white;
    border-radius:18px;
    padding:25px;
    box-shadow:0 12px 35px rgba(0,0,0,0.25);
    overflow-x:auto;
}

table{
    width:100%;
    border-collapse:collapse;
    color:#0f172a;
}

th{
    background:#0f172a;
    color:white;
    padding:14px;
    text-align:left;
}

td{
    padding:14px;
    border-bottom:1px solid #e5e7eb;
    vertical-align:top;
}

tr:hover{
    background:#f8fafc;
}

.content-cell{
    max-width:420px;
    line-height:1.6;
    color:#334155;
}

.empty{
    text-align:center;
    color:#64748b;
    padding:25px;
}
</style>

</head>

<body>

<div class="container">

    <div class="header">
        <h2>📄 All CheatSheets</h2>

        <a href="/Servlet_OJT/admin/dashboard"
           class="back-btn">
            ← Dashboard
        </a>
    </div>

    <div class="table-card">

        <table>

            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Content</th>
                <th>User ID</th>
                <th>Category ID</th>
            </tr>

            <%
            List<CheatSheet> list =
            (List<CheatSheet>) request.getAttribute("list");

            if (list != null && !list.isEmpty()) {

                for (CheatSheet c : list) {
            %>

            <tr>
                <td><%= c.getId() %></td>
                <td><b><%= c.getTitle() %></b></td>
                <td class="content-cell"><%= c.getContent() %></td>
                <td><%= c.getUserId() %></td>
                <td><%= c.getCategoryId() %></td>
            </tr>

            <%
                }
            } else {
            %>

            <tr>
                <td colspan="5" class="empty">
                    No Data Found
                </td>
            </tr>

            <%
            }
            %>

        </table>

    </div>

</div>

</body>
</html>