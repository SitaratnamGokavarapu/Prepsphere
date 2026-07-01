package com.prepsphere.controller.company;

import java.io.IOException;

import com.prepsphere.dao.CompanyDAO;
import com.prepsphere.model.Company;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateCompanyServlet")
public class UpdateCompanyServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Company company = new Company();

		company.setCompanyId(Integer.parseInt(request.getParameter("companyId")));

		company.setCompanyName(request.getParameter("companyName"));

		company.setLocation(request.getParameter("location"));

		company.setPackageLpa(Double.parseDouble(request.getParameter("packageLpa")));

		CompanyDAO dao = new CompanyDAO();

		dao.updateCompany(company);

		response.sendRedirect("ViewCompaniesServlet");
	}
}