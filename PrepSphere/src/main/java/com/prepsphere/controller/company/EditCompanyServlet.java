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

@WebServlet("/EditCompanyServlet")
public class EditCompanyServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int companyId = Integer.parseInt(request.getParameter("id"));

		CompanyDAO dao = new CompanyDAO();

		Company company = dao.getCompanyById(companyId);

		request.setAttribute("company", company);

		RequestDispatcher rd = request.getRequestDispatcher("/editCompany.jsp");

		rd.forward(request, response);
	}
}
