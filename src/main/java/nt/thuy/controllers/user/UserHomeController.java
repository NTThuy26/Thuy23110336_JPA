package nt.thuy.controllers.user;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import nt.thuy.entity.Category;
import nt.thuy.entity.User;
import nt.thuy.services.UserService;
import nt.thuy.services.impl.UserServiceImpl;
import nt.thuy.services.CategoryService;
import nt.thuy.services.impl.CategoryServiceImpl;

@WebServlet("/user/profile")
public class UserHomeController extends HttpServlet {
//    private static final long serialVersionUID = 1L;
//    CategoryService cateService = new CategoryServiceImpl();
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        List<Category> listCategory = cateService.findAll();
//        req.setAttribute("listcate", listCategory);
//        RequestDispatcher rd = req.getRequestDispatcher("/views/user/profile.jsp");
//        rd.forward(req, resp);
//    }
	private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // giả định lấy user có id=1
        User user = userService.findById(1L);
        req.setAttribute("user", user);

        RequestDispatcher rd = req.getRequestDispatcher("/views/user/profile.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        // Lấy dữ liệu từ form
        Long id = Long.parseLong(req.getParameter("id"));
        String fullname = req.getParameter("fullname");
        String phone = req.getParameter("phone");

        User user = userService.findById(id);
        if (user != null) {
            user.setFullname(fullname);
            user.setPhone(phone);

            // Xử lý upload file ảnh
            Part filePart = req.getPart("file");
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

                String uploadDir = req.getServletContext().getRealPath("/") + "uploads";
                File uploadDirFile = new File(uploadDir);
                if (!uploadDirFile.exists()) {
                    uploadDirFile.mkdirs();
                }

                File uploadedFile = new File(uploadDirFile, fileName);
                filePart.write(uploadedFile.getAbsolutePath());

                user.setImage(fileName);
            }

            userService.update(user);
        }

        resp.sendRedirect(req.getContextPath() + "/user/profile");
    }
}
