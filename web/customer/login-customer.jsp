<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="dao.CustomerDAO, model.Customer" %>
<%
    String message = (String) session.getAttribute("message");
    if (message == null) message = "";
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/login-.css">
</head>
<body>
    <h2 class="store-title">Siêu Thị Điện Máy G7</h2>
    <div class="login-box">
        <h2>Đăng nhập</h2>
        <form action="<%= request.getContextPath() %>/customer-servlet" method="post">
            <input type="hidden" name="action" value="login">
            
            <label for="email">Email</label>
            <input type="text" id="email" name="email" placeholder="Nhập email của bạn" required>

            <label for="password">Mật khẩu</label>
            <input type="password" id="password" name="password" placeholder="Nhập mật khẩu" required>

            <button type="submit">Đăng nhập</button>
        </form>

        <% if (!message.isEmpty()) { %>
            <p class="error"><%= message %></p>
        <% } %>
    </div>
</body>
</html>
