<%@page import="java.util.List"%>
<%@page import="com.prepsphere.model.RevisionTopic"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}

List<RevisionTopic> topics = (List<RevisionTopic>) request.getAttribute("topics");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Revision Planner</title>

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

			<div class="d-flex justify-content-between align-items-center mb-4">

				<h2 class="page-title mb-0">Revision Planner</h2>

				<a href="addRevisionTopic.jsp" class="btn btn-custom"> <i
					class="bi bi-plus-circle"></i> Add Topic

				</a>

			</div>

			<table class="table table-striped table-hover align-middle">

				<thead>

					<tr>

						<th>ID</th>

						<th>Topic</th>

						<th>Priority</th>

						<th>Target Date</th>

						<th>Status</th>

						<th>Actions</th>

					</tr>

				</thead>

				<tbody>

					<%
					if (topics != null && !topics.isEmpty()) {

						for (RevisionTopic t : topics) {
					%>

					<tr>

						<td><%=t.getTopicId()%></td>

						<td><%=t.getTopicName()%></td>

						<td>
							<%
							if ("High".equals(t.getPriority())) {
							%> <span class="badge bg-danger"> High </span> <%
 } else if ("Medium".equals(t.getPriority())) {
 %> <span class="badge bg-warning text-dark"> Medium </span> <%
 } else {
 %> <span class="badge bg-success"> Low </span> <%
 }
 %>

						</td>

						<td><%=t.getTargetDate()%></td>

						<td>
							<%
							if ("Completed".equals(t.getStatus())) {
							%> <span class="badge bg-success"> Completed </span> <%
 } else if ("In Progress".equals(t.getStatus())) {
 %> <span class="badge bg-primary"> In Progress </span> <%
 } else if ("Not Started".equals(t.getStatus())) {
 %> <span class="badge bg-primary"> Not Started </span> <%
 } else {
 %> <span class="badge bg-warning text-dark"> Pending </span> <%
 }
 %>

						</td>

						<td><a href="editTopic?id=<%=t.getTopicId()%>"
							class="btn btn-warning btn-sm"> <i
								class="bi bi-pencil-square"></i> Edit

						</a> <a href="deleteTopic?id=<%=t.getTopicId()%>"
							class="btn btn-danger btn-sm"
							onclick="return confirm('Delete Topic?')"> <i
								class="bi bi-trash"></i> Delete

						</a></td>

					</tr>

					<%
					}
					} else {
					%>

					<tr>

						<td colspan="6" class="text-center text-muted">No revision
							topics found.</td>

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