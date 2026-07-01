package com.prepsphere.controller.question;

import java.io.IOException;

import com.prepsphere.dao.InterviewQuestionDAO;
import com.prepsphere.model.InterviewQuestion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editQuestion")
public class EditQuestionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int questionId =
                Integer.parseInt(request.getParameter("id"));

        InterviewQuestionDAO dao =
                new InterviewQuestionDAO();

        InterviewQuestion question =
                dao.getQuestionById(questionId);

        request.setAttribute("question", question);

        request.getRequestDispatcher("editQuestion.jsp")
                .forward(request, response);
    }
}