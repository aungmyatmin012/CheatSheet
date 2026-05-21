package com.library.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.CheatSheet;
import com.library.repository.CheatSheetRepository;

@WebServlet("/cheatsheets/search")
public class UserSearchCheatSheetServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository repo =
            new CheatSheetRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String keyword =
                request.getParameter("keyword");

        if (keyword == null ||
            keyword.trim().isEmpty()) {

            response.sendRedirect(
                    "/Servlet_OJT/home");

            return;
        }

        List<CheatSheet> list =
                repo.searchPublished(keyword.trim());

        request.setAttribute("list", list);
        request.setAttribute("keyword", keyword);

        request.getRequestDispatcher(
                "/search-result.jsp")
                .forward(request, response);
    }
}