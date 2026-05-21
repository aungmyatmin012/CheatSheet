package com.library.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.CheatSheet;
import com.library.repository.CheatSheetRepository;

@WebServlet("/admin/pending-cheatsheets")
public class AdminPendingCheatSheetsServlet
        extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository repo =
            new CheatSheetRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<CheatSheet> list =
                repo.getPendingCheatSheets();

        request.setAttribute("list", list);

        request.getRequestDispatcher(
                "/admin/pending-cheatsheets.jsp")
                .forward(request, response);
    }
}