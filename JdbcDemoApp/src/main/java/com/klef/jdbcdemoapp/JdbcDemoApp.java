package com.klef.jdbcdemoapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcDemoApp {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/students_db";
        String user = "root";
        String password = "Abhitesh24@";   // your real password

        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect
            con = DriverManager.getConnection(url, user, password);
            System.out.println("CONNECTED TO DATABASE SUCCESSFULLY");

            // Create statement
            st = con.createStatement();

            // ONLY READ DATA (NO INSERT NOW)
            String selectQuery = "SELECT * FROM student";
            rs = st.executeQuery(selectQuery);

            System.out.println("\nSTUDENT TABLE DATA:");
            System.out.println("-------------------");

            while (rs.next()) {
                int sno = rs.getInt("sno");
                String name = rs.getString("name");

                System.out.println(sno + "  " + name);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
