package com.codegnan.studentapp.service;

import java.util.List;

import com.codegnan.studentapp.dao.StudentDAO;
import com.codegnan.studentapp.model.Student;

public class StudentService {

	private StudentDAO dao = new StudentDAO();

	// Register Student
	public boolean registerStudent(Student student) {

		if (student.getName() == null || student.getEmail() == null || student.getAge() <= 0) {
			return false;
		}

		return dao.saveStudent(student);
	}

	// Get all students
	public List<Student> getAllStudents() {
		return dao.getAllStudents();
	}

	// Get a student by id (used for Edit)
	public Student getStudentById(int id) {
		return dao.getStudentById(id);
	}

	// Update student details
	public boolean updateStudent(Student student) {

		if (student.getName() == null || student.getEmail() == null || student.getAge() <= 0) {
			return false;
		}

		return dao.updateStudent(student);
	}

	// Delete student
	public boolean deleteStudent(int id) {
		return dao.deleteStudent(id);
	}
}