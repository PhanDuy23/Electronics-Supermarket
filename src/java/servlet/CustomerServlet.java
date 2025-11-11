package servlet;

import dao.CustomerDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import model.Customer;

@WebServlet("/customer-servlet")
public class CustomerServlet extends HttpServlet {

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
            case "login":
                customerLogin(request, response);
                break;
            case "logout":
                logout(request, response);
                break;
            default:
                response.setContentType("text/plain; charset=UTF-8");
                response.getWriter().write("Action không khớp");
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
            case "logout":
                logout(request, response);
                break;
            default:
                response.setContentType("text/plain; charset=UTF-8");
                response.getWriter().write("Action không khớp");
        }
    }

    private void customerLogin(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String email = request.getParameter("email");
        String password = hashPassword(request.getParameter("password"));
        System.out.println("password: " + password);
        String message = "";
        System.out.println("email: " + email);
        CustomerDAO dao = new CustomerDAO();
        Customer customer = dao.login(email, password);

        if (customer == null) {
            message = "Email hoặc mật khẩu không đúng!";
            request.setAttribute("message", message);
            request.getRequestDispatcher("customer/login-customer.jsp").forward(request, response);
            return;
        }
        System.out.println("customer login: " + customer.toString());
        request.getSession().setAttribute("customer", customer);
        response.sendRedirect("customer/ifCustomerHome.jsp");
    }

    private void logout(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession(false); // lấy session hiện tại (nếu có)
        if (session != null) {
            session.invalidate(); // huỷ session => đăng xuất
        }
        // chuyển về trang đăng nhập
        response.sendRedirect(request.getContextPath() + "/customer/login-customer.jsp");
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b)); // chuyển byte → hex
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

}
