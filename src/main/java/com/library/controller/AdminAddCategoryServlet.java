package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.Category;
import com.library.repository.CategoryRepository;

@WebServlet("/admin/add-category")
public class AdminAddCategoryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name =
                request.getParameter("name");

        Category category =
                new Category();

        category.setName(name);

        CategoryRepository repo =
                new CategoryRepository();

        boolean success =
                repo.add(category);

        if(success) {

            response.sendRedirect(
                    "dashboard");

        } else {

            response.sendRedirect(
                    "add-category.jsp");
        }
    }
}