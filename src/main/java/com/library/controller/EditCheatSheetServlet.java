package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.CheatSheet;
import com.library.repository.CheatSheetRepository;

@WebServlet("/admin/edit-cheatsheet")
public class EditCheatSheetServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository repo =
            new CheatSheetRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        CheatSheet cheatSheet =
                repo.findById(id);

        request.setAttribute(
                "cheatSheet",
                cheatSheet);

        request.getRequestDispatcher(
                "/admin/edit-cheatsheet.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        String title =
                request.getParameter("title");

        String content =
                request.getParameter("content");

        int categoryId = Integer.parseInt(
                request.getParameter("categoryId"));

        CheatSheet c = new CheatSheet();

        c.setId(id);
        c.setTitle(title);
        c.setContent(content);
        c.setCategoryId(categoryId);

        boolean status = repo.update(c);

        if (status) {
            response.sendRedirect(
                    "/Servlet_OJT/admin/list-cheatsheet");
        } else {
            response.getWriter().println("Update Failed");
        }
    }
}