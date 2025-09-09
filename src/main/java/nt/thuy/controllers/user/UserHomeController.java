package nt.thuy.controllers.user;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import nt.thuy.entity.Category;
import nt.thuy.services.CategoryService;
import nt.thuy.services.impl.CategoryServiceImpl;

@WebServlet("/user/home")
public class UserHomeController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    CategoryService cateService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Category> listCategory = cateService.findAll();
        req.setAttribute("listcate", listCategory);
        RequestDispatcher rd = req.getRequestDispatcher("/views/user/home.jsp");
        rd.forward(req, resp);
    }
}
