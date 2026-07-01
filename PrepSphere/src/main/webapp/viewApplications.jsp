<%@ page import="java.util.List"%>
<%@ page import="com.prepsphere.model.Application"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}

List<Application> applications = (List<Application>) request.getAttribute("applications");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Application Tracker</title>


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

			<h2 class="page-title">Application Tracker</h2>

			<table class="table table-striped table-hover align-middle">

				<thead>

					<tr>

						<th>ID</th>

						<th>User ID</th>

						<th>Company ID</th>

						<th>Role</th>

						<th>Applied Date</th>

						<th>Status</th>

						<th>Actions</th>

					</tr>

				</thead>

				<tbody>

					<%
					if (applications != null && !applications.isEmpty()) {

						for (Application app : applications) {
					%>

					<tr>

						<td><%=app.getApplicationId()%></td>

						<td><%=app.getUserId()%></td>

						<td><%=app.getCompanyId()%></td>

						<td><%=app.getRoleApplied()%></td>

						<td><%=app.getApplicationDate()%></td>

						<td>
							<%
							if ("Applied".equals(app.getStatus())) {
							%> <span class="badge bg-primary"> Applied </span> <%
 } else if ("Interview Scheduled".equals(app.getStatus())) {
 %> <span class="badge bg-warning text-dark"> Interview Scheduled
						</span> <%
 } else if ("Selected".equals(app.getStatus())) {
 %> <span class="badge bg-success"> Selected </span> <%
 } else {
 %> <span class="badge bg-danger"> Rejected </span> <%
 }
 %>

						</td>

						<td><a href="editApplication?id=<%=app.getApplicationId()%>"
							class="btn btn-warning btn-sm"> <i
								class="bi bi-pencil-square"></i> Edit

						</a> <a href="deleteApplication?id=<%=app.getApplicationId()%>"
							class="btn btn-danger btn-sm"
							onclick="return confirm('Delete Application?')"> <i
								class="bi bi-trash"></i> Delete

						</a></td>

					</tr>

					<%
					}
					} else {
					%>

					<tr>

						<td colspan="7" class="text-center text-muted">No
							applications found.</td>

					</tr>

					<%
					}
					%>

				</tbody>

			</table>

			<div class="mt-3">

				<a href="dashboard.jsp" class="btn btn-secondary"> <i
					class="bi bi-arrow-left"></i> Back To Dashboard

				</a>

			</div>

		</div>

	</div>

</body>
</html>