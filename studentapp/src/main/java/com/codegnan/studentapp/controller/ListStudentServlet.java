package com.codegnan.studentapp.controller;

import java.io.IOException;
import java.util.List;

import com.codegnan.studentapp.model.Student;
import com.codegnan.studentapp.service.StudentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/listStudents")
public class ListStudentServlet extends HttpServlet {

    private StudentService service = new StudentService();

    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws IOException, ServletException {

        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("userSession") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        // Get student list from service
        List<Student> studentsList = service.getAllStudents();

        // Store in request scope
        request.setAttribute("students", studentsList);

        // Forward to JSP
        request.getRequestDispatcher("students.jsp")
               .forward(request, response);
    }
}