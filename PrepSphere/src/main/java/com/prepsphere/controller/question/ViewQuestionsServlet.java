package com.prepsphere.controller.question;

import java.io.IOException;
import java.util.List;

import com.prepsphere.dao.InterviewQuestionDAO;
import com.prepsphere.model.InterviewQuestion;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ViewQuestionsServlet")
public class ViewQuestionsServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null) {

			response.sendRedirect("login.jsp");

			return;
		}
		InterviewQuestionDAO dao = new InterviewQuestionDAO();

		List<InterviewQuestion> questions = dao.getAllQuestions();

		request.setAttribute("questions", questions);

		RequestDispatcher rd = request.getRequestDispatcher("/viewQuestions.jsp");

		rd.forward(request, response);
	}
}