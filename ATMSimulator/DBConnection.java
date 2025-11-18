package com.jdbc.ATMSimulator;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	private static final String url = "jdbc:mysql://localhost:3306/jdbc";
	private static final String userName = "root";
	private static final String pwd = "virat@18";

	public static Connection getConnection() {
		try {
			return DriverManager.getConnection(url, userName, pwd);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
