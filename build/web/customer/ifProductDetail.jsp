<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Product, model.Customer" %>

<%
    Product product = (Product) session.getAttribute("product");
    Customer customer = (Customer) session.getAttribute("customer");
    if (customer == null) {
        // Nếu chưa đăng nhập thì chuyển hướng về trang đăng nhập
        response.sendRedirect(request.getContextPath() + "/login-customer.jsp");
        return; // Dừng xử lý JSP để không load phần còn lại
    }
    String keyword = request.getParameter("keyword");
%>

<!DOCTYPE html>
<html>
    <head>
        <title>Chi tiết sản phẩm</title>
        <link rel="stylesheet" href="<%= request.getContextPath() %>/css/product-detail-.css">
    </head>
    <body>
        <div class="header">
            <div>Thông tin chi tiết sản phẩm</div>
            <div>Khách hàng: <%= customer.getName() %></div>
        </div>

        <div class="product-detail-container">
            <% if (product != null) { %>
            <div class="card">
                <h2 style="text-align: center;" class="product-name"><%= product.getName() %></h2>
                <div class="product-card">
                    <div class="image-section">
                        <img class="img" src="<%= product.getImg() %>" alt="<%= product.getName() %>">
                        </div>
                    <div class="info-section">
                        <p><b>Mã sản phẩm:</b> <%= product.getId() %></p>
                        <p><b>Hãng:</b> <%= product.getManufacturer() %></p>
                        <p><b>Số lượng:</b> <%= product.getQuantity() %></p>
                        <p><b>Giá:</b> <span class="price"><%= product.getPrice() %>₫</span></p>

                        <p><b>Mô tả:</b> <%= product.getDescription() %></p>
                        <p><b>Trạng thái:</b> 
                            <%= "available".equalsIgnoreCase(product.getStatus()) ? "Còn hàng" : "Hết hàng" %>
                        </p>


                    </div>

                </div>
                <div class="btn-group">
                    <a href="<%= request.getContextPath() %>/customer/ifCustomerHome.jsp?keyword=<%= keyword %>" class="back-btn">← Trở về</a>
                </div>
            </div>

            <% } else { %>
            <h3 class="not-found">Không tìm thấy sản phẩm!</h3>
            <% } %>
        </div>
    </body>
</html>
