<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Quản lý sản phẩm</title>
        <style>
            body {
                font-family: 'Segoe UI', sans-serif;
                background-color: #f4f7f6;
                margin: 0;
                padding: 20px;
                color: #333;
            }
            .container {
                max-width: 1200px;
                margin: 20px auto;
                background: white;
                padding: 30px;
                box-shadow: 0 8px 25px rgba(0,0,0,0.1);
                border-radius: 12px;
            }
            h1, h2 {
                text-align: center;
                color: #2c3e50;
            }
            table {
                width: 100%;
                border-collapse: collapse;
                margin-top: 20px;
            }
            th, td {
                padding: 12px 15px;
                text-align: left;
                border-bottom: 1px solid #ecf0f1;
            }
            thead tr {
                background-color: #34495e;
                color: white;
                font-size: 14px;
                text-transform: uppercase;
            }
            tbody tr:hover {
                background-color: #f5faff;
            }
            input[type="text"], input[type="number"], textarea {
                width: 95%;
                padding: 10px;
                border: 1px solid #ccc;
                border-radius: 5px;
            }
            .form-grid {
                display: grid;
                grid-template-columns: repeat(2, 1fr);
                gap: 20px;
            }
            .form-actions {
                grid-column: 1 / -1;
                text-align: center;
            }
            button, .btn{
                padding: 10px 20px;
                border: none;
                border-radius: 5px;
                cursor: pointer;
                font-weight: bold;
                transition: all 0.3s ease;
            }
            .but-add {
                background-color: #27ae60;
                color: white;
            }
            .but-update {
                background-color: #2980b9;
                color: white;
            }
            .but-delete {
                background-color: #c0392b;
                color: white;
            }
            .but-add:hover {
                background-color: #229954;
            }
            .but-update:hover {
                background-color: #2471a3;
            }
            .but-delete:hover {
                background-color: #a93226;
            }
            .search-bar {
                text-align: center;
                margin-bottom: 30px;
            }
            .search-bar input {
                width: 400px;
            }
            .search-bar button {
                background-color: #3498db;
                color: white;
            }
        </style>
    </head>
    <body>
        <div class="container">
            <h1>Bảng điều khiển của nhân viên</h1>

            <h2>Thêm sản phẩm mới</h2>
            <form action="staff" method="POST">
                <input type="hidden" name="action" value="add">
                <div class="form-grid">
                    <div><label>ID:</label><input type="text" name="mobileId" required></div>
                    <div><label>Tên:</label><input type="text" name="name" required></div>
                    <div><label>Giá:</label><input type="number" name="price" step="0.01" required></div>
                    <div><label>Số lượng:</label><input type="number" name="quantity" required></div>
                    <div><label>Năm sản xuất:</label><input type="number" name="yearOfProduction" required></div>
                    <div><label>Còn bán:</label><input type="checkbox" name="notSale" value="false"> (Bỏ check nếu không bán)</div>
                    <div style="grid-column: 1 / -1;"><label>Mô tả:</label><textarea name="description" rows="3"></textarea></div>
                </div>
                <div class="form-actions">
                    <button type="submit" class="but-add">Thêm mới</button>
                </div>
            </form>
            <hr style="margin: 40px 0;">

            <h2>Danh sách sản phẩm</h2>

            <div class="search-bar">
                <form action="staff" method="GET">
                    <input type="hidden" name="action" value="search">
                    <input type="text" name="keyword" placeholder="Nhập ID hoặc tên để tìm kiếm...">
                    <button type="submit">Tìm kiếm</button>
                </form>
            </div>

            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Tên</th>
                        <th>Giá</th>
                        <th>Số lượng</th>
                        <th>Năm SX</th>
                        <th>Mô tả</th>
                        <th>Còn bán</th>
                        <th style="text-align: center;">Hành động</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="m" items="${requestScope.mobileList}">
                        <tr>
                            <%-- Gửi action và id cho cả update và delete --%>
                    <form action="staff" method="POST">

                        <input type="hidden" name="mobileId" value="${m.mobileId}">
                        <td>${m.mobileId}</td>
                        <td><input type="text" name="name" value="${m.name}"></td>
                        <td><input type="number" name="price" value="${m.price}" step="0.01"></td>
                        <td><input type="number" name="quantity" value="${m.quantity}"></td>
                        <td><input type="number" name="yearOfProduction" value="${m.yearOfProduction}"></td>
                        <td><input type="text" name="description" value="${m.description}"></td>
                        <td><input type="checkbox" name="notSale" value="false" ${!m.notSale ? 'checked' : ''}></td>
                        
                        <td style="text-align: center;">
                            <button type="submit" name="action" value="update" class="but-update">Sửa</button>
                            <button type="submit" name="action" value="delete" class="but-delete" 
                                    onclick="return confirm('Bạn có chắc chắn muốn xóa sản phẩm ${m.mobileId} không?');">Xóa</button>                
                        </td>
                    </form>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </body>
</html>