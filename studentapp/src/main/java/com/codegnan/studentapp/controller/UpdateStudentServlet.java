package com.codegnan.studentapp.controller;

import java.io.IOException;

import com.codegnan.studentapp.model.Student;
import com.codegnan.studentapp.service.StudentService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {

    private StudentService service = new StudentService();

    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        int age = Integer.parseInt(request.getParameter("age"));

        Student student = new Student(id, name, email, age);

        service.updateStudent(student);

        response.sendRedirect("listStudents");
    }
}