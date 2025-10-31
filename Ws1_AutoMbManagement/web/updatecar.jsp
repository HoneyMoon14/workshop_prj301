<%-- 
    Document   : editcar
    Created on : Oct 1, 2025, 3:40:54 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <style>
            input[readonly] {
                background-color: #f0f0f0;/*Áp dụng cho ô thuộc tính k sửa dc*/
            }
            h1 {
                margin-left: 50px;/*Tiêu đề căn lề trái*/
            }
            form {
                margin-left: 60px;
                max-width: 500px;/*Áp dụng cho form chứ input*/
            }
            input[type="submit"] {/*Sửa nút submit*/
                background-color: #007BFF;/*Màu nền của nút*/
                color: white;/*Màu chữ */
                padding: 8px 18px; /*Tăng khoảng cách nút cao,ngang*/
                border: none;
                border-radius: 4px;
                cursor: pointer;
                /*Khi rê chuột thì con trỏ trở thành bàn tay(nhận biết nút bấm)*/
                margin-top: 15px;
            }
            input[type="submit"]:hover {
                background-color: #0056b3;/*Khi rê chuột vào nút, màu đậm hơn*/
            }
            input[type="text"] {
                width: 100%;          /* full chiều ngang form */
                padding: 10px;        /* padding trong ô rộng hơn */
                margin-top: 5px;
                font-size: 15px;      /* chữ trong ô to rõ */
                box-sizing: border-box;
            }
        </style>
    </head>
    <body>
        <h1>Update car</h1>
        <form action ="edit" method="POST">
            CarId<br>
            <input type="text" name="carId" value="${requestScope.car.carId}" readonly/> <br>
            CarName<br>
            <input type="text" name="carName" value="${requestScope.car.carName}"  /><br>
            Manufacturer<br>
            <input type="text" name="manufacturer" value="${requestScope.car.manufacturer}"  /><br>
            Price<br>
            <input type="text" name="price" value="${requestScope.car.price}"  /><br>
            ReleasedYear<br>
            <input type="text" name="releasedYear" value="${requestScope.car.releasedYear}"  /><br>

            <input type="submit" value="Save" /><br>

        </form>
    </body>
</html>
