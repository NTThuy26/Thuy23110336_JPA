package nt.thuy.controllers.admin;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import nt.thuy.entity.Category;
import nt.thuy.services.CategoryService;
import nt.thuy.services.impl.CategoryServiceImpl;

@WebServlet(urlPatterns= {"/admin/categories", "/admin/category/add", "/admin/category/edit", "/admin/category/delete"})
public class CategoryController extends HttpServlet{
	CategoryService cateService = new CategoryServiceImpl();
	//= @Inject
	//private CategoryService cateService; --> them thu vien weild-...-core vaf them file beans
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		List<Category> listCategory = cateService.findAll();
//		req.setAttribute("listcate", listCategory);
//		RequestDispatcher rd = req.getRequestDispatcher("/views/admin/categories.jsp");
		String action = req.getServletPath();

        if (action.equals("/admin/category/delete")) {
            int id = Integer.parseInt(req.getParameter("id"));
            cateService.delete(id);
            resp.sendRedirect(req.getContextPath() + "/admin/categories");
        } else if (action.equals("/admin/category/edit")) {
            int id = Integer.parseInt(req.getParameter("id"));
            Category cate = cateService.findById(id);
            req.setAttribute("cate", cate);
            req.getRequestDispatcher("/views/admin/category-form.jsp").forward(req, resp);
        } else if (action.equals("/admin/category/add")) {
            req.getRequestDispatcher("/views/admin/category-form.jsp").forward(req, resp);
        } else {
            // list
            List<Category> listCategory = cateService.findAll();
            req.setAttribute("listcate", listCategory);
            RequestDispatcher rd = req.getRequestDispatcher("/views/admin/categories.jsp");
            rd.forward(req, resp);
;
        }
	}
	
	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getServletPath();
        String name = req.getParameter("categoryname");

        if (action.equals("/admin/category/add")) {
            Category cate = new Category();
            cate.setCategoryname(name);
            cateService.create(cate);
        } else if (action.equals("/admin/category/edit")) {
            int id = Integer.parseInt(req.getParameter("id"));
            Category cate = new Category();
            cate.setId(id);
            cate.setCategoryname(name);
            cateService.update(cate);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/categories");
    }
}
