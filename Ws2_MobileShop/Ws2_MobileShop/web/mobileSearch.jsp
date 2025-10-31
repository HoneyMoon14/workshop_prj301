<%-- 
    Document   : mobileSearch
    Created on : Oct 22, 2025, 11:13:02 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Search Mobile</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                background-color: #e9ecef; /* Màu nền xám rất nhạt, hiện đại */
                margin: 0;
                padding: 20px; /* Thêm chút đệm cho trang */
            }
            .searchPrice {
                /* ... Các style cũ như width, background, padding vẫn giữ nguyên ... */
                width: 95%;
                max-width: 1200px;
                margin: 30px auto;
                padding: 25px 30px;
                background: linear-gradient(90deg, #4e54c8 0%, #8f94fb 100%);
                border-radius: 12px;
                box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);

                /* THAY ĐỔI QUAN TRỌNG Ở ĐÂY */
                display: flex; /* 1. Biến nó thành một flex container */
                justify-content: space-between; /* 2. Đẩy các mục con ra hai đầu */
                align-items: center; /* 3. Căn giữa chúng theo chiều dọc */
            }
            .searchPrice form {
                display: flex; /* Vẫn là flex để sắp xếp các input bên trong nó */
                align-items: center;
                gap: 15px;
            }
            .searchPrice label {
                font-weight: bold;
                font-size: 18px;
                color: #343a40;
            }
            .searchPrice button{
                padding:8px 15px;
                border: none;
                border-right: 5px;
                cursor: pointer;

            }
            .searchPrice button:hover{
                background-color: #1877f2;

            }
            .searchPrice input[type="number"] {
                font-size: 16px;
                padding: 12px 15px;
                border: none; /* Bỏ viền */
                border-radius: 8px; /* Bo góc */
                width: 200px;
                background-color: rgba(255, 255, 255, 0.9); /* Nền trắng hơi mờ */
                color: #333; /* Màu chữ nhập */
                transition: all 0.3s ease;
            }
            table {
                width: 190%; /* Chiếm 95% chiều rộng màn hình */
                max-width: 1200px; /* Giới hạn độ rộng tối đa */
                margin: 40px auto; /* Căn giữa */
                border-collapse: collapse;
                box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
                font-size: 16px;
                background-color: #ffffff; /* Thêm nền trắng cho bảng */
                border-radius: 12px; /* Bo góc cho cả bảng */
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
            .main{
                width:100%;
                padding:0;
                margin: 0px;
            }
            thead tr {
                background-color: #2c3e50; /* Màu xanh đen sang trọng */
                color: #ffffff;
                text-align: left;
                font-size: 16px;
            }
            tbody tr:last-of-type {
                border-bottom: none;
            }
            /* Hiệu ứng khi di chuột vào hàng */
            tbody tr:hover {
                background-color: #f5faff; /* Màu xanh dương rất nhạt */
            }
            .cart-link {
                text-decoration: none;
                color: white;
                font-weight: bold;
                background-color: #28a745;
                padding: 12px 20px;
                border-radius: 8px;
                position: relative; /* Cần cho số lượng sản phẩm */
                transition: all 0.3s ease;
            }
            .cart-link:hover {
                background-color: #218838;
            }
            .cart-count {
                position: absolute;
                top: -8px;
                right: -8px;
                background-color: #dc3545;
                color: white;
                border-radius: 50%;
                padding: 2px 7px;
                font-size: 12px;
                border: 2px solid white;
            }
        </style>
    </head>
    <body>
        <div class="main">
            <div class="searchPrice">
                <form action="mobile" method="get">
                    <input type="hidden" name="action" value="search">
                    <label>Tìm theo giá:</label>
                    <input type="number" name="min" placeholder="Giá thấp nhất">
                    <input type="number" name="max" placeholder="Giá cao nhất">
                    <button type="submit">Tìm</button>
                </form>
                <a href="cart" class="cart-link">
                    Giỏ hàng
                    <c:if test="${not empty sessionScope.cart}">
                        <span class="cart-count">${sessionScope.cart.size()}</span>
                    </c:if>
                </a>
            </div>
            <br>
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
                        <td> Add </td>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="i" items="${requestScope.mobileList}">
                        <tr>
                            <td> ${i.mobileId} </td>
                            <td> ${i.description} </td>
                            <td> ${i.price}  </td>
                            <td> ${i.name} </td>
                            <td> ${i.yearOfProduction} </td>
                            <td> ${i.quantity}  </td>
                            <td> ${i.notSale}  </td>
                            <td>
                                <form action="cart" method="POST">
                                    <input type="hidden" name="mobileId" value="${i.mobileId}" />
                                    <input type="hidden" name="action" value="add"/>
                                    <button type="submit"> Add to cart</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </body>
</html>
