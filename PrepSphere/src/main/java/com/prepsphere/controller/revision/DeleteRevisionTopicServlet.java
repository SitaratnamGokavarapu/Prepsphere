package com.prepsphere.controller.revision;

import java.io.IOException;

import com.prepsphere.dao.RevisionDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteTopic")
public class DeleteRevisionTopicServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int topicId =
                Integer.parseInt(request.getParameter("id"));

        RevisionDAO dao = new RevisionDAO();

        dao.deleteTopic(topicId);

        response.sendRedirect("viewTopics");
    }
}