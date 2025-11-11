package servlet;

import dao.DeliveryStaffDAO;
import dao.InvoiceOnlineDAO;
import dao.OrderDAO;
import dao.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.DeliveryStaff;
import model.Order;
import model.OrderDetail;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
                   throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            response.setContentType("text/plain; charset=UTF-8");
            response.getWriter().write("⚠️ Thiếu tham số action trong request!");
            return;
        }
        System.out.println("path: " + action);
        switch (action) {
            case "invoice-create":
                createInvoiceOnline(request, response);
                break;
            default:
                response.setContentType("text/plain; charset=UTF-8");
                response.getWriter().write("Đường dẫn không khớp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
                   throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            response.setContentType("text/plain; charset=UTF-8");
            response.getWriter().write("⚠️ Thiếu tham số action trong request!");
            return;
        }
        System.out.println("path: " + action);
        switch (action) {
            case "list-order":
                handleListOrder(request, response);
                break;
            case "order-detail":
                handleOrderDetail(request, response);
                break;
            default:
                response.setContentType("text/plain; charset=UTF-8");
                response.getWriter().write("Đường dẫn không khớp");
        }
    }

    private void handleListOrder(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String status = request.getParameter("status");
        int limit = 5;
        String pageNowStr = request.getParameter("pageNow");
        if (status == null) {
            status = "online";
        }
        int pageNow = 1;
        if (pageNowStr != null && !pageNowStr.isEmpty()) {
            pageNow = Integer.parseInt(pageNowStr);
        }
        int offset = (pageNow - 1) * limit;
        OrderDAO dao = new OrderDAO();
        List<Order> orders = dao.getOrdersByStatus(status, limit, offset);
        int totalRecords = dao.getTotalOrder(status);
        int totalPages = (int) Math.ceil((double) totalRecords / limit);
        System.out.println("tổng order: " + totalRecords);
        if (orders == null) {
            orders = new ArrayList<>();
            response.setContentType("text/plain; charset=UTF-8");
            response.getWriter().write("Lỗi khi lấy danh sách đơn hàng");
        }
        for (Order o : orders) {
            float total = 0;
            if (o.getOrderDetails() != null) {
                for (OrderDetail d : o.getOrderDetails()) {
                    total += d.getQuantity() * d.getPrice();
                }
            }
            o.setTotal(total);
        }
        request.getSession().setAttribute("orders", orders);
        request.getSession().setAttribute("status", status);
        request.getSession().setAttribute("totalPages", totalPages);
        request.getSession().setAttribute("pageNow", pageNow);
        request.getRequestDispatcher("staff/ifListOrder.jsp").forward(request, response);

    }

    private void handleOrderDetail(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String orderId = request.getParameter("orderId");

        List<Order> orders = (List<Order>) request.getSession().getAttribute("orders");
        Order order = null;

        for (Order o : orders) {
            if (o.getId().equals(orderId)) {
                order = o;
                break;
            }
        }
        System.out.println("order: " + order);

        DeliveryStaffDAO dao = new DeliveryStaffDAO();
        List<DeliveryStaff> deliveryStaffs = dao.getDeliveryStaff();
        if (deliveryStaffs == null) {
            deliveryStaffs = new ArrayList<>();
        }
        request.getSession().setAttribute("total", order.getTotal());
        request.getSession().setAttribute("deliveryStaffs", deliveryStaffs);
        request.getSession().setAttribute("order", order);
        request.getRequestDispatcher("staff/ifOrderDetail.jsp").forward(request, response);

    }

    private void createInvoiceOnline(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String orderId = request.getParameter("orderId");
        String deliveryStaffId = request.getParameter("deliveryStaffId");
        String warehouseStaffId = request.getParameter("warehouseStaffId");

        InvoiceOnlineDAO daoInvoice = new InvoiceOnlineDAO();
        boolean success = daoInvoice.createInvoiceOnline(orderId, deliveryStaffId, warehouseStaffId);
        System.out.println("tạo invoice: " + success);

        if (success) {
            OrderDAO daoOrder = new OrderDAO();
            boolean updateStatus = daoOrder.updateOrderStatus(orderId, "approved");
            if (updateStatus) {
                ProductDAO daoProduct = new ProductDAO();
                boolean updateQuantity = daoProduct.updateProductStockAfterOrder(orderId);
                if (updateQuantity) {
                    handleListOrder(request, response);
                } else {
                    response.setContentType("text/plain; charset=UTF-8");
                    response.getWriter().write("Lỗi khi cập nhật số lượng sản phẩm");
                    
                }
            } else {
                response.setContentType("text/plain; charset=UTF-8");
                response.getWriter().write("Lỗi khi update order");
                System.out.println("lỗi update order");
            }

        } else {
            response.setContentType("text/plain; charset=UTF-8");
            response.getWriter().write("Lỗi khi tạo hóa đơn");
        }
    }
}
