package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.CheatSheet;
import com.library.repository.CheatSheetRepository;
import com.library.repository.CommentRepository;
import com.library.repository.RatingRepository;

@WebServlet("/cheatsheet")
public class UserCheatSheetDetailServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository repo =
            new CheatSheetRepository();

    private CommentRepository commentRepo =
            new CommentRepository();

    private RatingRepository ratingRepo =
            new RatingRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String idStr =
                request.getParameter("id");

        if (idStr == null) {
            response.sendRedirect("/Servlet_OJT/cheatsheets");
            return;
        }

        int id =
                Integer.parseInt(idStr);

        HttpSession session =
                request.getSession(false);

        if (session != null &&
            session.getAttribute("userId") != null) {

            int userId =
                    (Integer) session.getAttribute("userId");

            boolean viewed =
                    repo.alreadyViewed(id, userId);

            if (!viewed) {
                repo.increaseView(id);
                repo.saveView(id, userId);
            }
        }

        CheatSheet cs =
                repo.getDetailById(id);

        if (cs == null) {
            response.sendRedirect("/Servlet_OJT/cheatsheets");
            return;
        }

        request.setAttribute("cs", cs);

        request.setAttribute(
                "comments",
                commentRepo.getByCheatSheet(id));

        request.setAttribute(
                "avgRating",
                ratingRepo.getAverageRating(id));

        request.setAttribute(
                "ratingCount",
                ratingRepo.getRatingCount(id));
        
        request.setAttribute(
                "viewUsers",
                repo.getViewUsers(id));

        request.getRequestDispatcher("/cheatsheet-detail.jsp")
               .forward(request, response);
    }
}