package com.prepsphere.controller.interviewround;

import java.io.IOException;

import com.prepsphere.dao.InterviewRoundDAO;
import com.prepsphere.model.InterviewRound;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateRound")
public class UpdateInterviewRoundServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		InterviewRound round = new InterviewRound();

		round.setRoundId(Integer.parseInt(request.getParameter("roundId")));

		round.setApplicationId(Integer.parseInt(request.getParameter("applicationId")));

		round.setRoundName(request.getParameter("roundName"));

		round.setRoundDate(java.sql.Date.valueOf(request.getParameter("roundDate")));

		round.setResult(request.getParameter("result"));

		round.setFeedback(request.getParameter("feedback"));

		InterviewRoundDAO dao = new InterviewRoundDAO();

		dao.updateRound(round);

		response.sendRedirect("viewRounds");
	}
}