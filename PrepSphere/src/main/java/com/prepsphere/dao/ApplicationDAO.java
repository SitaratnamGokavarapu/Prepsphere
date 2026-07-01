package com.prepsphere.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.prepsphere.model.Application;
import com.prepsphere.utility.DBConnection;

public class ApplicationDAO {

	public boolean addApplication(Application application) {

		boolean status = false;

		String query = "INSERT INTO applications(user_id, company_id, role_applied, application_date, status) VALUES(?,?,?,?,?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, application.getUserId());
			ps.setInt(2, application.getCompanyId());
			ps.setString(3, application.getRoleApplied());
			ps.setDate(4, application.getApplicationDate());
			ps.setString(5, application.getStatus());

			int rows = ps.executeUpdate();

			status = rows > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public List<Application> getApplicationsByUser(int userId) {

		List<Application> applications = new ArrayList<>();

		String query = "SELECT * FROM applications where user_id=?";

		try (Connection con = DBConnection.getConnection();) {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				Application app = new Application();

				app.setApplicationId(rs.getInt("application_id"));

				app.setUserId(rs.getInt("user_id"));

				app.setCompanyId(rs.getInt("company_id"));

				app.setRoleApplied(rs.getString("role_applied"));

				app.setApplicationDate(rs.getDate("application_date"));

				app.setStatus(rs.getString("status"));

				applications.add(app);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return applications;
	}

	public int getTotalApplications() {

		int count = 0;

		String query = "SELECT COUNT(*) FROM applications";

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

	public int getSelectedApplications() {

		int count = 0;

		String query = "SELECT COUNT(*) FROM applications WHERE status='Selected'";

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

	public int getRejectedApplications() {

		int count = 0;

		String query = "SELECT COUNT(*) FROM applications WHERE status='Rejected'";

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
	
	public Application getApplicationById(int applicationId) {

	    Application app = null;

	    String query = "SELECT * FROM applications WHERE application_id=?";

	    try (Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, applicationId);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            app = new Application();

	            app.setApplicationId(rs.getInt("application_id"));
	            app.setUserId(rs.getInt("user_id"));
	            app.setCompanyId(rs.getInt("company_id"));
	            app.setRoleApplied(rs.getString("role_applied"));
	            app.setApplicationDate(rs.getDate("application_date"));
	            app.setStatus(rs.getString("status"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return app;
	}
	public boolean updateApplication(Application app) {

	    boolean status = false;

	    String query =
	            "UPDATE applications SET company_id=?, role_applied=?, application_date=?, status=? WHERE application_id=?";

	    try (Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, app.getCompanyId());
	        ps.setString(2, app.getRoleApplied());
	        ps.setDate(3, app.getApplicationDate());
	        ps.setString(4, app.getStatus());
	        ps.setInt(5, app.getApplicationId());

	        int rows = ps.executeUpdate();

	        status = rows > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	public boolean deleteApplication(int applicationId) {

	    boolean status = false;

	    String query =
	            "DELETE FROM applications WHERE application_id=?";

	    try (Connection con = DBConnection.getConnection();
	            PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, applicationId);

	        int rows = ps.executeUpdate();

	        status = rows > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
}
