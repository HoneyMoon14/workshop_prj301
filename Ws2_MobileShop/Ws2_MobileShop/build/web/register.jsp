<%-- 
    Document   : register
    Created on : Oct 21, 2025, 11:31:18 PM
    Author     : Admin
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Đăng kí</title>
        <style>
            .form-register{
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
            label {
                display: block;
                text-align: left;
                font-size: 14px;
                color: #1c1e21;
                margin-bottom: 5px;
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

                .option-div{
                   justify-content: left;
                   font-size: 15px;
                   cursor: pointer;
                }
            </style>
        </head>
        <body class="page-register">
            <div class="form-register">
                <form  action="register" method="POST">
                    <h2>Đăng kí tài khoản</h2>
                    <label for="fullName">Full Name</label>
                    <input type="text" name="fullName"  required/><br>

                    <label for="username">Username</label>
                    <input type="text" name="username"  required/><br>

                    <label for="password">Password</label>
                    <input type="password" name="password"  required/><br>

                    <label for="cfpassword">Confirm Password</label>
                    <input type="password" name="cfpassword"  required/><br>

                    <div class="option-div">
                        <label for="role">Role</label>
                        <select id="role" name="role">
                            <option value="">Select Account type</option>
                            <option value="0">Customer</option>
                            <option value="1">Employee</option>
                        </select>
                    </div>
                    <div class="error-mess"> 
                        <c:if test="${not empty error}">
                            <p>${error}</p>
                        </c:if>
                    </div>
                    <button type="submit"> Register</button>
                    <p>Already have an account? <a href="login.jsp">Log in</a></p>
                </form>
            </div>
        </body>
    </html>
