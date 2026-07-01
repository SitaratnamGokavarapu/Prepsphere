<%@ page import="java.util.List"%>
<%@ page import="com.prepsphere.model.InterviewRound"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}

List<InterviewRound> rounds = (List<InterviewRound>) request.getAttribute("rounds");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Interview Round Tracker</title>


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

		<div class="table-card">

			<h2 class="page-title">Interview Round Tracker</h2>

			<table class="table table-striped table-hover align-middle">

				<thead>

					<tr>

						<th>ID</th>

						<th>Application ID</th>

						<th>Round</th>

						<th>Date</th>

						<th>Result</th>

						<th>Feedback</th>

						<th>Actions</th>

					</tr>

				</thead>

				<tbody>

					<%
					if (rounds != null && !rounds.isEmpty()) {

						for (InterviewRound round : rounds) {
					%>

					<tr>

						<td><%=round.getRoundId()%></td>

						<td><%=round.getApplicationId()%></td>

						<td><%=round.getRoundName()%></td>

						<td><%=round.getRoundDate()%></td>

						<td>
							<%
							if ("Cleared".equals(round.getResult())) {
							%> <span class="badge bg-success"> Cleared </span> <%
 } else if ("Rejected".equals(round.getResult())) {
 %> <span class="badge bg-danger"> Rejected </span> <%
 } else {
 %> <span class="badge bg-warning text-dark"> Pending </span> <%
 }
 %>

						</td>

						<td><%=round.getFeedback() == null || round.getFeedback().trim().isEmpty() ? "-" : round.getFeedback()%></td>

						<td><a href="editRound?id=<%=round.getRoundId()%>"
							class="btn btn-warning btn-sm"> <i
								class="bi bi-pencil-square"></i> Edit

						</a> <a href="deleteRound?id=<%=round.getRoundId()%>"
							class="btn btn-danger btn-sm"
							onclick="return confirm('Delete Interview Round?')"> <i
								class="bi bi-trash"></i> Delete

						</a></td>

					</tr>

					<%
					}
					} else {
					%>

					<tr>

						<td colspan="7" class="text-center text-muted">No interview
							rounds found.</td>

					</tr>

					<%
					}
					%>

				</tbody>

			</table>

		</div>

	</div>

</body>
</html>