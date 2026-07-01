package com.prepsphere.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.prepsphere.model.InterviewRound;
import com.prepsphere.utility.DBConnection;

public class InterviewRoundDAO {

	public boolean addInterviewRound(InterviewRound round) {

		boolean status = false;

		String query = "INSERT INTO interview_rounds(application_id, round_name, round_date, result, feedback) VALUES(?,?,?,?,?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, round.getApplicationId());
			ps.setString(2, round.getRoundName());
			ps.setDate(3, round.getRoundDate());
			ps.setString(4, round.getResult());
			ps.setString(5, round.getFeedback());

			int rows = ps.executeUpdate();

			status = rows > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public List<InterviewRound> getAllRounds() {

		List<InterviewRound> rounds = new ArrayList<>();

		String query = "SELECT * FROM interview_rounds";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(query);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				InterviewRound round = new InterviewRound();

				round.setRoundId(rs.getInt("round_id"));

				round.setApplicationId(rs.getInt("application_id"));

				round.setRoundName(rs.getString("round_name"));

				round.setRoundDate(rs.getDate("round_date"));

				round.setResult(rs.getString("result"));

				round.setFeedback(rs.getString("feedback"));

				rounds.add(round);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rounds;
	}
	public InterviewRound getRoundById(int roundId) {

	    InterviewRound round = null;

	    String query =
	            "SELECT * FROM interview_rounds WHERE round_id=?";

	    try(Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, roundId);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {

	            round = new InterviewRound();

	            round.setRoundId(rs.getInt("round_id"));
	            round.setApplicationId(rs.getInt("application_id"));
	            round.setRoundName(rs.getString("round_name"));
	            round.setRoundDate(rs.getDate("round_date"));
	            round.setResult(rs.getString("result"));
	            round.setFeedback(rs.getString("feedback"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return round;
	}
	public boolean updateRound(InterviewRound round) {

	    boolean status = false;

	    String query =
	        "UPDATE interview_rounds SET application_id=?, round_name=?, round_date=?, result=?, feedback=? WHERE round_id=?";

	    try(Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, round.getApplicationId());
	        ps.setString(2, round.getRoundName());
	        ps.setDate(3, round.getRoundDate());
	        ps.setString(4, round.getResult());
	        ps.setString(5, round.getFeedback());
	        ps.setInt(6, round.getRoundId());

	        status = ps.executeUpdate() > 0;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	public boolean deleteRound(int roundId) {

	    boolean status = false;

	    String query =
	            "DELETE FROM interview_rounds WHERE round_id=?";

	    try(Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, roundId);

	        status = ps.executeUpdate() > 0;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
}
