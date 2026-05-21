package com.library.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.library.model.CheatSheet;
import com.library.repository.CheatSheetRepository;

@WebServlet("/cheatsheets")
public class UserCheatSheetListServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CheatSheetRepository repo =
            new CheatSheetRepository();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

    	String categoryIdStr =
    	        request.getParameter("categoryId");

    	List<CheatSheet> list;

    	if(categoryIdStr != null) {

    	    int categoryId =
    	            Integer.parseInt(categoryIdStr);

    	    list = repo.getPublishedByCategory(categoryId);

    	} else {

    	    // 🔥 show all published cheatsheets
    	    list = repo.getAllPublished();
    	}

    	request.setAttribute("list", list);

    	request.getRequestDispatcher("/cheatsheets.jsp")
    	       .forward(request, response);
    }
}