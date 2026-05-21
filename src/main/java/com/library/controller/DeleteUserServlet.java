package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.library.repository.UserRepository;

@WebServlet("/admin/delete-user")
public class DeleteUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;


    private UserRepository repo = new UserRepository();

    // 👉 show confirm page
 // 👉 direct delete
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        repo.softDelete(id);

        response.sendRedirect(
            request.getContextPath()
            + "/admin/user-list");
    }

    // 👉 actual delete
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        repo.softDelete(id);

        response.sendRedirect(
            request.getContextPath() + "/admin/user-list"
        );
    }
}
