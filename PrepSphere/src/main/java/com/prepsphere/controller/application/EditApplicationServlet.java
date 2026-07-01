package com.prepsphere.controller.application;

import java.io.IOException;

import com.prepsphere.dao.ApplicationDAO;
import com.prepsphere.model.Application;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editApplication")
public class EditApplicationServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int applicationId =
                Integer.parseInt(request.getParameter("id"));

        ApplicationDAO dao = new ApplicationDAO();

        Application application =
                dao.getApplicationById(applicationId);

        request.setAttribute("application", application);

        request.getRequestDispatcher("editApplication.jsp")
                .forward(request, response);
    }
}