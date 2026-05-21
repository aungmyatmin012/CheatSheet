package com.library.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.CheatSheet;
import com.library.model.User;
import com.library.repository.CheatSheetRepository;
import com.library.repository.UserRepository;

@WebServlet("/user/profile")
public class UserProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserRepository userRepo =
            new UserRepository();

    private CheatSheetRepository cheatRepo =
            new CheatSheetRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String idStr =
                request.getParameter("id");

        if (idStr == null) {
            response.sendRedirect("/Servlet_OJT/home");
            return;
        }

        int userId =
                Integer.parseInt(idStr);

        User profileUser =
                userRepo.getById(userId);

        if (profileUser == null) {
            response.sendRedirect("/Servlet_OJT/home");
            return;
        }

        List<CheatSheet> list =
                cheatRepo.getPublishedByUser(userId);

        request.setAttribute("profileUser", profileUser);
        request.setAttribute("list", list);

        request.getRequestDispatcher("/user-profile.jsp")
               .forward(request, response);
    }
}