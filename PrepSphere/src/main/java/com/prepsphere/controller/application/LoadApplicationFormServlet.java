package com.prepsphere.controller.application;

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

@WebServlet("/LoadApplicationFormServlet")
public class LoadApplicationFormServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		CompanyDAO dao = new CompanyDAO();

		List<Company> companies = dao.getAllCompanies();

		request.setAttribute("companies", companies);

		RequestDispatcher rd = request.getRequestDispatcher("/addApplication.jsp");

		rd.forward(request, response);
	}
}
