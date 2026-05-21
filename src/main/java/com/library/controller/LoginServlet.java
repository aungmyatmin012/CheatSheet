package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.User;
import com.library.repository.UserRepository;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // OPEN LOGIN PAGE
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/login.jsp")
               .forward(request, response);
    }

    // LOGIN PROCESS
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");

        UserRepository repo =
                new UserRepository();

        User user =
                repo.login(email, password);

        if (user != null) {

            HttpSession session =
                    request.getSession();

            session.setAttribute("user", user);

            session.setAttribute(
                    "userId",
                    user.getId());

            session.setAttribute(
                    "userName",
                    user.getName());

            if (user.getRole()
                    .equals("ADMIN")) {

                response.sendRedirect(
                        "admin/dashboard");

            } else {

                response.sendRedirect(
                        "home");
            }

        } else {

            request.setAttribute(
                    "error",
                    "Invalid email or password!");

            request.getRequestDispatcher(
                    "/login")
                   .forward(request, response);
        }
    }
}