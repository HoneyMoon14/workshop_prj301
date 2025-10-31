<%-- 
    Document   : viewCart
    Created on : Oct 25, 2025, 12:45:42 AM
    Author     : Admin
--%>
<%@page import="model.Mobile"%>
<%@page import="dao.MobileDAO"%>
<%@page import="java.util.Map"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>View Cart</title>
    </head>
    <style>
        body {
            font-family: sans-serif;
            width: 80%;
            margin: 40px auto;
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            border: 1px solid #ccc;
            padding: 10px;
            text-align: left;
        }
        th {
            background-color: #f2f2f2;
        }
        .total {
            font-size: 1.2em;
            font-weight: bold;
            text-align: right;
            margin-top: 20px;
        }
        .actions {
            margin-top: 20px;
            display: flex;
            justify-content: space-between;
        }
        .actions a, .actions button {
            padding: 10px 15px;
            text-decoration: none;
            font-size: 1em;
            border-radius: 5px;
            border: 1px solid #ccc;
        }
        .actions button {
            cursor: pointer;
        }
    </style>
    <body>
        <h1>🛒 Giỏ hàng của bạn</h1>

        <%-- 1. Kiểm tra nếu giỏ hàng rỗng --%>
        <c:if test="${empty sessionScope.cart or sessionScope.cart.size() == 0}">
            <p>Giỏ hàng của bạn đang trống.</p>
        </c:if>

        <%-- 2. Nếu có sản phẩm, hiển thị bảng --%>
        <c:if test="${not empty sessionScope.cart and sessionScope.cart.size() > 0}">
            <%-- Bắt đầu khối lệnh Java --%>
            <%
                // Lấy giỏ hàng từ session
                Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");
                // Tạo đối tượng DAO
                MobileDAO dao = new MobileDAO();
                // Biến tính tổng tiền
                double total = 0;
            %>
            <table>
                <thead>
                    <tr>
                        <th>Tên sản phẩm</th>
                        <th>Số lượng</th>
                        <th>Đơn giá</th>
                        <th>Thành tiền</th>
                        <th>Xóa</th>
                    </tr>
                </thead>
                <tbody>
                    <%-- Dùng vòng lặp Java để duyệt qua giỏ hàng --%>
                    <% for (Map.Entry<String, Integer> entry : cart.entrySet()) {
                            String mobileId = entry.getKey();
                            int quantity = entry.getValue();
                            // Lấy thông tin chi tiết của sản phẩm từ DB
                            Mobile mobile = dao.getMobileById(mobileId);
                            if (mobile != null) {
                                double subtotal = mobile.getPrice() * quantity;
                                total += subtotal;
                    %>
                    <tr>
                        <td><%= mobile.getName()%></td>
                        <td><%= quantity%></td>
                        <td><%= mobile.getPrice()%></td>
                        <td><%= subtotal%></td>
                        <td>
                            <%-- Form để xóa sản phẩm --%>
                            <form action="cart" method="POST">
                                <input type="hidden" name="action" value="remove">
                                <input type="hidden" name="mobileId" value="<%= mobile.getMobileId()%>">
                                <button type="submit">Xóa</button>
                            </form>
                        </td>
                    </tr>
                    <% }
                        }%>
                </tbody>
            </table>

            <%-- Hiển thị tổng tiền --%>
            <p class="total">Tổng cộng: <%= total%> $ </p>

        </c:if>

        <%-- Các nút hành động chính --%>
        <div class="actions">
            <a href="mobile?action=search">Tiếp tục mua sắm</a>

            <%-- Chỉ hiện nút Thanh toán nếu có hàng --%>
            <c:if test="${not empty sessionScope.cart and sessionScope.cart.size() > 0}">
                <form action="cart" method="POST" style="display:inline;">
                    <input type="hidden" name="action" value="checkout">
                    <button type="submit">Thanh toán</button>
                </form>
            </c:if>
        </div>
    </body>
</html>
