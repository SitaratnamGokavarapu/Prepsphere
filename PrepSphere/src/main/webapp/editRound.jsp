<%@page import="com.prepsphere.model.InterviewRound"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}

InterviewRound round = (InterviewRound) request.getAttribute("round");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Interview Round</title>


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

					<h2 class="page-title">Edit Interview Round</h2>

					<form action="updateRound" method="post"
						onsubmit="return validateRound()">

						<input type="hidden" name="roundId"
							value="<%=round.getRoundId()%>">

						<div class="mb-3">

							<label class="form-label"> Application ID </label> <input
								type="number" id="applicationId" class="form-control"
								name="applicationId" value="<%=round.getApplicationId()%>"
								required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Round Name </label> <select
								name="roundName" id="roundName" class="form-select">

								<option value="Assessment"
									<%=round.getRoundName().equals("Assessment") ? "selected" : ""%>>
									Assessment</option>

								<option value="Technical Round 1"
									<%=round.getRoundName().equals("Technical Round 1") ? "selected" : ""%>>
									Technical Round 1</option>

								<option value="Technical Round 2"
									<%=round.getRoundName().equals("Technical Round 2") ? "selected" : ""%>>
									Technical Round 2</option>

								<option value="Managerial Round"
									<%=round.getRoundName().equals("Managerial Round") ? "selected" : ""%>>
									Managerial Round</option>

								<option value="HR Round"
									<%=round.getRoundName().equals("HR Round") ? "selected" : ""%>>
									HR Round</option>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Round Date </label> <input type="date"
								id="roundDate" class="form-control" name="roundDate"
								value="<%=round.getRoundDate()%>" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Result </label> <select name="result"
								id="result" class="form-select">

								<option value="Pending"
									<%=round.getResult().equals("Pending") ? "selected" : ""%>>
									Pending</option>

								<option value="Cleared"
									<%=round.getResult().equals("Cleared") ? "selected" : ""%>>
									Cleared</option>

								<option value="Rejected"
									<%=round.getResult().equals("Rejected") ? "selected" : ""%>>
									Rejected</option>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Feedback </label>

							<textarea id="feedback" class="form-control" rows="5"
								name="feedback"><%=round.getFeedback() == null ? "" : round.getFeedback()%></textarea>

						</div>

						<button type="submit" class="btn btn-custom w-100">

							Update Round</button>

					</form>

				</div>

			</div>

		</div>

	</div>

	<script>
		function validateRound() {

			let applicationId = document.getElementById("applicationId").value;

			let feedback = document.getElementById("feedback").value.trim();

			if (applicationId <= 0) {

				alert("Enter valid Application ID");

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
