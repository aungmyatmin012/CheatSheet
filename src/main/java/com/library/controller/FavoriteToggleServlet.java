package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.repository.FavoriteRepository;

@WebServlet("/user/favorite/toggle")
public class FavoriteToggleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private FavoriteRepository repo =
            new FavoriteRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect("/Servlet_OJT/login.jsp");
            return;
        }

        int userId =
                (Integer) session.getAttribute("userId");

        int cheatSheetId =
                Integer.parseInt(
                        request.getParameter("id"));

        boolean favorite =
                repo.isFavorite(userId, cheatSheetId);

        if (favorite) {
            repo.remove(userId, cheatSheetId);
        } else {
            repo.add(userId, cheatSheetId);
        }

        response.sendRedirect(
                "/Servlet_OJT/cheatsheet?id=" + cheatSheetId);
    }
}