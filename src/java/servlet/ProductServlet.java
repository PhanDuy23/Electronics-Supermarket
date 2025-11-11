package servlet;

import dao.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Product;

@WebServlet("/product-servlet")
public class ProductServlet extends HttpServlet {

    @Override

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
            case "search":
                handleSearch(request, response);
                break;
            case "product-detail":
                handleProductDetail(request, response);
                break;
            default:
                response.setContentType("text/plain; charset=UTF-8");
                response.getWriter().write("Đường dẫn không khớp");
        }
    }

    private void handleSearch(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String keyword = request.getParameter("keyword");
        int limit = 5;
        String pageNowStr = request.getParameter("pageNow");
        int pageNow = 1;
        if (pageNowStr != null && !pageNowStr.isEmpty()) {
            pageNow = Integer.parseInt(pageNowStr);
        }
        int offset = (pageNow - 1) * limit;
        ProductDAO dao = new ProductDAO();
        List<Product> products = dao.searchProducts(keyword, offset, limit);
        int totalRecords = dao.getTotalProductByKeyword(keyword);
        int totalPages = (int) Math.ceil((double) totalRecords / limit);
        System.out.println("tổng product chứa keyword: " + totalRecords);
        if (products == null) {
            products = new ArrayList<>();
            response.setContentType("text/plain; charset=UTF-8");
            response.getWriter().write("Lỗi khi lấy danh sách đơn hàng");
        }

        request.getSession().setAttribute("products", products);
        request.getSession().setAttribute("keyword", keyword);
        request.getSession().setAttribute("totalPages", totalPages);
        request.getSession().setAttribute("pageNow", pageNow);
        request.getRequestDispatcher("customer/ifCustomerHome.jsp").forward(request, response);

    }

    private void handleProductDetail(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String productId = request.getParameter("productId");
        ProductDAO dao = new ProductDAO();
        Product product = dao.getProductById(productId);
        if(product == null){
            response.setContentType("text/plain; charset=UTF-8");
            response.getWriter().write("Đường dẫn không khớp");
            return;
        }
        System.out.println("Product detail: "+ product.toString());
        request.getSession().setAttribute("product", product);
        request.getRequestDispatcher("customer/ifProductDetail.jsp").forward(request, response);

    }
}
