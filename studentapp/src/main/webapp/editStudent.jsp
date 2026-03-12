<%@ page import="com.codegnan.studentapp.model.Student"%>

<%
Student student = (Student) request.getAttribute("student");
%>

<!DOCTYPE html>
<html>
<head>
<title>Edit Student</title>
</head>

<body>

	<h1 align="center">Student Management System</h1>

	<hr>

	<h2 align="center">Edit Student</h2>

	<br>

	<form action="updateStudent" method="post">

		<input type="hidden" name="id" value="<%=student.getId()%>">

		<table align="center" border="0" cellpadding="8">

			<tr>
				<td>Name</td>
				<td><input type="text" name="name"
					value="<%=student.getName()%>" required></td>
			</tr>

			<tr>
				<td>Email</td>
				<td><input type="email" name="email"
					value="<%=student.getEmail()%>" required></td>
			</tr>

			<tr>
				<td>Age</td>
				<td><input type="number" name="age"
					value="<%=student.getAge()%>" required></td>
			</tr>

			<tr>
				<td></td>
				<td><input type="submit" value="Update Student"></td>
			</tr>

		</table>

	</form>

	<br>
	<br>

	<p align="center">
		<a href="listStudents">Back to Student List</a>
	</p>

</body>
</html>