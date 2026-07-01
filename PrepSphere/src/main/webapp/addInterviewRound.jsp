<%@ page import="java.util.List"%>
<%@ page import="com.prepsphere.model.Application"%>



<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Interview Round</title>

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

					<h2 class="page-title">Add Interview Round</h2>

					<form action="AddInterviewRoundServlet" method="post"
						onsubmit="return validateRound()">

						<div class="mb-3">

							<label class="form-label"> Application </label> <select
								name="applicationId" id="applicationId" class="form-select"
								required>

								<option value="">Select Application</option>

								<%
								List<Application> applications = (List<Application>) request.getAttribute("applications");

								for (Application app : applications) {
								%>

								<option value="<%=app.getApplicationId()%>">
									Application ID :
									<%=app.getApplicationId()%>
								</option>

								<%
								}
								%>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Round Name </label> <select
								name="roundName" id="roundName" class="form-select">

								<option value="">Select Round</option>

								<option value="Assessment">Assessment</option>

								<option value="Technical Round 1">Technical Round 1</option>

								<option value="Technical Round 2">Technical Round 2</option>

								<option value="Managerial Round">Managerial Round</option>

								<option value="HR Round">HR Round</option>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Round Date </label> <input type="date"
								id="roundDate" name="roundDate" class="form-control" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Result </label> <select name="result"
								id="result" class="form-select">

								<option value="Pending">Pending</option>

								<option value="Cleared">Cleared</option>

								<option value="Rejected">Rejected</option>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Feedback </label>

							<textarea id="feedback" name="feedback" rows="5"
								class="form-control"></textarea>

						</div>

						<button type="submit" class="btn btn-custom w-100">Save
							Round</button>

					</form>

				</div>

			</div>

		</div>

	</div>

	<script>
		function validateRound() {

			let applicationId = document.getElementById("applicationId").value;

			let roundName = document.getElementById("roundName").value;

			let roundDate = document.getElementById("roundDate").value;

			let feedback = document.getElementById("feedback").value.trim();

			if (applicationId === "") {

				alert("Please select an application");

				return false;
			}

			if (roundName === "") {

				alert("Please select round name");

				return false;
			}

			if (roundDate === "") {

				alert("Please select round date");

				return false;
			}

			if (feedback.length > 0 && feedback.length < 5) {

				alert("Feedback should contain at least 5 characters");

				return false;
			}

			return true;
		}
	</script>

</body>
</html>