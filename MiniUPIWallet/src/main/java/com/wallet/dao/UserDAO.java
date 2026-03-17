package com.wallet.dao;

import com.wallet.config.DBConnection;
import com.wallet.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public void createUser(User user) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(name,phone,balance) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getPhone());
            ps.setDouble(3, user.getBalance());

            ps.executeUpdate();

            System.out.println("User created successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public User getUserByPhone(String phone) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE phone=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, phone);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setName(rs.getString("name"));
                u.setPhone(rs.getString("phone"));
                u.setBalance(rs.getDouble("balance"));

                return u;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void updateBalance(int userId, double balance) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE users SET balance=? WHERE user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, balance);
            ps.setInt(2, userId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}