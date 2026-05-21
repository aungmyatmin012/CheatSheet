package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.repository.CheatSheetRepository;

@WebServlet("/admin/reject-cheatsheet")
public class AdminRejectCheatSheetServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository repo =
            new CheatSheetRepository();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(request.getParameter("id"));

        String reason =
                request.getParameter("reason");

        repo.reject(id, reason);

        response.sendRedirect(
                "/Servlet_OJT/admin/pending-cheatsheets");
    }
}