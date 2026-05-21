package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.repository.CommentRepository;

@WebServlet("/user/comment/delete")
public class UserDeleteCommentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CommentRepository repo =
            new CommentRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect("/Servlet_OJT/login.jsp");
            return;
        }

        int userId =
                (Integer) session.getAttribute("userId");

        int id =
                Integer.parseInt(request.getParameter("id"));

        int cheatSheetId =
                Integer.parseInt(request.getParameter("cheatSheetId"));

        repo.deleteByUser(id, userId);

        response.sendRedirect(
                "/Servlet_OJT/cheatsheet?id=" + cheatSheetId);
    }
}