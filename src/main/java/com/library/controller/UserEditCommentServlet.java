package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.Comment;
import com.library.repository.CommentRepository;

@WebServlet("/user/comment/edit")
public class UserEditCommentServlet extends HttpServlet {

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

        Comment comment =
                repo.getByIdAndUser(id, userId);

        if (comment == null) {
            response.sendRedirect("/Servlet_OJT/home");
            return;
        }

        request.setAttribute("comment", comment);

        request.getRequestDispatcher("/edit-comment.jsp")
               .forward(request, response);
    }
}