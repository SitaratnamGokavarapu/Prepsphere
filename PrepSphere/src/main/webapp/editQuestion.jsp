<%@page import="com.prepsphere.model.InterviewQuestion"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}

InterviewQuestion question = (InterviewQuestion) request.getAttribute("question");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Question</title>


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

					<h2 class="page-title">Edit Interview Question</h2>

					<form action="updateQuestion" method="post"
						onsubmit="return validateQuestion()">

						<input type="hidden" name="questionId"
							value="<%=question.getQuestionId()%>">

						<div class="mb-3">

							<label class="form-label"> Application ID </label> <input
								type="number" id="applicationId" class="form-control"
								name="applicationId" value="<%=question.getApplicationId()%>"
								required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Category </label> <select
								name="category" id="category" class="form-select">

								<option value="Java"
									<%=question.getCategory().equals("Java") ? "selected" : ""%>>
									Java</option>

								<option value="SQL"
									<%=question.getCategory().equals("SQL") ? "selected" : ""%>>
									SQL</option>

								<option value="Spring"
									<%=question.getCategory().equals("Spring") ? "selected" : ""%>>
									Spring</option>

								<option value="DSA"
									<%=question.getCategory().equals("DSA") ? "selected" : ""%>>
									DSA</option>

								<option value="HR"
									<%=question.getCategory().equals("HR") ? "selected" : ""%>>
									HR</option>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Question </label>

							<textarea id="questionText" class="form-control" rows="5"
								name="questionText" required><%=question.getQuestionText()%></textarea>

						</div>

						<div class="mb-3">

							<label class="form-label"> Difficulty </label> <select
								name="difficulty" id="difficulty" class="form-select">

								<option value="Easy"
									<%=question.getDifficulty().equals("Easy") ? "selected" : ""%>>
									Easy</option>

								<option value="Medium"
									<%=question.getDifficulty().equals("Medium") ? "selected" : ""%>>
									Medium</option>

								<option value="Hard"
									<%=question.getDifficulty().equals("Hard") ? "selected" : ""%>>
									Hard</option>

							</select>

						</div>

						<button type="submit" class="btn btn-custom w-100">

							Update Question</button>

					</form>

				</div>

			</div>

		</div>

	</div>

	<script>
		function validateQuestion() {

			let applicationId = document.getElementById("applicationId").value;

			let questionText = document.getElementById("questionText").value
					.trim();

			if (applicationId <= 0) {

				alert("Enter valid Application ID");

				return false;
			}

			if (questionText.length < 5) {

				alert("Question should contain at least 5 characters");

				return false;
			}

			return true;
		}
	</script>

</body>
</html>