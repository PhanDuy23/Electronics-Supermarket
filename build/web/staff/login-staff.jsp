<%-- 
    Document   : login
    Created on : Oct 19, 2025, 3:47:12 PM
    Author     : FPT
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Đăng nhập</title>
        <link rel="stylesheet" href="../css/login-.css">
    </head>
    <body>
        <div class="login-box">
            <h2 style="text-align: center;">Đăng nhập</h2>
            <form action="staff" method="post">
                <input type="hidden" name="action" value="login">
                <label>Email</label>
                <input type="text" name="email" required>

                <label>Mật khẩu</label>
                <input type="password" name="password" required>

                <button type="submit">Đăng nhập</button>
            </form>

            <%
                String message = (String) request.getAttribute("message");
                if (message != null && !message.isEmpty()) {
            %>
            <p class="error"><%= message %></p>
            <%
                }
            %>
        </div>
    </body>
</html>

