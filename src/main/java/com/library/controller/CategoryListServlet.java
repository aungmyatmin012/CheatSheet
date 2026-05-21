package com.library.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.Category;
import com.library.repository.CategoryRepository;

@WebServlet("/admin/categories")
public class CategoryListServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        CategoryRepository repo = new CategoryRepository();

        List<Category> categories = repo.findAll();
        
        

        request.setAttribute("categories", categories);

        request.getRequestDispatcher("/admin/category-list.jsp")
                .forward(request, response);
    }
}