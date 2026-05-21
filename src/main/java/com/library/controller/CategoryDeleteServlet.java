package com.library.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.repository.CategoryRepository;

@WebServlet("/admin/delete-category")
public class CategoryDeleteServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        CategoryRepository repo = new CategoryRepository();

        repo.delete(id);

        response.sendRedirect("categories");
    }
}