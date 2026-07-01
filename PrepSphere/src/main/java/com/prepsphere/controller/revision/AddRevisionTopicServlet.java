package com.prepsphere.controller.revision;

import java.io.IOException;
import java.sql.Date;

import com.prepsphere.dao.RevisionDAO;
import com.prepsphere.model.RevisionTopic;
import com.prepsphere.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addTopic")
public class AddRevisionTopicServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user") == null) {

			response.sendRedirect("login.jsp");
			return;
		}

		User user = (User) session.getAttribute("user");
		int userId = user.getUserId();

		String topicName = request.getParameter("topicName");
		String priority = request.getParameter("priority");
		String status = request.getParameter("status");

		Date targetDate = Date.valueOf(request.getParameter("targetDate"));

		RevisionTopic topic = new RevisionTopic();

		topic.setUserId(userId);
		topic.setTopicName(topicName);
		topic.setPriority(priority);
		topic.setTargetDate(targetDate);
		topic.setStatus(status);

		RevisionDAO dao = new RevisionDAO();

		if (dao.addTopic(topic)) {
			response.sendRedirect("viewTopics");
		} else {
			response.sendRedirect("addRevisionTopic.jsp");
		}
	}
}