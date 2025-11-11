<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Product, model.Customer, java.util.*" %>
<%
    Customer customer = (Customer) session.getAttribute("customer");
    if (customer == null) {
        response.sendRedirect("login-customer.jsp");
    }

    String keyword = (String) session.getAttribute("keyword");
    List<Product> products = new ArrayList<>();
    int totalPages;
    int currentPage;

    if (keyword != null) {
        products = (List<Product>) session.getAttribute("products");
        totalPages = (int) session.getAttribute("totalPages");
        currentPage = (int) session.getAttribute("pageNow");
    } else {
        keyword = "";
        totalPages = 0;
        currentPage = 1;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Trang Chủ</title>
        <link rel="stylesheet" href="<%= request.getContextPath() %>/css/home-customer.css">

    </head>
    <body>
        <div class="header">
            <div>Trang Chủ</div>
            <div>
                Khách hàng: <%= customer.getName() %> |
                <a href="<%= request.getContextPath() %>/customer-servlet?action=logout" class="logout-link">Đăng xuất</a>
            </div>
        </div>


        <div class="content">
            <form class="search-box" action="/ElectronicsSupermarket/product-servlet" method="get">
                <input type="hidden" name="action" value="search" />
                <input type="text" name="keyword" value="<%= keyword %>" placeholder="Tìm kiếm">
                <button type="submit">Tìm</button>
            </form>
        </div>

        <div class="container">
            <%
                if (products.size() > 0) {
            %>
            <div style="display: flex; justify-content: center; width: 100%;">
                <table>
                    <tr>
                        <th>Mã sản phẩm</th>
                        <th>Ảnh</th>
                        <th>Tên sản phẩm</th>
                        <th>Giá</th>
                        <th></th>
                    </tr>
                    <%
                        for (Product p : products) {
                    %>
                    <tr>
                        <td><%= p.getId() %></td>
                        <td><img src="<%= p.getImg() %>" alt="<%= p.getName() %>" width="80"></td>
                        <td style="text-align: left;"><%= p.getName() %></td>
                        <td style="text-align: right;"><%= p.getPrice() %></td>
                        <td>
                            <a href="<%= request.getContextPath() %>/product-servlet?action=product-detail&productId=<%= p.getId() %>&keyword=<%= keyword %>" 
                               class="view-btn">Xem</a>
                        </td>                </tr>
                        <%
                            }
                        %>
                </table>
            </div>
            <div class="pagination" style="display: flex; justify-content: center; flex-wrap: wrap;">
                <%
                    if (totalPages > 0) {
                        for (int i = 1; i <= totalPages; i++) {
                            if (i == currentPage) {
                %>
                <span class="active"
                      style="margin: 5px; border: 1px solid black; padding: 5px; font-weight: bold;"><%= i %></span>
                <%
                            } else {
                %>
                <form action="/ElectronicsSupermarket/product-servlet" method="get" style="margin: 0;">
                    <input type="hidden" name="action" value="search">
                    <input type="hidden" name="keyword" value="<%= keyword %>">
                    <input type="hidden" name="pageNow" value="<%= i %>">
                    <button type="submit"
                            style="all:unset; cursor: pointer; margin: 5px; border: 1px solid black; padding: 5px;border-radius: 6px;"><%= i %></button>
                </form>
                <%
                            }
                        }
                    }
                %>
            </div>
            <%
                } else if (keyword != null && !keyword.isEmpty()) {
            %>
            <h3 style="text-align:center;color:red;">Không tìm thấy sản phẩm nào!</h3>
            <%
                }
            %>


        </div>
    </body>
</html>
