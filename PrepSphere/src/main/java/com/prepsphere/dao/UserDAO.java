package com.prepsphere.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.prepsphere.model.User;
import com.prepsphere.utility.DBConnection;

public class UserDAO {
	public boolean registerUser(User user) {

		boolean status = false;

		try {
			Connection con = DBConnection.getConnection();

			String query = "Insert into users(full_name,email,password) values(?,?,?);";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, user.getFullName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;

	}

	public User validateUser(String email, String password) {

		User user = null;

		try {

			Connection con = DBConnection.getConnection();

			String query = "SELECT * FROM users WHERE email=? AND password=?";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, email);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				user = new User();

				user.setUserId(rs.getInt("user_id"));

				user.setFullName(rs.getString("full_name"));

				user.setEmail(rs.getString("email"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return user;
	}
}
