
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home - CheatSheets</title>

<style>

@import url('https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap');

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
}

body{
    font-family:'Poppins', sans-serif;
    background:#0f172a;
    color:white;
    min-height:100vh;
}

/* NAVBAR */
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
    transition:0.3s;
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

/* HERO */
.hero{
    padding:90px 45px 70px;
    text-align:center;
}

.hero h1{
    font-size:58px;
    font-weight:700;
    margin-bottom:20px;
    line-height:1.2;
}

.hero span{
    background:linear-gradient(135deg,#38bdf8,#818cf8);
    -webkit-background-clip:text;
    -webkit-text-fill-color:transparent;
}

.hero p{
    max-width:760px;
    margin:auto;
    color:#cbd5e1;
    line-height:1.8;
    font-size:17px;
}

/* SEARCH */
.search-box{
    margin-top:35px;
}

.search-box form{
    display:flex;
    justify-content:center;
    gap:10px;
    flex-wrap:wrap;
}

.search-box input{
    width:420px;
    max-width:90%;
    padding:15px 18px;
    border:none;
    outline:none;
    border-radius:14px;
    font-size:15px;
    background:white;
}

.search-box button{
    padding:15px 24px;
    border:none;
    border-radius:14px;
    font-weight:600;
    cursor:pointer;
    color:white;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
}

/* SECTION */
.section{
    padding:20px 45px 70px;
}

.section-title{
    font-size:34px;
    margin-bottom:30px;
    font-weight:700;
}

/* CATEGORY GRID */
.category-grid{
    display:grid;
    grid-template-columns:repeat(auto-fit,minmax(240px,1fr));
    gap:28px;
}

.category-card{
    position:relative;
    overflow:hidden;
    background:rgba(255,255,255,0.06);
    border:1px solid rgba(255,255,255,0.08);
    border-radius:24px;
    padding:35px 28px;
    transition:0.4s;
    backdrop-filter:blur(12px);
    box-shadow:0 8px 30px rgba(0,0,0,0.25);
}

.category-card:hover{
    transform:translateY(-8px) scale(1.02);
}

.category-card::before{
    content:'';
    position:absolute;
    width:160px;
    height:160px;
    background:rgba(255,255,255,0.05);
    border-radius:50%;
    top:-60px;
    right:-60px;
}

.category-icon{
    font-size:40px;
    margin-bottom:20px;
}

.category-card h3{
    font-size:24px;
    margin-bottom:12px;
}

.category-card p{
    color:#cbd5e1;
    line-height:1.7;
    font-size:14px;
    margin-bottom:25px;
}

.category-card a{
    display:inline-block;
    text-decoration:none;
    color:white;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
    padding:12px 18px;
    border-radius:12px;
    font-weight:600;
    transition:0.3s;
}

.category-card a:hover{
    transform:scale(1.04);
}

/* FOOTER */
.footer{
    padding:25px;
    text-align:center;
    color:#94a3b8;
    border-top:1px solid rgba(255,255,255,0.08);
}

/* MOBILE */
@media(max-width:768px){

    .navbar{
        flex-direction:column;
        gap:20px;
        padding:20px;
    }

    .nav-links{
        flex-wrap:wrap;
        justify-content:center;
    }

    .hero{
        padding:60px 20px;
    }

    .hero h1{
        font-size:38px;
    }

    .section{
        padding:20px;
    }

}

</style>

</head>

<body>

<!-- NAVBAR -->
<jsp:include page="/components/navbar.jsp" />

<%-- <div class="navbar">

    <div class="logo">
        📚 CheatSheets
    </div>

    <div class="nav-links">

        <a href="/Servlet_OJT/home">
            Home
        </a>

        <a href="/Servlet_OJT/cheatsheets">
            CheatSheets
        </a>

        <a href="/Servlet_OJT/user/my-cheatsheets">
            My CheatSheets
        </a>
        
        <a href="/Servlet_OJT/user/profile?id=${sessionScope.userId}">
    	Profile
		</a>

        <a href="/Servlet_OJT/user/cheatsheet/new"
           class="create-btn">
            ➕ Create
        </a>

        <a href="/Servlet_OJT/logout"
           class="logout-btn">
            Logout
        </a>

    </div>

</div> --%>

<!-- HERO -->
<div class="hero">

    <h1>
        Learn Faster With <span>Modern CheatSheets</span>
    </h1>

    <p>
        Discover quick references, coding notes, study materials,
        business tips, and developer resources shared by the community.
        Save time and boost productivity.
    </p>

    <!-- SEARCH -->
    <div class="search-box">

        <form action="/Servlet_OJT/cheatsheets/search"
              method="get">

            <input type="text"
                   name="keyword"
                   placeholder="Search cheat sheets...">

            <button type="submit">
                🔍 Search
            </button>

        </form>

    </div>

</div>

<!-- CATEGORIES -->
<div class="section">

    <h2 class="section-title">
        Explore Categories
    </h2>

    <div class="category-grid">

        <c:forEach var="c" items="${categories}">

            <div class="category-card">

                <div class="category-icon">
                    📂
                </div>

                <h3>
                    ${c.name}
                </h3>

                <p>
                    Browse cheat sheets, quick notes, guides,
                    and references related to ${c.name}.
                </p>

                <a href="/Servlet_OJT/cheatsheets?categoryId=${c.id}">
                    Explore
                </a>

            </div>

        </c:forEach>

    </div>

</div>

<!-- FOOTER -->
<div class="footer">

    <h3>© 2026 CheatSheets System • Built with JSP, Servlet & JDBC</h3>

</div>

</body>
</html>
