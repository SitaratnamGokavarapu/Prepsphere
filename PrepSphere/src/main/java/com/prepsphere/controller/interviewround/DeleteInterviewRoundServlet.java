package com.prepsphere.controller.interviewround;

import java.io.IOException;

import com.prepsphere.dao.InterviewRoundDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteRound")
public class DeleteInterviewRoundServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int roundId = Integer.parseInt(request.getParameter("id"));

		InterviewRoundDAO dao = new InterviewRoundDAO();

		boolean deleted = dao.deleteRound(roundId);

		if (deleted) {
			response.sendRedirect("viewInterviewRounds");
		} else {
			response.sendRedirect("viewInterviewRounds");
		}
	}
}