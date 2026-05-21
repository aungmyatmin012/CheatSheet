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

@WebServlet("/user/my-cheatsheets")
public class UserMyCheatSheetsServlet
        extends HttpServlet {
	
	private static final long serialVersionUID = 1L;


    private CheatSheetRepository repo =
            new CheatSheetRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if(session == null ||
           session.getAttribute("userId") == null) {

            response.sendRedirect(
                    "/Servlet_OJT/login.jsp");

            return;
        }

        int userId =
                (Integer) session.getAttribute("userId");

        List<CheatSheet> list =
                repo.getByUser(userId);

        request.setAttribute("list", list);

        request.getRequestDispatcher(
                "/my-cheatsheets.jsp")
                .forward(request, response);
    }
}