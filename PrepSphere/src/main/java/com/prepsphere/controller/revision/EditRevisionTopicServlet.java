package com.prepsphere.controller.revision;

import java.io.IOException;

import com.prepsphere.dao.RevisionDAO;
import com.prepsphere.model.RevisionTopic;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editTopic")
public class EditRevisionTopicServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int topicId =
                Integer.parseInt(request.getParameter("id"));

        RevisionDAO dao = new RevisionDAO();

        RevisionTopic topic =
                dao.getTopicById(topicId);

        request.setAttribute("topic", topic);

        request.getRequestDispatcher("editRevisionTopic.jsp")
                .forward(request, response);
    }
}