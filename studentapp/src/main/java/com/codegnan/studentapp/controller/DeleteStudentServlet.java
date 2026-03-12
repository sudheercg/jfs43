package com.codegnan.studentapp.controller;

import java.io.IOException;

import com.codegnan.studentapp.service.StudentService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {

    private StudentService service = new StudentService();

    public void doGet(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        service.deleteStudent(id);

        response.sendRedirect("listStudents");
    }
}