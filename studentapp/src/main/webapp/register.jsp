<!DOCTYPE html>
<html>
<head>
<title>Student Registration</title>
</head>

<body>

	<h2 align="center">Student Registration</h2>

	<br>

	<form action="register" method="POST">

		<table align="center" border="0" cellpadding="8">

			<tr>
				<td>Name</td>
				<td><input type="text" name="name" required></td>
			</tr>

			<tr>
				<td>Email</td>
				<td><input type="email" name="email" required></td>
			</tr>

			<tr>
				<td>Age</td>
				<td><input type="number" name="age" required></td>
			</tr>

			<tr>
				<td>Password</td>
				<td><input type="password" name="password" required></td>
			</tr>

			<tr>
				<td></td>
				<td><input type="submit" value="Register"></td>
			</tr>

		</table>

	</form>

	<br>
	<br>

	<p align="center">
		Already registered? <a href="index.jsp">Login Here</a>
	</p>

</body>
</html>