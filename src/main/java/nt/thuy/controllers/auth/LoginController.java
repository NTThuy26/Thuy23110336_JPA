package nt.thuy.controllers.auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import nt.thuy.entity.User;
import nt.thuy.services.UserService;
import nt.thuy.services.impl.UserServiceImpl;

import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User u = userService.login(username, password);
        if (u != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", u);

            if (u.getRoleid() == 1) {
                resp.sendRedirect(req.getContextPath() + "/user/profile");
            } else if (u.getRoleid() == 2) {
                resp.sendRedirect(req.getContextPath() + "/manager/home");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/categories");
            }
        } else {
            req.setAttribute("error", "Invalid login!");
            req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
        }
    }
}
