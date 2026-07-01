package com.prepsphere.controller.interviewround;

import java.io.IOException;

import com.prepsphere.dao.InterviewRoundDAO;
import com.prepsphere.model.InterviewRound;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editRound")
public class EditInterviewRoundServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int roundId = Integer.parseInt(request.getParameter("id"));

		InterviewRoundDAO dao = new InterviewRoundDAO();

		InterviewRound round = dao.getRoundById(roundId);

		request.setAttribute("round", round);

		request.getRequestDispatcher("editRound.jsp").forward(request, response);
	}
}