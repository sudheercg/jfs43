<%@ page import="java.util.*,com.codegnan.studentapp.model.Student"%>

<!DOCTYPE html>
<html>
<head>
<title>Student Dashboard</title>
</head>

<body>

	<h1 align="center">Student Management System</h1>

	<hr>

	<h2 align="center">Student List</h2>

	<p align="center">
		<a href="register.jsp">Add New Student</a>
	</p>

	<br>

	<table align="center" border="1" cellpadding="8">

		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Age</th>
			<th>Actions</th>
		</tr>

		<%
		List<Student> students = (List<Student>) request.getAttribute("students");

		if (students != null) {
			for (Student s : students) {
		%>

		<tr>

			<td><%=s.getId()%></td>
			<td><%=s.getName()%></td>
			<td><%=s.getEmail()%></td>
			<td><%=s.getAge()%></td>

			<td><a href="editStudent?id=<%=s.getId()%>">Edit</a>

				&nbsp;&nbsp; <a href="deleteStudent?id=<%=s.getId()%>"
				onclick="return confirm('Are you sure you want to delete?')">
					Delete </a></td>

		</tr>

		<%
		}
		}
		%>

	</table>

	<br>
	<br>

	<p align="center">
		<a href="logout">Logout</a>
	</p>

</body>
</html>