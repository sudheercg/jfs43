package com.codegnan.studentapp.controller;

import java.io.IOException;

import com.codegnan.studentapp.model.Student;
import com.codegnan.studentapp.service.StudentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editStudent")
public class EditStudentServlet extends HttpServlet {

    private StudentService service = new StudentService();

    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws IOException, ServletException {

        int id = Integer.parseInt(request.getParameter("id"));

        Student student = service.getStudentById(id);

        request.setAttribute("student", student);

        request.getRequestDispatcher("editStudent.jsp")
               .forward(request, response);
    }
}