<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Welcome</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #74ebd5, #ACB6E5);
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .container {
        background-color: #ffffff;
        padding: 30px 40px;
        border-radius: 12px;
        box-shadow: 0px 8px 20px rgba(0,0,0,0.2);
        text-align: center;
        width: 400px;
    }

    h2 {
        color: #333;
        margin-bottom: 20px;
    }

    p {
        font-size: 16px;
        color: #555;
        margin: 8px 0;
    }

    .highlight {
        font-weight: bold;
        color: #222;
    }

    .logout-btn {
        margin-top: 20px;
        display: inline-block;
        background-color: #ff4b5c;
        color: white;
        padding: 10px 20px;
        text-decoration: none;
        border-radius: 6px;
        transition: background-color 0.3s;
    }

    .logout-btn:hover {
        background-color: #e84118;
    }
</style>
</head>
<body>

<div class="container">
    <h2>Welcome, <span class="highlight"><%= ((com.tejas.entity.Employee)request.getAttribute("employee")).getName() %></span> 🎉</h2>
    <p>Email: <span class="highlight"><%= ((com.tejas.entity.Employee)request.getAttribute("employee")).getEmail() %></span></p>
    <p>City: <span class="highlight"><%= ((com.tejas.entity.Employee)request.getAttribute("employee")).getCity() %></span></p>
    <p>Gender: <span class="highlight"><%= ((com.tejas.entity.Employee)request.getAttribute("employee")).getGender() %></span></p>
    
    <a href="login.jsp" class="logout-btn">Logout</a>
</div>

</body>
</html>
