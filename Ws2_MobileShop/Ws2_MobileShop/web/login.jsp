<%-- 
    Document   : login
    Created on : Oct 21, 2025, 11:31:09 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="css/style.css">
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Đăng nhập</title>
        <style>
            .form-login{
                background-color: white;
                width: 500px;
                padding:8px;
                justify-content: center;
                display: flex;
                border-radius:8px;
            }
            body{
                display: flex;
                align-items: center;
                height: 100vh;
                margin: 0;
                justify-content: center;
                background-color: indigo;
            }
            form{
                padding: 30px 40px;
                border-radius: 8px;
                width: 300px;
                text-align:center;
                border-bottom: 10px;
            }
            button{
                background-color: royalblue;
                color: white;
                width: 100%;
                font-size:16px;
                padding:10px;
                border-radius: 8px;
                cursor: pointer;
                margin: 5px;
                justify-content: center;
            }
            button:hover{
                background-color: #166fe5;
            }
            input[type="text"],
            input[type="password"]{
                width: 90%;
                padding:10px;
                border: 1px solid activecaption;
                border-radius: 6px;
                font-size: 14px;
            }
            a:hover{
                text-decoration: underline;
            }
            a {
                color: #1877f2;
                text-decoration: none;
                font-weight: bold;
            }
            label {
                display: block;
                text-align: left;
                font-size: 14px;
                margin-bottom: 5px;
                color: #1c1e21;
            }
            p {
                margin-top: 15px;
                font-size: 14px;
            }
            h2{
                justify-content: center;
                display: flex;
                color: #1877f2;

            }
            .error-mess{
                color:red;
                text-decoration: underline;
            }
            .success-mess{
                color:#00cc00;
                text-decoration: underline;
            }

        </style>
    </head>
    <body class="page-login">
        <div class="form-login">
            <form  action="login" method="POST">
                <h2>Mobile shop</h2>
                <label for="username">Username</label>
                <input type="text" name="username"  required/><br>

                <label for="password">Password</label>
                <input type="password" name="password"  required/><br>
                <button type="submit"> Log in</button>
                <p>I don't have account? <a href="register.jsp">Register</a></p>
                <div class="error-mess"> 
                    <c:if test="${not empty error}">
                        <p>${error}</p>
                    </c:if>
                </div>
                     <div class="success-mess">
                <c:if test="${not empty success}">
                    <p>${success}</p>
                </c:if>
            </div>
            </form>
        </div>
    </body>
</html>
