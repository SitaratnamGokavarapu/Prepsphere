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

			<div class="col-md-7">

				<div class="form-card">

					<h2 class="page-title">Add Application</h2>

					<form action="ApplicationServlet" method="post">

						<div class="mb-3">

							<label class="form-label"> Company </label> <select
								name="companyId" class="form-select">

								<%
								List<Company> companies = (List<Company>) request.getAttribute("companies");

								for (Company company : companies) {
								%>

								<option value="<%=company.getCompanyId()%>">
									<%=company.getCompanyName()%>
								</option>

								<%
								}
								%>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Role Applied </label> <input
								type="text" name="roleApplied" class="form-control">

						</div>

						<div class="mb-3">

							<label class="form-label"> Application Date </label> <input
								type="date" name="applicationDate" class="form-control">

						</div>

						<div class="mb-3">

							<label class="form-label"> Status </label> <select name="status"
								class="form-select">

								<option>Applied</option>

								<option>Assessment</option>

								<option>Technical Round 1</option>

								<option>Technical Round 2</option>

								<option>Managerial Round</option>

								<option>HR Round</option>

								<option>Selected</option>

								<option>Rejected</option>

							</select>

						</div>

						<button class="btn btn-custom">Save Application</button>

					</form>

				</div>

			</div>

		</div>

	</div>

</body>