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

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public RegisterServlet() {

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String fullName = request.getParameter("fullName");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		// Creating Object for User
		User user = new User();
		user.setFullName(fullName);
		user.setEmail(email);
		user.setPassword(password);

		// Creating Object for DAO to redirect
		UserDAO dao = new UserDAO();
		boolean status = dao.registerUser(user);
		if (status) {
			request.setAttribute("msg", "Registration Successful");
			RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
			rd.forward(request, response);
		} else {
			request.setAttribute("msg", "Registration Failed!!");
			RequestDispatcher rd = request.getRequestDispatcher("register.jsp");
			rd.forward(request, response);
		}
	}

}
