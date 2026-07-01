<%@ page import="java.util.List"%>
<%@ page import="com.prepsphere.model.Application"%>
<%@ page import="com.prepsphere.model.User"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>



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
<title>Add Question</title>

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

					<h2 class="page-title">Add Interview Question</h2>

					<form action="AddQuestionServlet" method="post"
						onsubmit="return validateQuestion()">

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

							<label class="form-label"> Category </label> <select
								name="category" id="category" class="form-select">

								<option value="">Select Category</option>

								<option value="Java">Java</option>
								<option value="SQL">SQL</option>
								<option value="Spring">Spring</option>
								<option value="DSA">DSA</option>
								<option value="HR">HR</option>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Difficulty </label> <select
								name="difficulty" id="difficulty" class="form-select">

								<option value="">Select Difficulty</option>

								<option value="Easy">Easy</option>
								<option value="Medium">Medium</option>
								<option value="Hard">Hard</option>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Question </label>

							<textarea id="questionText" name="questionText" rows="5"
								class="form-control" required></textarea>

						</div>

						<button type="submit" class="btn btn-custom w-100">Save
							Question</button>

					</form>

				</div>

			</div>

		</div>

	</div>

	<script>
		function validateQuestion() {

			let applicationId = document.getElementById("applicationId").value;

			let category = document.getElementById("category").value;

			let difficulty = document.getElementById("difficulty").value;

			let questionText = document.getElementById("questionText").value
					.trim();

			if (applicationId === "") {

				alert("Please select an application");

				return false;
			}

			if (category === "") {

				alert("Please select a category");

				return false;
			}

			if (difficulty === "") {

				alert("Please select difficulty");

				return false;
			}

			if (questionText.length < 10) {

				alert("Question should contain at least 10 characters");

				return false;
			}

			return true;
		}
	</script>

</body>
</html>
