package com.prepsphere.controller.revision;

import java.io.IOException;
import java.sql.Date;

import com.prepsphere.dao.RevisionDAO;
import com.prepsphere.model.RevisionTopic;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateTopic")
public class UpdateRevisionTopicServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int topicId =
                Integer.parseInt(request.getParameter("topicId"));

        String topicName =
                request.getParameter("topicName");

        String priority =
                request.getParameter("priority");

        String status =
                request.getParameter("status");

        Date targetDate =
                Date.valueOf(request.getParameter("targetDate"));

        RevisionTopic topic = new RevisionTopic();

        topic.setTopicId(topicId);
        topic.setTopicName(topicName);
        topic.setPriority(priority);
        topic.setStatus(status);
        topic.setTargetDate(targetDate);

        RevisionDAO dao = new RevisionDAO();

        dao.updateTopic(topic);

        response.sendRedirect("viewTopics");
    }
}