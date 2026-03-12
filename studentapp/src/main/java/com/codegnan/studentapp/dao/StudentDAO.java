package com.codegnan.studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.studentapp.model.Student;
import com.codegnan.studentapp.util.DBUtil;

public class StudentDAO {

	// Save student (INSERT)
	public boolean saveStudent(Student student) {

		String insertSQL = "insert into student(name,email,age) values(?,?,?)";

		try (Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(insertSQL)) {

			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setInt(3, student.getAge());

			int rows = ps.executeUpdate();
			return rows > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	// Retrieve all students (SELECT)
	public List<Student> getAllStudents() {

		List<Student> studentList = new ArrayList<>();

		String selectSQL = "select * from student";

		try (Connection con = DBUtil.getConnection();
				PreparedStatement pst = con.prepareStatement(selectSQL);
				ResultSet rs = pst.executeQuery()) {

			while (rs.next()) {

				Student s = new Student();

				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setAge(rs.getInt("age"));

				studentList.add(s);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return studentList;
	}

	// Get student by id (Used for Edit)
	public Student getStudentById(int id) {

		String sql = "select * from student where id=?";

		try (Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				Student s = new Student();

				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setAge(rs.getInt("age"));

				return s;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	// Update student
	public boolean updateStudent(Student student) {

		String sql = "update student set name=?, email=?, age=? where id=?";

		try (Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setInt(3, student.getAge());
			ps.setInt(4, student.getId());

			int rows = ps.executeUpdate();

			return rows > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	// Delete student
	public boolean deleteStudent(int id) {

		String sql = "delete from student where id=?";

		try (Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			int rows = ps.executeUpdate();

			return rows > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

}