<%-- 
    Document   : home
    Created on : Oct 20, 2025, 9:02:18 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="css/style.css">
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>List Mobile</title>
        <style>
        table{
            border-collapse: collapse;
            width: 65%;
        }
        th, td {
            border:1px solid gray;
            border-left: none;        /* bỏ viền trái */
            border-right: none;       /* bỏ viền phải */
            padding: 4px; /*Tạo khoảng cách giữa viền và chữ*/
            text-align: left; /* căn chữ sang trái */
        }
        td a{
           margin:0 5px;
            text-decoration:none;
        }
        </style>
    </head>
    <body>
        <table>
        <thead>
            <tr>
                <th width="90">MobileId</th>
                <th width="200">Description</th>
                <th width="100">Price</th>
                <th width="120">Name</th>
                <th width="120">Year Of Production</th>
                <th width="80">Quantity</th>
                <th width="80">notSale</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="i" items="${requestScope.mobileList}"> 
                <tr>
                    <td>${i.mobileId}</td>
                    <td>${i.description}</td>
                    <td>${i.price}</td>
                    <td>${i.name}</td>
                    <td>${i.yearOfProduction}</td>
                    <td>${i.quantity}</td>
                    <td>${i.notSale}</td>
                    <td>
                        <a href="edit?carId=${i.mobileId}">Edit</a>| 
                        <a href="details?id=${i.mobileId}">Details</a>| 
                        <a href="delete?id=${i.mobileId}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
        </table>
    </body>
</html>
