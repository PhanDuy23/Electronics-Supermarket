

<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.*, model.Order, model.OrderDetail, model.Customer, model.Staff" %>
<%
    Staff staff = (Staff) session.getAttribute("staff");
    List<Order> orders = (List<Order>)session.getAttribute("orders");
    if (orders == null) orders = new ArrayList<>();
    String currentStatus = (String) session.getAttribute("status");
    if (currentStatus == null) currentStatus = "online"; // mặc định nếu chưa có
    int totalPages = (int)session.getAttribute("totalPages");
    int currentPage = (int)session.getAttribute("pageNow");
    
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Duyệt Đơn</title>
        <link rel="stylesheet" href="css/list-order.css">
    </head>
    <body>
        <div class="wrap">
            <div class="header">
                <div>Duyệt Đơn</div>
                <div>Nhân viên kho: <%= (staff != null) ? staff.getName() : "—" %></div>
            </div>
            <a href="staff/ifWarehouseStaffHome.jsp" class="btn">Trở về</a>


            <div class="select">
                <select name="status" 
                        onchange="window.location.href = '<%= request.getContextPath() %>/order?action=list-order&status=' + this.value;">
                    <option value="online" <%= "online".equals(currentStatus) ? "selected" : "" %>>Đơn chưa duyệt</option>
                    <option value="approved" <%= "approved".equals(currentStatus) ? "selected" : "" %>>Đơn đã duyệt</option>
                </select>
            </div>

            <div class="">
                <div class="table">
                    <table>
                        <tr>
                            <th>STT</th>
                            <th>Mã khách hàng</th>
                            <th>Tên khách hàng</th>
                            <th>Tổng tiền</th>
                            <th>Trạng thái</th>
                            <th>Thời gian</th>
                            <th></th>
                        </tr>

                        <%
                            if (orders == null || orders.isEmpty()) {
                        %>
                        <tr>
                            <td colspan="7" style="text-align:center; padding: 10px;">
                                Không có đơn hàng nào được tìm thấy.
                            </td>
                        </tr>
                        <%
                            } else {
                                int index = 1;
                                for (Order o : orders) {
                                    Customer c = o.getCustomer();
                        %>
                        <tr>
                            <td><%= index++ %></td>
                            <td><%= (c != null) ? c.getId() : "Không rõ" %></td>
                            <td style="text-align: left;"><%= (c != null) ? c.getName() : "Khách lẻ" %></td>
                            <td style="text-align: right;"><%= String.format("%,.0f", o.getTotal()) %></td>
                            <td><%= o.getStatus() %></td>
                            <td><%= o.getTime() %></td>
                            <td>
                                <a class="link"
                                   href="<%= request.getContextPath() %>/order?action=order-detail&orderId=<%= o.getId() %>">
                                    Chi tiết
                                </a>
                            </td>
                        </tr>
                        <%
                                } // end for
                            } // end else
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
                    <form action="order" method="get" style="margin: 0;">
                        <input type="hidden" name="action" value="list-order">
                        <input type="hidden" name="pageView" value="history">
                        <input type="hidden" name="pageNow" value="<%= i %>">
                        <button type="submit"
                                style="all:unset; cursor: pointer; margin: 5px; border: 1px solid black; padding: 5px;"><%= i %></button>
                    </form>
                    <%
                                }
                            }
                        }
                    %>
                </div>
            </div>


        </div>
    </body>
</html>

