package com.prepsphere.controller.question;

import java.io.IOException;

import com.prepsphere.dao.InterviewQuestionDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteQuestion")
public class DeleteQuestionServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int questionId = Integer.parseInt(request.getParameter("id"));

		InterviewQuestionDAO dao = new InterviewQuestionDAO();

		dao.deleteQuestion(questionId);

		response.sendRedirect("viewQuestions");
	}
}