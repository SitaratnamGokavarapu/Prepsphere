package com.prepsphere.controller.company;

import java.io.IOException;

import com.prepsphere.dao.CompanyDAO;
import com.prepsphere.model.Company;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CompanyServlet")
public class AddCompanyServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
						  HttpServletResponse response)
			throws ServletException, IOException {

		String companyName =
				request.getParameter("companyName");

		String location =
				request.getParameter("location");

		double packageLpa =
				Double.parseDouble(
						request.getParameter("packageLpa"));

		Company company = new Company();

		company.setCompanyName(companyName);
		company.setLocation(location);
		company.setPackageLpa(packageLpa);

		CompanyDAO dao = new CompanyDAO();

		boolean status = dao.addCompany(company);

		if (status) {
			
			RequestDispatcher rd = request.getRequestDispatcher("dashboard.jsp");

			rd.forward(request, response);

		} else {
			RequestDispatcher rd = request.getRequestDispatcher("addCompany.jsp");

			rd.forward(request, response);
			response.sendRedirect("addCompany.jsp");
		}
	}
}