<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<style>
.navbar{
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:20px 45px;
    background:rgba(255,255,255,0.05);
    backdrop-filter:blur(10px);
    border-bottom:1px solid rgba(255,255,255,0.08);
    position:sticky;
    top:0;
    z-index:100;
}

.logo{
    font-size:28px;
    font-weight:700;
    background:linear-gradient(135deg,#38bdf8,#818cf8);
    -webkit-background-clip:text;
    -webkit-text-fill-color:transparent;
}

.nav-links{
    display:flex;
    align-items:center;
    gap:15px;
}

.nav-links a{
    text-decoration:none;
    color:white;
    font-size:15px;
    font-weight:500;
    padding:10px 18px;
    border-radius:10px;
}

.nav-links a:hover{
    background:rgba(255,255,255,0.08);
}

.create-btn{
    background:linear-gradient(135deg,#06b6d4,#2563eb);
}

.logout-btn{
    background:linear-gradient(135deg,#ef4444,#b91c1c);
}

.login-btn{
    background:linear-gradient(135deg,#22c55e,#16a34a);
}

.register-btn{
    background:linear-gradient(135deg,#06b6d4,#2563eb);
}
</style>

<div class="navbar">

    <div class="logo">
        📚 CheatSheets
    </div>

    <div class="nav-links">

        <a href="/Servlet_OJT/home">Home</a>

        <a href="/Servlet_OJT/cheatsheets">CheatSheets</a>

        <c:choose>

            <c:when test="${not empty sessionScope.user}">

                <a href="/Servlet_OJT/user/my-cheatsheets">
                    My CheatSheets
                </a>

                <a href="/Servlet_OJT/user/profile?id=${sessionScope.userId}">
                    Profile
                </a>

                <a href="/Servlet_OJT/user/favorites">
                    Favorites
                </a>

                <a href="/Servlet_OJT/user/cheatsheet/new"
                   class="create-btn">
                    ➕ Create
                </a>

                <a href="/Servlet_OJT/logout"
                   class="logout-btn">
                    Logout
                </a>

            </c:when>

            <c:otherwise>

                <a href="/Servlet_OJT/login.jsp"
                   class="login-btn">
                    Login
                </a>

                <a href="/Servlet_OJT/register"
                   class="register-btn">
                    Register
                </a>

            </c:otherwise>

        </c:choose>

    </div>

</div>