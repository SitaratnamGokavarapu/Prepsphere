<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.prepsphere.model.User"%>


<%
User user = (User) session.getAttribute("user");

if (user == null) {
	response.sendRedirect("login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Company - PrepSphere</title>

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
	<%@ include file="navbar.jsp"%>
	<div class="container mt-5">

		<div class="row justify-content-center">

			<div class="col-md-6">

				<div class="form-card">

					<h2 class="page-title">🏢 Add Company</h2>

					<form action="CompanyServlet" method="post">

						<div class="mb-3">

							<label class="form-label"> Company Name </label> <input
								type="text" name="companyName" class="form-control">

						</div>

						<div class="mb-3">

							<label class="form-label"> Location </label> <input type="text"
								name="location" class="form-control">

						</div>

						<div class="mb-3">

							<label class="form-label"> Package </label> <input type="number"
								step="0.01" name="packageLpa" class="form-control">

						</div>

						<button class="btn btn-custom">Save Company</button>

					</form>

				</div>

			</div>

		</div>

	</div>
</body>
</html>