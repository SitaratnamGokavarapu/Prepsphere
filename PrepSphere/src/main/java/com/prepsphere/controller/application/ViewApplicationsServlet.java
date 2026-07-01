package com.prepsphere.controller.application;

import java.io.IOException;
import java.util.List;

import com.prepsphere.dao.ApplicationDAO;
import com.prepsphere.model.Application;
import com.prepsphere.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ViewApplicationsServlet")
public class ViewApplicationsServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		ApplicationDAO dao = new ApplicationDAO();

		HttpSession session = request.getSession(false);

		User user = (User) session.getAttribute("user");

		if (session == null || session.getAttribute("user") == null) {

			response.sendRedirect("login.jsp");
			return;
		}

		List<Application> applications = dao.getApplicationsByUser(user.getUserId());

		request.setAttribute("applications", applications);

		RequestDispatcher rd = request.getRequestDispatcher("/viewApplications.jsp");

		rd.forward(request, response);
	}
}
