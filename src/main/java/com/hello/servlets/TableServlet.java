package com.hello.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class TableServlet
 */
@WebServlet("/table")
public class TableServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String nombreParam = request.getParameter("nombre");
		
		int nombre = 5;
		
		if (nombreParam != null && !nombreParam.isEmpty()) {
			
			try {
				nombre = Integer.parseInt(nombreParam);
			} catch (Exception e) {
				nombre = 5;
			}
		}
		
		request.setAttribute("nombre", nombre);
		
		
		request.getRequestDispatcher("/WEB-INF/table.jsp").forward(request, response);
	}

}
