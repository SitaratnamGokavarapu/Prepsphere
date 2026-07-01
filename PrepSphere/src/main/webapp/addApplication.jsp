<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>



<%@ page import="java.util.List"%>
<%@ page import="com.prepsphere.model.Company"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Application</title>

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

					<h2 class="page-title">Add Application</h2>

					<form action="ApplicationServlet" method="post"
						onsubmit="return validateApplication()">

						<div class="mb-3">

							<label class="form-label">Company</label> <select
								name="companyId" id="companyId" class="form-select" required>

								<option value="">Select Company</option>

								<%
								List<Company> companies = (List<Company>) request.getAttribute("companies");

								if (companies != null) {
									for (Company company : companies) {
								%>

								<option value="<%=company.getCompanyId()%>">
									<%=company.getCompanyName()%>
								</option>

								<%
								}
								}
								%>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Role Applied </label> <input
								type="text" id="roleApplied" name="roleApplied"
								class="form-control" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Application Date </label> <input
								type="date" id="applicationDate" name="applicationDate"
								class="form-control" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Status </label> <select name="status"
								id="status" class="form-select">



								<option value="Applied">Applied</option>

								<option value="Interview Scheduled">Interview Scheduled
								</option>

								<option value="Selected">Selected</option>

								<option value="Rejected">Rejected</option>

							</select>

						</div>

						<button type="submit" class="btn btn-custom w-100">Add
							Application</button>
					</form>

				</div>

			</div>

		</div>

	</div>

	<script>
		function validateApplication() {

			let companyId = document.getElementById("companyId").value;

			let role = document.getElementById("roleApplied").value.trim();

			let applicationDate = document.getElementById("applicationDate").value;

			let today = new Date().toISOString().split("T")[0];

			if (applicationDate > today) {

				alert("Application date cannot be a future date");

				return false;
			}

			if (companyId === "") {

				alert("Please select a company");

				return false;
			}

			if (role.length < 2) {

				alert("Role should contain at least 2 characters");

				return false;
			}

			if (applicationDate === "") {

				alert("Please select application date");

				return false;
			}

			return true;
		}
	</script>

</body>
</html>
