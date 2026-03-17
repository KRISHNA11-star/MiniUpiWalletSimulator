package com.wallet.dao;

import com.wallet.config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionDAO {

    public void saveTransaction(int sender, int receiver, double amount) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO transactions(sender_id,receiver_id,amount) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, sender);
            ps.setInt(2, receiver);
            ps.setDouble(3, amount);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showTransactions() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM transactions";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("txn_id") + " | " +
                        rs.getInt("sender_id") + " -> " +
                        rs.getInt("receiver_id") + " | ₹" +
                        rs.getDouble("amount") + " | " +
                        rs.getTimestamp("txn_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}