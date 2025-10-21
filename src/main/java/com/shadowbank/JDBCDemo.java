package com.shadowbank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shadowbank";
        String user = "sb_user";
        String password = "sb_pass";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println(" Connected to database!");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM customers");

            System.out.println("\n--- Customer Data ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email") + " | " +
                                rs.getDouble("balance"));
            }

            conn.close();
            System.out.println("\n Connection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

