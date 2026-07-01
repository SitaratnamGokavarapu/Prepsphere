package com.prepsphere.controller.auth;
import java.io.IOException;

import com.prepsphere.dao.UserDAO;
import com.prepsphere.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LoginServlet() {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");

		String password = request.getParameter("password");

		UserDAO dao = new UserDAO();

		User user = dao.validateUser(email, password);

		if (user != null) {

			// Session Creation
			HttpSession session = request.getSession();

			session.setAttribute("user", user);

			response.sendRedirect("DashboardServlet");

		} else {

			request.setAttribute("msg", "Invalid Credentials");

			RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");

			rd.forward(request, response);
		}

	}

}
