package com.library.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.Category;
import com.library.model.CheatSheet;
import com.library.repository.CategoryRepository;
import com.library.repository.CheatSheetRepository;

@WebServlet("/user/cheatsheet/edit")
public class UserCheatSheetEditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository cheatRepo =
            new CheatSheetRepository();

    private CategoryRepository categoryRepo =
            new CategoryRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("/Servlet_OJT/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");
        int id = Integer.parseInt(request.getParameter("id"));

        CheatSheet cs =
                cheatRepo.getByIdAndUser(id, userId);

        if (cs == null) {
            response.sendRedirect("/Servlet_OJT/user/my-cheatsheets");
            return;
        }

        List<Category> categories =
                categoryRepo.getAll();

        request.setAttribute("cs", cs);
        request.setAttribute("categories", categories);

        request.getRequestDispatcher("/edit-cheatsheet.jsp")
               .forward(request, response);
    }
}