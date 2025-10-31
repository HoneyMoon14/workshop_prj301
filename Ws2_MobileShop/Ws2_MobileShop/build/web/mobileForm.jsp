<%-- 
    Document   : mobileForm
    Created on : Oct 24, 2025, 5:26:04 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Mobile Form</title>
        <style>
            table{
                border-collapse: collapse;
                width: 85%;
            }
            th, td {
                border:1px solid gray;
                border-left: none;        /* bỏ viền trái */
                border-right: none;       /* bỏ viền phải */
                padding: 4px; /*Tạo khoảng cách giữa viền và chữ*/
                text-align: left; /* căn chữ sang trái */
            }

        </style>
    </head>
    <body>
        <table>
            <thead>
                <tr>
                    <td>MobileID</td>
                    <td>Description</td>
                    <td>Price</td>
                    <td>Name</td>
                    <td>Year Of Production</td>
                    <td>Quantity</td>
                    <td>not Sale</td>
                </tr>
            </thead>
            <tbody>
            <c:forEach var="i" items="${requestScope.listMobile}">
                <tr>
                    <td> ${i.mobileId} </td>
                    <td> ${i.description} </td>
                    <td> ${i.price}  </td>
                    <td> ${i.name} </td>
                    <td> ${i.yearOfProduction} </td>
                    <td> ${i.quantity}  </td>
                    <td> ${i.notSale}  </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>

