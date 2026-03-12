package com.codegnan.studentapp.controller;

import java.io.IOException;

import com.codegnan.studentapp.model.User;
import com.codegnan.studentapp.service.UserService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
	
	private UserService service = new UserService();
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		
		// get the params from form
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		
		//validate the credentials
		User user =service.login(username, password);
		
		if(user !=null) {
			
			//Create a session object to hold user data
			HttpSession session = request.getSession();
			session.setAttribute("userSession", user);
			
			//redirect the successfully logged in user to listStudents page
			response.sendRedirect("listStudents");
					
		}else {
			response.setContentType("text/html");
			/*
			 * response.getWriter().
			 * println("<h3> Invalid Credentials, please check again</h3>");
			 * response.getWriter().println("<a href='login.html'> Try again </a>");
			 */
			 response.getWriter().println("<h3>Invalid username or password</h3>");
	            response.getWriter().println("<a href='index.jsp'>Try again</a>");
		}
		
		
		
		
		
	}

}
