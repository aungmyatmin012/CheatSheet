package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.repository.CheatSheetRepository;

@WebServlet("/admin/delete-cheatsheet")
public class DeleteCheatSheetServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository repo =
            new CheatSheetRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        repo.delete(id);

        response.sendRedirect(
                "/Servlet_OJT/admin/list-cheatsheet");
    }
}