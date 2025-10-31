<%-- 
    Document   : error
    Created on : Oct 22, 2025, 11:26:01 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Error</title>
    </head>
    <body>
        <div class="error-message">
            <c:if test="${not empty error}">
                <p>${error}</p>
            </c:if>
            <c:if test="${empty error}">
                <p>An unexpected error occurred. Please try again later.</p>
            </c:if>
    </div>
</body>
</html>
