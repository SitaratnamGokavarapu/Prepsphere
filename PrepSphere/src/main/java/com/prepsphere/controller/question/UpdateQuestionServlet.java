package com.prepsphere.controller.question;

import java.io.IOException;

import com.prepsphere.dao.InterviewQuestionDAO;
import com.prepsphere.model.InterviewQuestion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateQuestion")
public class UpdateQuestionServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		InterviewQuestion q = new InterviewQuestion();

		q.setQuestionId(Integer.parseInt(request.getParameter("questionId")));

		q.setApplicationId(Integer.parseInt(request.getParameter("applicationId")));

		q.setCategory(request.getParameter("category"));

		q.setQuestionText(request.getParameter("questionText"));

		q.setDifficulty(request.getParameter("difficulty"));

		InterviewQuestionDAO dao = new InterviewQuestionDAO();

		dao.updateQuestion(q);

		response.sendRedirect("viewQuestions");
	}
}
