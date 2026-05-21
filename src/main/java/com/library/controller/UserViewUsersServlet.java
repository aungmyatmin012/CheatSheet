package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.repository.CheatSheetRepository;

@WebServlet("/views")
public class UserViewUsersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository repo =
            new CheatSheetRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String idStr =
                request.getParameter("cheatSheetId");

        if(idStr == null){

            response.sendRedirect(
                    "/Servlet_OJT/cheatsheets");

            return;
        }

        int cheatSheetId =
                Integer.parseInt(idStr);

        request.setAttribute(
                "users",
                repo.getViewUsers(cheatSheetId));

        request.getRequestDispatcher(
                "/view-users.jsp")
               .forward(request, response);
    }
}