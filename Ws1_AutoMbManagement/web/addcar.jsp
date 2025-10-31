<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <style>
            input[type="text"]{
                width:20%;
                padding: 5px;
                border:1px solid gray;
            }
            input[type="submit"]{
                background-color: royalblue;
                color: white;
                padding: 5px;
                border: 1px;
                cursor: pointer;
            }
            input[type="submit"]:hover {
                background-color: #0056b3;/*Khi rê chuột vào nút, màu đậm hơn*/
            }
        </style>
    </head>
    <body>
        <h1>Add new Car</h1>
        <form action="main" method="post">
            CarId<br>
            <input type="text" name="carId" value="" required/> <br>
            CarName<br>
            <input type="text" name="carName" value="" required/><br>
            Manufacturer<br>
            <input type="text" name="manufacturer" value=""required /><br>
            Price<br>
            <input type="text" name="price" value="" required/><br>
            ReleasedYear<br>
            <input type="text" name="releasedYear" value=""required /><br>
            <input type="submit" name="Create" value="Save" /><br>
        </form>

    </body>
</html>
