<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.prepsphere.model.Company"%>



<%
if (session.getAttribute("user") == null) {

	response.sendRedirect("login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Companies</title>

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

			<h2 class="page-title">🏢 Companies</h2>

			<table class="table table-striped table-hover align-middle">

				<thead>

					<tr>

						<th>ID</th>

						<th>Company Name</th>

						<th>Location</th>

						<th>Package (LPA)</th>

						<th>Actions</th>

					</tr>

				</thead>

				<tbody>

					<%
					List<Company> companies = (List<Company>) request.getAttribute("companies");

					if (companies != null && !companies.isEmpty()) {

						for (Company company : companies) {
					%>

					<tr>

						<td><%=company.getCompanyId()%></td>

						<td><%=company.getCompanyName()%></td>

						<td><%=company.getLocation()%></td>

						<td>₹ <%=company.getPackageLpa()%> LPA
						</td>

						<td><a
							href="EditCompanyServlet?id=<%=company.getCompanyId()%>"
							class="btn btn-warning btn-sm"> <i
								class="bi bi-pencil-square"></i> Edit

						</a> <a href="DeleteCompanyServlet?id=<%=company.getCompanyId()%>"
							class="btn btn-danger btn-sm"
							onclick="return confirm('Delete Company?')"> <i
								class="bi bi-trash"></i> Delete

						</a></td>

					</tr>

					<%
					}
					} else {
					%>

					<tr>

						<td colspan="5" class="text-center text-muted">No companies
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