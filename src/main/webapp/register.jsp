
<%@ taglib uri=
"http://java.sun.com/jsp/jstl/core"
prefix="c" %><%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<style>

body{
    margin:0;
    font-family:Arial, sans-serif;
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(135deg,#0f172a,#1e293b,#111827);
}

/* CARD */
.form-box{
    width:380px;
    padding:35px;
    border-radius:20px;
    background:rgba(255,255,255,0.08);
    backdrop-filter:blur(12px);
    box-shadow:0 10px 30px rgba(0,0,0,0.4);
    color:white;
}

/* TITLE */
.form-box h2{
    text-align:center;
    margin-bottom:25px;
    font-size:30px;
    background:linear-gradient(135deg,#38bdf8,#818cf8);
    -webkit-background-clip:text;
    -webkit-text-fill-color:transparent;
}

/* INPUT */
input{
    width:100%;
    padding:12px 14px;
    margin-bottom:15px;
    border:none;
    border-radius:10px;
    outline:none;
    background:rgba(255,255,255,0.12);
    color:white;
    font-size:15px;
}

input::placeholder{
    color:#cbd5e1;
}

/* BUTTON */
button{
    width:100%;
    padding:12px;
    border:none;
    border-radius:10px;
    background:linear-gradient(135deg,#06b6d4,#2563eb);
    color:white;
    font-size:16px;
    font-weight:bold;
    cursor:pointer;
    transition:0.3s;
}

button:hover{
    transform:translateY(-3px);
    box-shadow:0 10px 25px rgba(37,99,235,0.4);
}

</style>

</head>

<body>

<div class="form-box">

    <h2>📝 Register</h2>

    <form action="register" method="post">

        <input type="text"
       name="name"
       placeholder="Name"
       value="${param.name}">

       <input type="email"
       name="email"
       placeholder="Email"
       value="${param.email}">

        <input type="password"
               name="password"
               placeholder="Password"
               required>
               
               <!-- <p style="
    margin-top:-10px;
    margin-bottom:20px;
    color:#94a3b8;
    font-size:14px;
    line-height:1.6;
">

    Password must contain:
    <br>

    • 8+ characters
    <br>

    • uppercase letter
    <br>

    • lowercase letter
    <br>

    • number
    <br>

    • special character (@$!%*?&)

</p> -->

<c:if test="${not empty error}">

    <div style="
        background:#fee2e2;
        color:#b91c1c;
        padding:12px;
        border-radius:10px;
        margin-bottom:20px;
        text-align:center;
        font-size:14px;
    ">

        ${error}

    </div>

</c:if>

        <button type="submit">
            Create Account
        </button>

    </form>

</div>

</body>
</html>