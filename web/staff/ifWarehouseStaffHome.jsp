<%-- 
    Document   : ifWarehouseStaffHome
    Created on : Oct 19, 2025, 7:38:58 PM
    Author     : FPT
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Staff" %>
<%
    // ✅ Lấy thông tin nhân viên từ session
    Staff staff = (Staff) session.getAttribute("staff");
    if (staff == null) {
        // Nếu chưa đăng nhập -> chuyển về trang login
        response.sendRedirect("login-staff.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Trang chủ nhân viên kho</title>
        <link rel="stylesheet" href="../css/home-staff.css">
    </head>
    <body>
        <div class="container">
            <!-- Thanh tiêu đề -->
            <div class="header">
                <div>Trang chủ</div>
                <div>Nhân viên kho: <%= staff.getName() %></div>
            </div>
<!--            <div style="display: flex; justify-content: left;">
                <a href="<%= request.getContextPath() %>/staff/login-staff.jsp" class="btn">Đăng xuất</a>
            </div>-->

            <!-- Khu vực nút chức năng -->
            <div class="content">
                <a href="<%= request.getContextPath() %>/order?action=list-order" class="btn">Duyệt đơn</a>
            </div>
        </div>
    </body>
</html>
