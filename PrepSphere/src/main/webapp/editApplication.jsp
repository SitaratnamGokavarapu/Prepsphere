<%@ page import="com.prepsphere.model.Application"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}

Application app = (Application) request.getAttribute("application");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Application</title>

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

					<h2 class="page-title">Edit Application</h2>

					<form action="updateApplication" method="post"
						onsubmit="return validateApplication()">

						<input type="hidden" name="applicationId"
							value="<%=app.getApplicationId()%>">

						<div class="mb-3">

							<label class="form-label"> Company ID </label> <input
								type="number" id="companyId" name="companyId"
								class="form-control" value="<%=app.getCompanyId()%>" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Role Applied </label> <input
								type="text" id="roleApplied" name="roleApplied"
								class="form-control" value="<%=app.getRoleApplied()%>" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Application Date </label> <input
								type="date" id="applicationDate" name="applicationDate"
								class="form-control" value="<%=app.getApplicationDate()%>"
								required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Status </label> <select name="status"
								id="status" class="form-select">

								<option value="Applied"
									<%=app.getStatus().equals("Applied") ? "selected" : ""%>>
									Applied</option>

								<option value="Interview Scheduled"
									<%=app.getStatus().equals("Interview Scheduled") ? "selected" : ""%>>
									Interview Scheduled</option>

								<option value="Selected"
									<%=app.getStatus().equals("Selected") ? "selected" : ""%>>
									Selected</option>

								<option value="Rejected"
									<%=app.getStatus().equals("Rejected") ? "selected" : ""%>>
									Rejected</option>

							</select>

						</div>

						<button type="submit" class="btn btn-custom w-100">

							Update Application</button>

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

			if (companyId <= 0) {

				alert("Enter valid company ID");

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