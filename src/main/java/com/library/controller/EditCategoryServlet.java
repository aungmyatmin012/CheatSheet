package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.library.model.Category;
import com.library.repository.CategoryRepository;

@WebServlet("/admin/edit-category")
public class EditCategoryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CategoryRepository categoryRepository =
            new CategoryRepository();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(request.getParameter("id"));
        Category category =
                categoryRepository.findById(id);

        request.setAttribute("category", category);

        request.getRequestDispatcher(
                "edit-category.jsp")
                .forward(request, response);
    }
}