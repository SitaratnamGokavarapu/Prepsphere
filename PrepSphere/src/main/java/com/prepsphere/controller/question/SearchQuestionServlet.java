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

@WebServlet("/SearchQuestionServlet")
public class SearchQuestionServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String category = request.getParameter("category");

		String difficulty = request.getParameter("difficulty");

		InterviewQuestionDAO dao = new InterviewQuestionDAO();

		List<InterviewQuestion> questions = dao.searchQuestions(category, difficulty);

		request.setAttribute("questions", questions);

		RequestDispatcher rd = request.getRequestDispatcher("/viewQuestions.jsp");

		rd.forward(request, response);
	}
}