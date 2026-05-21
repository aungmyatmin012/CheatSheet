package com.library.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.User;
import com.library.repository.UserRepository;

@WebServlet("/admin/user-list")
public class AdminUserListServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserRepository repo = new UserRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");

        List<User> list;

        if (email != null && !email.trim().isEmpty()) {
            list = repo.searchByEmail(email);

        } else {
            // ONLY ACTIVE USERS (default)
            list = repo.getAllActive();
        }

        request.setAttribute("list", list);

        request.getRequestDispatcher("/admin/user-list.jsp")
               .forward(request, response);
    }}