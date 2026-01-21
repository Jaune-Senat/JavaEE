package com.hello.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet implementation class CoursesServlet
 */
@WebServlet("/courses")
public class CoursesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<String> courses = new ArrayList<>();
		courses.add("Pain");
		courses.add("Poulet");
		courses.add("Viande");
		courses.add("Riz");
		
		request.setAttribute("listCourses", courses);
		
		request.getRequestDispatcher("/WEB-INF/courses.jsp").forward(request, response);
	}

}
