package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.Comment;
import com.library.repository.CommentRepository;

@WebServlet("/user/comment/add")
public class UserAddCommentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CommentRepository repo =
            new CommentRepository();

    @Override
    protected void doPost(HttpServletRequest request,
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
                request.getParameter("cheatSheetId"));

        String content =
                request.getParameter("content");

        Comment comment =
                new Comment();

        comment.setUserId(userId);
        comment.setCheatSheetId(cheatSheetId);
        comment.setContent(content);

        repo.add(comment);

        response.sendRedirect(
                "/Servlet_OJT/cheatsheet?id=" + cheatSheetId);
    }
}