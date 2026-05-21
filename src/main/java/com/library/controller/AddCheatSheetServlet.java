package com.library.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.Category;
import com.library.model.CheatSheet;
import com.library.repository.CheatSheetRepository;

@WebServlet("/admin/add-cheatsheet")
public class AddCheatSheetServlet extends HttpServlet {
	
    private static final long serialVersionUID = 1L;


    private CheatSheetRepository repo = new CheatSheetRepository();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Category> categories = repo.getAllCategories();

        request.setAttribute("categories", categories);

        request.getRequestDispatcher("/admin/add-cheatsheet.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String content = request.getParameter("content");
        int categoryId = Integer.parseInt(request.getParameter("categoryId"));

        CheatSheet cheatSheet = new CheatSheet();
        cheatSheet.setTitle(title);
        cheatSheet.setContent(content);
        cheatSheet.setCategoryId(categoryId);

        repo.add(cheatSheet);

        response.sendRedirect(request.getContextPath() + "/admin/add-cheatsheet");
    }
}
