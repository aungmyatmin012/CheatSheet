package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.CheatSheet;
import com.library.repository.CheatSheetRepository;

@WebServlet("/user/cheatsheet/create")
public class UserCreateCheatSheetServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository repo =
            new CheatSheetRepository();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect("/Servlet_OJT/login");
            return;
        }

        int userId =
                (Integer) session.getAttribute("userId");

        String title =
                request.getParameter("title");

        String content =
                request.getParameter("content");

        int categoryId =
                Integer.parseInt(
                        request.getParameter("categoryId"));

        String visibility =
                request.getParameter("visibility");

        String status;

        if ("private".equals(visibility)) {

            status = "private";

        } else {

            status = "pending";
        }

        CheatSheet cs =
                new CheatSheet();

        cs.setTitle(title);
        cs.setContent(content);
        cs.setCategoryId(categoryId);
        cs.setVisibility(visibility);
        cs.setStatus(status);
        cs.setUserId(userId);

        repo.addByUser(cs);

        response.sendRedirect(
                "/Servlet_OJT/user/my-cheatsheets");
    }
}