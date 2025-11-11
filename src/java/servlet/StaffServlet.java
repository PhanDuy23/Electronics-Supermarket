package servlet;

import dao.StaffDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import model.Staff;
import model.User;
import model.WarehouseStaff;

@WebServlet("/staff")
public class StaffServlet extends HttpServlet {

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
                staffLogin(request, response);
                break;
            default:
                response.setContentType("text/plain; charset=UTF-8");
                response.getWriter().write("Action không khớp");
        }
    }

    private void staffLogin(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String email = request.getParameter("email");
        String password = hashPassword(request.getParameter("password"));
        System.out.println("password: "+ password);
        String message = "";
        System.out.println("email: " + email);
        StaffDAO staffDao = new StaffDAO();
        Staff staff = staffDao.getStaffByEmail(email);
        System.out.println("Staff login: " + staff.toString());
        if (staff == null) {
            message = "Email không tồn tại!";
            request.setAttribute("message", message);
            request.getRequestDispatcher("login-staff.jsp").forward(request, response);
            return;
        }

        if (!staff.getPassword().equals(password)) {
            message = "Mật khẩu không chính xác!";
            request.setAttribute("message", message);
            request.getRequestDispatcher("login-staff.jsp").forward(request, response);
            return;
        }
        staff.setPassword(null);
        request.getSession().setAttribute("staff", staff);
        response.sendRedirect("staff/ifWarehouseStaffHome.jsp");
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
