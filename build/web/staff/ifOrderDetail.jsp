<%-- 
    Document   : ifOrderDetail
    Created on : Oct 20, 2025, 2:29:15 PM
    Author     : FPT
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*,  java.time.format.DateTimeFormatter, java.time.LocalDateTime, model.Order, model.OrderDetail, model.Customer,  model.Staff, model.Product, model.DeliveryStaff" %>

<%
    Staff staff = (Staff) session.getAttribute("staff");
    List<DeliveryStaff> deliveryStaffs = (List<DeliveryStaff>) session.getAttribute("deliveryStaffs");
    Order order = (Order)session.getAttribute("order");
    Customer customer = (order != null) ? order.getCustomer():null ;
    List<OrderDetail> details = (order != null) ? order.getOrderDetails() : new ArrayList<>();
    Float total = (Float)session.getAttribute("total");
     String status = (String) session.getAttribute("status");
    if (status == null) status = "online";
    LocalDateTime now = LocalDateTime.now();
    DateTimeFormatter vietnamFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss", new Locale("vi", "VN"));
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Chi tiết đơn hàng</title>
        <link rel="stylesheet" href="css/ifOrder-Detail.css">
    </head>
    <body>
        <div class="header">
            <div>Duyệt Đơn</div>
            <div>Nhân viên kho: <%= (staff != null) ? staff.getName() : "—" %></div>
        </div>
          <a href="<%= request.getContextPath() %>/order?action=list-order" class="btn">Trở về</a>
        <form action="order" method="post" style="display: flex;justify-content: center;">
            <input type="hidden" name="action" value="invoice-create">
            <input type="hidden" name="orderId" value="<%= order.getId() %>">
            <input type="hidden" name="warehouseStaffId" value="<%= staff.getId()%>">
            <div class="container">
                <h2 style="margin-bottom: 40px;">Siêu thị điện máy G7</h2>

                <table class="table1">
                    <tr><td><b>Mã đơn hàng:</b></td><td><%= (order != null) ? order.getId() : "—" %></td></tr>
                    <tr><td><b>Nhân viên kho:</b></td><td><%= (staff != null) ? staff.getName() : "—" %></td></tr>
                    <tr><td><b>Khách hàng:</b></td><td><%= (customer != null) ? customer.getName() : "—" %></td></tr>
                    <tr><td><b>Địa chỉ:</b></td><td><%= (customer != null) ? customer.getAddress().toString() : "--" %></td></tr>
                    <tr><td><b>Thời gian đặt:</b></td><td><%= (order != null) ? order.getTime(): "--" %></td></tr>
                    <tr><td><b>Thời gian xuất:</b></td><td><%= now.format(vietnamFormat) %></td></tr>

                    <!-- Chọn nhân viên giao hàng -->
                    <tr>
                        <td><b>Nhân viên giao hàng:</b></td>
                        <td>                          
                            <select name="deliveryStaffId" required>

                                <% for (DeliveryStaff d : deliveryStaffs) { %>
                                <option value="<%= d.getId() %>"><%= d.getName() %></option>
                                <% } %>
                            </select>


                        </td>
                    </tr>
                </table>

                <!-- Bảng chi tiết sản phẩm -->
                <table class="table2">
                    <tr>
                        <th>STT</th>
                        <th>Mã</th>
                        <th>Mặt Hàng</th>
                        <th>Số lượng</th>
                        <th>Giá</th>
                        <th>Thành tiền</th>
                    </tr>
                    <%
                        int i = 1;
                        for (OrderDetail d : details) {
                            Product p = d.getProduct();
                    %>
                    <tr>
                        <td class="center"><%= i++ %></td>
                        <td class="center"><%= (p != null) ? p.getId() : "" %></td>
                        <td style="text-align: left;"><%= (p != null) ? p.getName() : "" %></td>
                        <td><%= d.getQuantity() %></td>
                        <td><%= String.format("%,.0f", d.getPrice() )%></td>
                        <td class="right"><%= String.format("%,.0f", d.getPrice() * d.getQuantity()) %></td>
                    </tr>
                    <% } %>
                    <tr>
                        <td colspan="5" class="right"><b>Tổng</b></td>
                        <td class="right"><b><%= String.format("%,.0f", total) %></b></td>
                    </tr>
                </table>
                <div style="display: flex; justify-content: center;">
                    <% if ("online".equals(status)) { %>
                    <!-- Nếu đơn hàng là online -->
                    <button type="submit" class="btn">In Hóa Đơn</button>

                    <% } else { %>
                    <!-- Nếu đơn hàng không phải online -->
                    <a class="btn" href="<%= request.getContextPath() %>/order?action=list-order&status=online">Trở về</a>
                    <% } %>
              
                </div>

            </div>
        </form>
    </body>
</html>

