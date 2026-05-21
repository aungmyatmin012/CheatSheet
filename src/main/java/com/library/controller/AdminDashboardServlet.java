package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.library.repository.CategoryRepository;
import com.library.repository.CheatSheetRepository;
import com.library.repository.UserRepository;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;


    private UserRepository userRepo = new UserRepository();
    private CheatSheetRepository cheatRepo = new CheatSheetRepository();
    private CategoryRepository categoryRepo = new CategoryRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // 🔥 STATS
        int totalUsers = userRepo.countAll();
        int activeUsers = userRepo.countActive();

        int totalCheatsheets = cheatRepo.countAll();
        int totalCategories = categoryRepo.countAll();

        // send to JSP
        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("activeUsers", activeUsers);
        request.setAttribute("totalCheatsheets", totalCheatsheets);
        request.setAttribute("totalCategories", totalCategories);

        request.getRequestDispatcher("/admin/dashboard.jsp")
               .forward(request, response);
    }
}