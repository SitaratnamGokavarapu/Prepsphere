package com.prepsphere.controller.application;

import java.io.IOException;
import java.sql.Date;

import com.prepsphere.dao.ApplicationDAO;
import com.prepsphere.model.Application;
import com.prepsphere.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ApplicationServlet")
public class AddApplicationServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user") == null) {

			response.sendRedirect("login.jsp");
			return;
		}

		User user = (User) session.getAttribute("user");
		int userId = user.getUserId();

		int companyId = Integer.parseInt(request.getParameter("companyId"));

		String roleApplied = request.getParameter("roleApplied");

		Date applicationDate = Date.valueOf(request.getParameter("applicationDate"));

		String status = request.getParameter("status");

		Application application = new Application();

		application.setUserId(userId);
		application.setCompanyId(companyId);
		application.setRoleApplied(roleApplied);
		application.setApplicationDate(applicationDate);
		application.setStatus(status);

		ApplicationDAO dao = new ApplicationDAO();

		dao.addApplication(application);

		response.sendRedirect("ViewApplicationsServlet");
	}
}