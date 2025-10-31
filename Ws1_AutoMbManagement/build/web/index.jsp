<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Car list</title>
    <h1>Car List</h1>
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
    <a href="addcar.jsp">Create New</a>
    <table>
        <thead>
            <tr>
                <th width="60">CarId</th>
                <th width="200">CarName</th>
                <th width="250">Manufacturer</th>
                <th width="100">Price</th>
                <th width="120">ReleasedYear</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="i" items="${requestScope.listCar}"> 
                <tr>
                    <td>${i.carId}</td>
                    <td>${i.carName}</td>
                    <td>${i.manufacturer}</td>
                    <td>${i.price}</td>
                    <td>${i.releasedYear}</td>
                    <td>
                        <a href="edit?carId=${i.carId}">Edit</a>| 
                        <a href="details?id=${i.carId}">Details</a>| 
                        <a href="delete?id=${i.carId}">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
