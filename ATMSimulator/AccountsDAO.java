package com.jdbc.ATMSimulator;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountsDAO {

	TransactionADAO tdao = new TransactionADAO();

	public boolean login(int account_no, String pin) {

		String sql = "select * from accounts where account_no = ? and pin = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, account_no);
			ps.setString(2, pin);
			ResultSet rs = ps.executeQuery();

			return rs.next();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public double getBalance(int account_no) {
		String sql = "select balance from accounts where account_no = ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setDouble(1, account_no);
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				return rs.getDouble(1);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0.0;
	}

	public boolean deposit(int account_no, double amount) {
		String sql = "update accounts set balance = balance + ? where account_no = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setDouble(1, amount);
			ps.setInt(2, account_no);
			int rows_affected = ps.executeUpdate();
			if (rows_affected > 0) {
				tdao.recordTransactin(account_no, "DEPOSITT", amount);
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
 
	public boolean withdrawal(int account_no, double amount) {

		double balance = getBalance(account_no);
		if (balance < amount) {
			System.out.println("Insufficient balance...");
			return false;
		}
		String sql = "update accounts set balance = balance - ? where account_no = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setDouble(1, amount);
			ps.setInt(2, account_no);
			int rows_affected = ps.executeUpdate();
			if (rows_affected > 0) {
				tdao.recordTransactin(account_no, "WITHDRAW", amount);
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return false;
	}
}
