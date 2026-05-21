package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.repository.RatingRepository;

@WebServlet("/user/rating/save")
public class UserRateCheatSheetServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RatingRepository repo =
            new RatingRepository();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("/Servlet_OJT/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        int cheatSheetId =
                Integer.parseInt(request.getParameter("cheatSheetId"));

        int rating =
                Integer.parseInt(request.getParameter("rating"));

        repo.saveOrUpdate(userId, cheatSheetId, rating);

        response.sendRedirect(
                "/Servlet_OJT/cheatsheet?id=" + cheatSheetId);
    }
}