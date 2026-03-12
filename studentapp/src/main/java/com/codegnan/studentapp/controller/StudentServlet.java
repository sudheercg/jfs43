package com.codegnan.studentapp.controller;

import java.io.IOException;

import com.codegnan.studentapp.model.Student;
import com.codegnan.studentapp.service.StudentService;
import com.codegnan.studentapp.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class StudentServlet extends HttpServlet {

    private StudentService service = new StudentService();
    private UserService userService = new UserService();
 
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException, ServletException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        int age = Integer.parseInt(request.getParameter("age"));
        String password = request.getParameter("password");

        Student student = new Student(name,email,age);

        boolean studentSaved = service.registerStudent(student);

        boolean userSaved = userService.createUser(email,password);

        if(studentSaved && userSaved){

        	request.setAttribute("message", "Registration Successful");
        	request.getRequestDispatcher("index.jsp").forward(request, response);

        }else{

            response.getWriter().println("<h3>Registration Failed</h3>");
        }
    }
}