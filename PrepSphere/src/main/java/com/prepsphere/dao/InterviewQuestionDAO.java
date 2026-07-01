package com.prepsphere.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.prepsphere.model.InterviewQuestion;
import com.prepsphere.utility.DBConnection;

public class InterviewQuestionDAO {

	public boolean addQuestion(InterviewQuestion question) {

		boolean status = false;

		String query = "INSERT INTO interview_questions(application_id, category, question_text, difficulty) VALUES(?,?,?,?)";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, question.getApplicationId());

			ps.setString(2, question.getCategory());

			ps.setString(3, question.getQuestionText());

			ps.setString(4, question.getDifficulty());

			int rows = ps.executeUpdate();

			status = rows > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public List<InterviewQuestion> getAllQuestions() {

		List<InterviewQuestion> questions = new ArrayList<>();

		String query = "SELECT * FROM interview_questions";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(query);

				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				InterviewQuestion q = new InterviewQuestion();

				q.setQuestionId(rs.getInt("question_id"));

				q.setApplicationId(rs.getInt("application_id"));

				q.setCategory(rs.getString("category"));

				q.setQuestionText(rs.getString("question_text"));

				q.setDifficulty(rs.getString("difficulty"));

				questions.add(q);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return questions;
	}

	public int getTotalQuestions() {

		int count = 0;

		String query = "SELECT COUNT(*) FROM interview_questions";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(query);

				ResultSet rs = ps.executeQuery()) {

			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	public List<InterviewQuestion> getQuestionsByCategory(String category) {

		List<InterviewQuestion> questions = new ArrayList<>();

		String query = "SELECT * FROM interview_questions WHERE category=?";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, category);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				InterviewQuestion q = new InterviewQuestion();

				q.setQuestionId(rs.getInt("question_id"));

				q.setApplicationId(rs.getInt("application_id"));

				q.setCategory(rs.getString("category"));

				q.setQuestionText(rs.getString("question_text"));

				q.setDifficulty(rs.getString("difficulty"));

				questions.add(q);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return questions;
	}

	public List<InterviewQuestion> getQuestionsByDifficulty(String difficulty) {
		List<InterviewQuestion> questions = new ArrayList<>();

		String query = "SELECT * FROM interview_questions WHERE difficulty=?";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, difficulty);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				InterviewQuestion q = new InterviewQuestion();

				q.setQuestionId(rs.getInt("question_id"));

				q.setApplicationId(rs.getInt("application_id"));

				q.setCategory(rs.getString("category"));

				q.setQuestionText(rs.getString("question_text"));

				q.setDifficulty(rs.getString("difficulty"));

				questions.add(q);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return questions;
	}

	public List<InterviewQuestion> searchQuestions(String category, String difficulty) {

		List<InterviewQuestion> questions = new ArrayList<>();

		StringBuilder query = new StringBuilder("SELECT * FROM interview_questions WHERE 1=1");

		if (category != null && !category.isEmpty()) {

			query.append(" AND category=?");
		}

		if (difficulty != null && !difficulty.isEmpty()) {

			query.append(" AND difficulty=?");
		}

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(query.toString())) {

			int index = 1;

			if (category != null && !category.isEmpty()) {

				ps.setString(index++, category);
			}

			if (difficulty != null && !difficulty.isEmpty()) {

				ps.setString(index++, difficulty);
			}

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				InterviewQuestion q = new InterviewQuestion();

				q.setQuestionId(rs.getInt("question_id"));

				q.setApplicationId(rs.getInt("application_id"));

				q.setCategory(rs.getString("category"));

				q.setQuestionText(rs.getString("question_text"));

				q.setDifficulty(rs.getString("difficulty"));

				questions.add(q);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return questions;
	}
	public InterviewQuestion getQuestionById(int questionId) {

	    InterviewQuestion q = null;

	    String query =
	            "SELECT * FROM interview_questions WHERE question_id=?";

	    try(Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, questionId);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {

	            q = new InterviewQuestion();

	            q.setQuestionId(rs.getInt("question_id"));
	            q.setApplicationId(rs.getInt("application_id"));
	            q.setCategory(rs.getString("category"));
	            q.setQuestionText(rs.getString("question_text"));
	            q.setDifficulty(rs.getString("difficulty"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return q;
	}
	public boolean updateQuestion(InterviewQuestion q) {

	    boolean status = false;

	    String query =
	        "UPDATE interview_questions SET application_id=?, category=?, question_text=?, difficulty=? WHERE question_id=?";

	    try(Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, q.getApplicationId());
	        ps.setString(2, q.getCategory());
	        ps.setString(3, q.getQuestionText());
	        ps.setString(4, q.getDifficulty());
	        ps.setInt(5, q.getQuestionId());

	        status = ps.executeUpdate() > 0;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	public boolean deleteQuestion(int questionId) {

	    boolean status = false;

	    String query =
	            "DELETE FROM interview_questions WHERE question_id=?";

	    try(Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, questionId);

	        status = ps.executeUpdate() > 0;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
}
