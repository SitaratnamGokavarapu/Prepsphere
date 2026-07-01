package com.prepsphere.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private static final String URL = "jdbc:mysql://localhost:3306/prepsphere";
	private static final String Username = "root";
	private static final String Password = "root";

	public static Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			return DriverManager.getConnection(URL, Username, Password);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;

	}
}
