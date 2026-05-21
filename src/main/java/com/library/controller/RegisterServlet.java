package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.User;
import com.library.repository.UserRepository;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // OPEN REGISTER PAGE
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/register.jsp")
               .forward(request, response);
    }

    // REGISTER PROCESS
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name =
                request.getParameter("name");

        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");

        // PASSWORD VALIDATION
        String error = null;

        if (password.length() < 8) {

            error =
                "Password must be at least 8 characters.";

        } else if (!password.matches(".*[A-Z].*")) {

            error =
                "Password must contain an uppercase letter.";

        } else if (!password.matches(".*[a-z].*")) {

            error =
                "Password must contain a lowercase letter.";

        } else if (!password.matches(".*\\d.*")) {

            error =
                "Password must contain a number.";

        } else if (!password.matches(".*[@$!%*?&].*")) {

            error =
                "Password must contain a special character.";
        }

        if (error != null) {

            request.setAttribute("error", error);

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);

            return;
        }

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        UserRepository repo =
                new UserRepository();

        boolean success =
                repo.register(user);

        if (success) {

            response.sendRedirect("login");

        } else {

            request.setAttribute(
                    "error",
                    "Registration Failed!");

            request.getRequestDispatcher("/register.jsp")
                   .forward(request, response);
        }
    }
}