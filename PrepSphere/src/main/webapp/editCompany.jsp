<%@ page import="com.prepsphere.model.Company"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}

Company company = (Company) request.getAttribute("company");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Company</title>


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

			<div class="col-md-8">

				<div class="form-card">

					<h2 class="page-title">Edit Company</h2>

					<form action="UpdateCompanyServlet" method="post"
						onsubmit="return validateCompany()">

						<input type="hidden" name="companyId"
							value="<%=company.getCompanyId()%>">

						<div class="mb-3">

							<label class="form-label"> Company Name </label> <input
								type="text" id="companyName" name="companyName"
								class="form-control" value="<%=company.getCompanyName()%>"
								required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Location </label> <input type="text"
								id="location" name="location" class="form-control"
								value="<%=company.getLocation()%>" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Package (LPA) </label> <input
								type="number" step="0.01" id="packageLpa" name="packageLpa"
								class="form-control" value="<%=company.getPackageLpa()%>"
								required>

						</div>

						<button type="submit" class="btn btn-custom w-100">

							Update Company</button>

					</form>

				</div>

			</div>

		</div>

	</div>

	<script>
		function validateCompany() {

			let companyName = document.getElementById("companyName").value
					.trim();

			let location = document.getElementById("location").value.trim();

			let packageLpa = document.getElementById("packageLpa").value;

			if (companyName.length < 2) {

				alert("Company name should contain at least 2 characters");

				return false;
			}

			if (location.length < 2) {

				alert("Location should contain at least 2 characters");

				return false;
			}

			if (packageLpa <= 0) {

				alert("Package must be greater than 0");

				return false;
			}

			return true;
		}
	</script>

</body>
</html>