<%@page import="com.prepsphere.model.RevisionTopic"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}

RevisionTopic topic = (RevisionTopic) request.getAttribute("topic");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Revision Topic</title>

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

					<h2 class="page-title">Edit Revision Topic</h2>

					<form action="updateTopic" method="post"
						onsubmit="return validateTopic()">

						<input type="hidden" name="topicId"
							value="<%=topic.getTopicId()%>">

						<div class="mb-3">

							<label class="form-label"> Topic Name </label> <input type="text"
								id="topicName" name="topicName" class="form-control"
								value="<%=topic.getTopicName()%>" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Priority </label> <select
								name="priority" id="priority" class="form-select">

								<option value="High"
									<%=topic.getPriority().equals("High") ? "selected" : ""%>>
									High</option>

								<option value="Medium"
									<%=topic.getPriority().equals("Medium") ? "selected" : ""%>>
									Medium</option>

								<option value="Low"
									<%=topic.getPriority().equals("Low") ? "selected" : ""%>>
									Low</option>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Target Date </label> <input
								type="date" id="targetDate" name="targetDate"
								class="form-control" value="<%=topic.getTargetDate()%>" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Status </label> <select name="status"
								id="status" class="form-select">

								<option value="Not Started"
									<%=topic.getStatus().equals("Not Started") ? "selected" : ""%>>
									Not Started</option>

								<option value="Pending"
									<%=topic.getStatus().equals("Pending") ? "selected" : ""%>>
									Pending</option>

								<option value="In Progress"
									<%=topic.getStatus().equals("In Progress") ? "selected" : ""%>>
									In Progress</option>

								<option value="Completed"
									<%=topic.getStatus().equals("Completed") ? "selected" : ""%>>
									Completed</option>

							</select>

						</div>

						<button type="submit" class="btn btn-custom w-100">

							Update Topic</button>

					</form>

				</div>

			</div>

		</div>

	</div>

	<script>
		function validateTopic() {

			let topicName = document.getElementById("topicName").value.trim();

			let targetDate = document.getElementById("targetDate").value;

			if (topicName.length < 3) {

				alert("Topic name should contain at least 3 characters");

				return false;
			}

			if (targetDate === "") {

				alert("Please select target date");

				return false;
			}

			return true;
		}
	</script>

</body>
</html>