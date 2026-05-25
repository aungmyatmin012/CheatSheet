<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.library.model.User" %>

<%
User loginUser = (User) session.getAttribute("user");
String role = (String) session.getAttribute("userRole");

// userRole မသိမ်းထားသေးတဲ့ session အဟောင်းများအတွက် fallback
if (role == null && loginUser != null) {
    role = loginUser.getRole();
}

// ADMIN မဟုတ်ရင် login page သို့ပြန်ပို့
if (role == null || !"ADMIN".equalsIgnoreCase(role)) {
    response.sendRedirect("../login");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<style>
body{
    margin:0;
    font-family:Arial, sans-serif;
    background:#f1f5f9;
    color:#0f172a;
}

.header{
    background:#0f172a;
    color:white;
    padding:28px 45px;
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.header h1{
    margin:0;
    font-size:32px;
}

.header p{
    margin:6px 0 0;
    color:#cbd5e1;
}

.logout-btn{
    background:#ef4444;
    color:white;
    padding:10px 18px;
    border-radius:10px;
    text-decoration:none;
    font-weight:bold;
}

.container{
    padding:35px 45px;
}

.card-container{
    display:grid;
    grid-template-columns:repeat(auto-fit,minmax(220px,1fr));
    gap:22px;
    margin-bottom:35px;
}

.card{
    background:white;
    padding:26px;
    border-radius:18px;
    box-shadow:0 8px 24px rgba(15,23,42,0.08);
    border:1px solid #e2e8f0;
}

.card h2{
    margin:0;
    font-size:36px;
    color:#2563eb;
}

.card p{
    margin:8px 0 0;
    color:#64748b;
    font-weight:600;
}

.section-title{
    margin:10px 0 20px;
    font-size:24px;
}

.btn-container{
    display:grid;
    grid-template-columns:repeat(auto-fit,minmax(240px,1fr));
    gap:20px;
}

.add-btn{
    background:white;
    color:#0f172a;
    padding:24px;
    border-radius:18px;
    text-decoration:none;
    font-size:18px;
    font-weight:700;
    box-shadow:0 8px 24px rgba(15,23,42,0.08);
    border:1px solid #e2e8f0;
    transition:0.2s;
}

.add-btn:hover{
    transform:translateY(-4px);
    border-color:#2563eb;
    color:#2563eb;
}

@media(max-width:700px){
    .header{
        flex-direction:column;
        gap:15px;
        text-align:center;
    }

    .container{
        padding:22px;
    }
}
</style>
</head>

<body>

<div class="header">

    <div>
        <h1>Admin Dashboard</h1>
        <p>Welcome, ${sessionScope.user.name}</p>
    </div>

    <a href="/Servlet_OJT/logout"
       class="logout-btn">
        Logout
    </a>

</div>

<div class="container">

    <div class="card-container">

        <div class="card">
            <h2>${totalUsers}</h2>
            <p>Total Users</p>
        </div>

        <div class="card">
            <h2>${activeUsers}</h2>
            <p>Active Users</p>
        </div>

        <div class="card">
            <h2>${totalCheatsheets}</h2>
            <p>CheatSheets</p>
        </div>

        <div class="card">
            <h2>${totalCategories}</h2>
            <p>Categories</p>
        </div>

    </div>

    <h2 class="section-title">Management Panel</h2>

    <div class="btn-container">

        <a href="/Servlet_OJT/admin/categories"
           class="add-btn">
            📁 Category List
        </a>

        <a href="/Servlet_OJT/admin/list-cheatsheet"
           class="add-btn">
            📄 CheatSheet List
        </a>

        <a href="/Servlet_OJT/admin/pending-cheatsheets"
           class="add-btn">
            ⏳ Pending CheatSheets
        </a>

        <a href="/Servlet_OJT/admin/user-list"
           class="add-btn">
            👤 User List
        </a>

    </div>

</div>

</body>
</html>
