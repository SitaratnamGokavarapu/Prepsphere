package com.prepsphere.controller.company;

import java.io.IOException;
import java.util.List;

import com.prepsphere.dao.CompanyDAO;
import com.prepsphere.model.Company;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ViewCompaniesServlet")
public class ViewCompaniesServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null) {

			response.sendRedirect("login.jsp");

			return;
		}
		CompanyDAO dao = new CompanyDAO();

		List<Company> companies = dao.getAllCompanies();

		request.setAttribute("companies", companies);

		RequestDispatcher rd = request.getRequestDispatcher("/viewCompanies.jsp");

		rd.forward(request, response);
	}
}