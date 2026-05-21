package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.CheatSheet;
import com.library.repository.CheatSheetRepository;

@WebServlet("/user/cheatsheet/update")
public class UserCheatSheetUpdateServlet extends HttpServlet {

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

            response.sendRedirect("/Servlet_OJT/login.jsp");
            return;
        }

        int userId =
                (Integer) session.getAttribute("userId");

        int id =
                Integer.parseInt(request.getParameter("id"));

        String title =
                request.getParameter("title");

        String content =
                request.getParameter("content");

        int categoryId =
                Integer.parseInt(
                request.getParameter("categoryId"));

        // user edit လုပ်ရင် admin approve ပြန်လို
        String status =
                "pending";

        CheatSheet cs =
                new CheatSheet();

        cs.setId(id);
        cs.setTitle(title);
        cs.setContent(content);
        cs.setCategoryId(categoryId);
        cs.setStatus(status);
        cs.setUserId(userId);

        repo.updateByUser(cs);

        response.sendRedirect(
                "/Servlet_OJT/user/my-cheatsheets");
    }
}