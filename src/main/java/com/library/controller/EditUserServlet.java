package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.library.model.User;
import com.library.repository.UserRepository;

@WebServlet("/admin/edit-user")
public class EditUserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

	
    private UserRepository repo = new UserRepository();

    // 👉 Show edit form
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        User user = repo.findById(id);

        request.setAttribute("user", user);

        request.getRequestDispatcher("/admin/user-edit.jsp")
               .forward(request, response);
    }

    // 👉 Update user
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String role = request.getParameter("role");
        String status = request.getParameter("status");

        // 🔥 VALIDATION
        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()) {

            request.setAttribute("error", "Name and Email are required!");

            User user = repo.findById(id);
            request.setAttribute("user", user);

            request.getRequestDispatcher("/admin/user-edit.jsp")
                   .forward(request, response);
            return;
        }

        // 🔥 DUPLICATE EMAIL CHECK (important)
        if (repo.isEmailTaken(email, id)) {

            request.setAttribute("error", "Email already exists!");

            User user = repo.findById(id);
            request.setAttribute("user", user);

            request.getRequestDispatcher("/admin/user-edit.jsp")
                   .forward(request, response);
            return;
        }

        // 🔥 UPDATE OBJECT
        User user = new User();
        user.setId(id);
        user.setName(name);
        user.setEmail(email);
        user.setRole(role);
        user.setStatus(status);

        repo.update(user);

        // 🔥 redirect to list
        response.sendRedirect(
            request.getContextPath() + "/admin/user-list"
        );
    }
}