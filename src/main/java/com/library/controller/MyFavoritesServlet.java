package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.repository.FavoriteRepository;

@WebServlet("/user/favorites")
public class MyFavoritesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private FavoriteRepository repo =
            new FavoriteRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if(session == null ||
           session.getAttribute("userId") == null){

            response.sendRedirect(
                    "/Servlet_OJT/login.jsp");

            return;
        }

        int userId =
                (Integer)
                session.getAttribute("userId");

        request.setAttribute(
                "list",
                repo.getMyFavorites(userId));

        request.getRequestDispatcher(
                "/favorites.jsp")
                .forward(request, response);
    }
}