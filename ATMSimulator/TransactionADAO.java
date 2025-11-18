package com.jdbc.ATMSimulator;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionADAO {
	public void recordTransactin(int account_no, String type, double amount) {
		String sql = "insert into transactions(account_no, type, amount) values(?,?,?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, account_no);
			ps.setString(2, type);
			ps.setDouble(3, amount);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void showTransaction(int account_no, int limit) {
		String sql = "select * from transactions where account_no = ? order by trans_date limit ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, account_no);
			ps.setInt(2, limit);

			ResultSet rs = ps.executeQuery();
			System.out.println("----- Last " + limit + " Transaction -----");
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " | " + rs.getInt(2) + " | " + rs.getString(3) + " | "
						+ rs.getDouble(4) + " | " + rs.getDate(5));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
