<%@ page import="com.prepsphere.model.User"%>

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
<title>Dashboard</title>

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
	<div class="container mt-4">
		<div class="text-center mt-4 mb-4">

			<h1 class="fw-bold">PrepSphere</h1>

			<p class="text-muted">Your Personal Interview Journey Tracker</p>

		</div>

		<div class="hero-card text-center mb-5">

			<h2 class="fw-bold">
				Welcome,
				<%=user.getFullName()%>
			</h2>

			<p class="text-muted">Track applications, interview rounds,
				interview questions, and manage your revision plan all in one place.
			</p>

		</div>
		<div class="row mt-4 g-4">

			<div class="col-md-3">
				<div class="card dashboard-card card-app p-4">
					<h6>Total Applications</h6>
					<h2>
						<%=request.getAttribute("totalApplications")%>
					</h2>
				</div>
			</div>

			<div class="col-md-3">
				<div class="card dashboard-card card-selected p-4">
					<h6>Selected</h6>
					<h2>
						<%=request.getAttribute("selectedApplications")%>
					</h2>
				</div>
			</div>

			<div class="col-md-3">
				<div class="card dashboard-card card-rejected p-4">
					<h6>Rejected</h6>
					<h2>
						<%=request.getAttribute("rejectedApplications")%>
					</h2>
				</div>
			</div>

			<div class="col-md-3">
				<div class="card dashboard-card card-question p-4">
					<h6>Questions Saved</h6>
					<h2>
						<%=request.getAttribute("totalQuestions")%>
					</h2>
				</div>
			</div>

		</div>
		<h3 class="page-title mt-5">Quick Actions</h3>

		<div class="row g-4">

			<div class="col-md-4">
				<a href="addCompany.jsp" class="btn btn-primary menu-btn"> <i
					class="bi bi-building"></i> Add Company
				</a>
			</div>

			<div class="col-md-4">
				<a href="ViewCompaniesServlet" class="btn btn-success menu-btn">
					<i class="bi bi-list-ul"></i> View Companies
				</a>
			</div>

			<div class="col-md-4">
				<a href="LoadApplicationFormServlet"
					class="btn btn-warning menu-btn"> <i class="bi bi-briefcase"></i>
					Add Application
				</a>
			</div>

			<div class="col-md-4">
				<a href="ViewApplicationsServlet" class="btn btn-info menu-btn">
					<i class="bi bi-clipboard-data"></i> View Applications
				</a>
			</div>

			<div class="col-md-4">
				<a href="LoadInterviewRoundFormServlet"
					class="btn btn-secondary menu-btn"> <i
					class="bi bi-person-workspace"></i> Add Interview Round
				</a>
			</div>

			<div class="col-md-4">
				<a href="viewInterviewRounds" class="btn btn-dark menu-btn"> <i
					class="bi bi-journal-text"></i> View Interview Rounds
				</a>
			</div>

			<div class="col-md-4">
				<a href="LoadQuestionFormServlet" class="btn btn-primary menu-btn">
					<i class="bi bi-patch-question"></i> Add Question
				</a>
			</div>

			<div class="col-md-4">
				<a href="ViewQuestionsServlet" class="btn btn-success menu-btn">
					<i class="bi bi-book"></i> View Questions
				</a>
			</div>

			<div class="col-md-4">
				<a href="viewTopics" class="btn btn-warning menu-btn"> <i
					class="bi bi-calendar-check"></i> Revision Planner
				</a>
			</div>

		</div>
		<footer class="text-center mt-5 mb-3 text-muted">

			<hr>

			<p>PrepSphere - Interview Preparation & Application Tracking
				System</p>

			<p>Built using Java, JSP, Servlets, JDBC, MySQL & Bootstrap</p>

		</footer>
	</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>