package nt.thuy.controllers.manager;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import nt.thuy.entity.Category;
import nt.thuy.entity.User;
import nt.thuy.services.CategoryService;
import nt.thuy.services.impl.CategoryServiceImpl;

@WebServlet("/manager/home")
public class ManagerHomeController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login"); // hoặc trang login
            return;
        }
        List<Category> listcate = cateService.findByUserId(user.getId());

        req.setAttribute("listcate", listcate);
        req.getRequestDispatcher("/views/manager/home.jsp").forward(req, resp);
    }
}
