package com.prepsphere.controller.company;

import java.io.IOException;

import com.prepsphere.dao.CompanyDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteCompanyServlet")
public class DeleteCompanyServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int companyId = Integer.parseInt(request.getParameter("id"));

		CompanyDAO dao = new CompanyDAO();

		dao.deleteCompany(companyId);

		response.sendRedirect("ViewCompaniesServlet");
	}
}
