package com.library.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.library.model.Category;
import com.library.repository.CategoryRepository;

@WebServlet("/user/cheatsheet/new")
public class UserCheatSheetNewServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CategoryRepository repo =
            new CategoryRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<Category> categories =
                repo.getAll();

        request.setAttribute("categories",
                             categories);

        request.getRequestDispatcher(
                "/create-cheatsheet.jsp")
                .forward(request, response);
    }
}