package com.prepsphere.controller.application;

import java.io.IOException;

import com.prepsphere.dao.ApplicationDAO;
import com.prepsphere.model.Application;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateApplication")
public class UpdateApplicationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Application app = new Application();

        app.setApplicationId(
                Integer.parseInt(
                        request.getParameter("applicationId")));

        app.setCompanyId(
                Integer.parseInt(
                        request.getParameter("companyId")));

        app.setRoleApplied(
                request.getParameter("roleApplied"));

        app.setApplicationDate(
                java.sql.Date.valueOf(
                        request.getParameter("applicationDate")));

        app.setStatus(
                request.getParameter("status"));

        ApplicationDAO dao = new ApplicationDAO();

        dao.updateApplication(app);

        response.sendRedirect("viewApplications");
    }
}
