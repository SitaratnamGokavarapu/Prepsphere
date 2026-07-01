package com.prepsphere.controller.dashboard;

import java.io.IOException;

import com.prepsphere.dao.ApplicationDAO;
import com.prepsphere.dao.InterviewQuestionDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null) {

			response.sendRedirect("login.jsp");

			return;
		}
		ApplicationDAO applicationDAO = new ApplicationDAO();

		InterviewQuestionDAO questionDAO = new InterviewQuestionDAO();

		int totalApplications = applicationDAO.getTotalApplications();

		int selectedApplications = applicationDAO.getSelectedApplications();

		int rejectedApplications = applicationDAO.getRejectedApplications();

		int totalQuestions = questionDAO.getTotalQuestions();

		request.setAttribute("totalApplications", totalApplications);

		request.setAttribute("selectedApplications", selectedApplications);

		request.setAttribute("rejectedApplications", rejectedApplications);

		request.setAttribute("totalQuestions", totalQuestions);

		RequestDispatcher rd = request.getRequestDispatcher("/dashboard.jsp");

		rd.forward(request, response);
	}
}