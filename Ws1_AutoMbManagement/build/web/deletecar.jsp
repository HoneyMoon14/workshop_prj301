 

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <style>
            input[type="submit"]{
                background-color: red;
                color: #ffffff;
                border:1px solid black;
                width:5%;
            }

            th{
                text-align: left;
                padding: 5px;
                width:150px;
            }
        </style>
    </head>
    <body>
        <h1>Delete</h1>
        <h2>Are you sure you want to delete this?</h2>
        <h2>Car</h2>
        <form action="delete" method="post">
            <input type="hidden" name="carId" value="${car.carId}" />
            <table>
                <tr><th>CarId</th><td>${car.carId}</td></tr>
                <tr><th>CarName</th><td>${car.carName}</td></tr>
                <tr><th>Manufacturer</th><td>${car.manufacturer}</td></tr>
                <tr><th>Price</th><td>${car.price}</td></tr>
                <tr><th>ReleasedYear</th><td>${car.releasedYear}</td></tr>
            </table>
            <br><br>
            <input type="submit" value="Delete"/>
            <a href="main" >Back to list</a>
        </form>
    </body>
</html>
