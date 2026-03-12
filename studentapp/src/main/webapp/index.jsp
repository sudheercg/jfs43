<!DOCTYPE html>
<html>
<head>
<title>Student Management System</title>
</head>

<body>

	<h1 align="center">Student Management System</h1>

	<hr>

	<h2 align="center">User Login</h2>

	<br>

	<form action="login" method="POST">

		<table align="center" border="0" cellpadding="8">

			<tr>
				<td>Username</td>
				<td><input type="text" name="username" required></td>
			</tr>

			<tr>
				<td>Password</td>
				<td><input type="password" name="password" required></td>
			</tr>

			<tr>
				<td></td>
				<td><input type="submit" value="Login"></td>
			</tr>

		</table>

	</form>

	<br>
	<br>

	<p align="center">
		Not registered? <a href="register.jsp">Register Here</a>
	</p>

</body>
</html>