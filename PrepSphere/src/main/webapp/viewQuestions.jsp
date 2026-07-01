<%@ page import="java.util.List"%>
<%@ page import="com.prepsphere.model.InterviewQuestion"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}

List<InterviewQuestion> questions = (List<InterviewQuestion>) request.getAttribute("questions");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Question Repository</title>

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

			<h2 class="page-title">Question Repository</h2>

			<form action="SearchQuestionServlet" method="get">

				<div class="row mb-4">

					<div class="col-md-4">

						<select class="form-select" name="category">

							<option value="">All Categories</option>

							<option value="Java">Java</option>

							<option value="SQL">SQL</option>

							<option value="Spring">Spring</option>

							<option value="DSA">DSA</option>

							<option value="HR">HR</option>

						</select>

					</div>

					<div class="col-md-4">

						<select class="form-select" name="difficulty">

							<option value="">All Difficulty</option>

							<option value="Easy">Easy</option>

							<option value="Medium">Medium</option>

							<option value="Hard">Hard</option>

						</select>

					</div>

					<div class="col-md-2">

						<button class="btn btn-custom">

							<i class="bi bi-search"></i> Search

						</button>

					</div>

				</div>

			</form>

			<table class="table table-striped table-hover align-middle">

				<thead>

					<tr>

						<th>ID</th>

						<th>Application</th>

						<th>Category</th>

						<th>Difficulty</th>

						<th>Question</th>

						<th>Actions</th>

					</tr>

				</thead>

				<tbody>

					<%
					if (questions != null && !questions.isEmpty()) {

						for (InterviewQuestion q : questions) {
					%>

					<tr>

						<td><%=q.getQuestionId()%></td>

						<td><%=q.getApplicationId()%></td>

						<td><span class="badge bg-primary"> <%=q.getCategory()%>

						</span></td>

						<td>
							<%
							if ("Easy".equals(q.getDifficulty())) {
							%> <span class="badge bg-success"> Easy </span> <%
 } else if ("Medium".equals(q.getDifficulty())) {
 %> <span class="badge bg-warning text-dark"> Medium </span> <%
 } else {
 %> <span class="badge bg-danger"> Hard </span> <%
 }
 %>

						</td>

						<td><%=q.getQuestionText()%></td>

						<td><a href="editQuestion?id=<%=q.getQuestionId()%>"
							class="btn btn-warning btn-sm"> <i
								class="bi bi-pencil-square"></i> Edit

						</a> <a href="deleteQuestion?id=<%=q.getQuestionId()%>"
							class="btn btn-danger btn-sm"
							onclick="return confirm('Delete Question?')"> <i
								class="bi bi-trash"></i> Delete

						</a></td>

					</tr>

					<%
					}
					} else {
					%>

					<tr>

						<td colspan="6" class="text-center text-muted">No questions
							found.</td>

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