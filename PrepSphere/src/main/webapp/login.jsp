<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
String msg = (String) request.getAttribute("msg");

if (msg != null) {
%>

<div class="alert alert-danger text-center">
	<%=msg%>
</div>

<%
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.bundle.min.css"
	rel="stylesheet">

<link rel="stylesheet" href="css/style.css">

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
</head>
<body>


	<div class="container">

		<div class="row justify-content-center align-items-center vh-100">

			<div class="col-md-5">

				<div class="form-card">

					<div class="text-center mb-4">

						<h1 class="fw-bold">🚀 PrepSphere</h1>

						<p class="text-muted">Your Personal Interview Journey Tracker
						</p>

					</div>

					<h3 class="page-title text-center">Sign In</h3>

					<form action="LoginServlet" method="post"
						onsubmit="return validateLogin()">

						<div class="mb-3">

							<label class="form-label"> Email </label> <input type="email"
								id="email" name="email" class="form-control" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Password </label> <input
								type="password" id="password" name="password"
								class="form-control" required>

						</div>

						<button class="btn btn-custom w-100">Login</button>

					</form>

					<p class="text-center mt-3">

						Don't have an account? <a href="register.jsp"> Register Here </a>

					</p>

				</div>

			</div>

		</div>

	</div>
	<script>
		function validateLogin() {

			let email = document.getElementById("email").value.trim();

			let password = document.getElementById("password").value.trim();

			let emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[A-Za-z]{2,}$/;

			if (!emailPattern.test(email)) {

				alert("Please enter a valid email address");

				return false;
			}

			if (password.length < 6) {

				alert("Password must contain at least 6 characters");

				return false;
			}

			return true;
		}
	</script>

</body>

</html>