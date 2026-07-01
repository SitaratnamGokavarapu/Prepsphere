package com.prepsphere.controller.question;

import java.io.IOException;

import com.prepsphere.dao.InterviewQuestionDAO;
import com.prepsphere.model.InterviewQuestion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddQuestionServlet")
public class AddQuestionServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		InterviewQuestion question = new InterviewQuestion();

		question.setApplicationId(Integer.parseInt(request.getParameter("applicationId")));

		question.setCategory(request.getParameter("category"));

		question.setQuestionText(request.getParameter("questionText"));

		question.setDifficulty(request.getParameter("difficulty"));

		InterviewQuestionDAO dao = new InterviewQuestionDAO();

		dao.addQuestion(question);

		response.sendRedirect("ViewQuestionsServlet");
	}
}