package com.qsp.student_management_system.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnection {

	private static final String URL = "jdbc:postgresql://localhost:5432/student_management_system";
	private static final String USER = "postgres";
	private static final String PWD = "test";

	public static Connection getConnection() {

		try {
			Class.forName("org.postgresql.Driver");

			Connection con = DriverManager.getConnection(URL, USER, PWD);
			return con;
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch (SQLException s) {
			s.printStackTrace(); 
		}
		return null;
	}
}
