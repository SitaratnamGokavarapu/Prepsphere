package com.prepsphere.controller.interviewround;

import java.io.IOException;
import java.util.List;

import com.prepsphere.dao.InterviewRoundDAO;
import com.prepsphere.model.InterviewRound;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/viewInterviewRounds")
public class ViewInterviewRoundsServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null) {

			response.sendRedirect("login.jsp");

			return;
		}
		InterviewRoundDAO dao = new InterviewRoundDAO();

		List<InterviewRound> rounds = dao.getAllRounds();

		request.setAttribute("rounds", rounds);

		RequestDispatcher rd = request.getRequestDispatcher("/viewInterviewRounds.jsp");

		rd.forward(request, response);
	}
}