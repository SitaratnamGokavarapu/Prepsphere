<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>



<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Revision Topic</title>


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

					<h2 class="page-title">Add Revision Topic</h2>

					<form action="addTopic" method="post"
						onsubmit="return validateTopic()">

						<div class="mb-3">

							<label class="form-label"> Topic Name </label> <input type="text"
								id="topicName" name="topicName" class="form-control" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Priority </label> <select
								name="priority" id="priority" class="form-select">

								<option value="">Select Priority</option>

								<option value="High">High</option>

								<option value="Medium">Medium</option>

								<option value="Low">Low</option>

							</select>

						</div>

						<div class="mb-3">

							<label class="form-label"> Target Date </label> <input
								type="date" id="targetDate" name="targetDate"
								class="form-control" required>

						</div>

						<div class="mb-3">

							<label class="form-label"> Status </label> <select name="status"
								id="status" class="form-select">

								<option value="Not Started">Not Started</option>

								<option value="Pending">Pending</option>

								<option value="In Progress">In Progress</option>

								<option value="Completed">Completed</option>

							</select>

						</div>

						<button type="submit" class="btn btn-custom w-100">Add
							Topic</button>

					</form>

				</div>

			</div>

		</div>

	</div>

	<script>
		function validateTopic() {

			let topicName = document.getElementById("topicName").value.trim();

			let priority = document.getElementById("priority").value;

			let targetDate = document.getElementById("targetDate").value;

			if (topicName.length < 3) {

				alert("Topic name should contain at least 3 characters");

				return false;
			}

			if (priority === "") {

				alert("Please select priority");

				return false;
			}

			if (targetDate === "") {

				alert("Please select target date");

				return false;
			}

			let today = new Date().toISOString().split("T")[0];

			if (targetDate < today) {

				alert("Target date cannot be in the past");

				return false;
			}

			return true;
		}
	</script>

</body>
</html>